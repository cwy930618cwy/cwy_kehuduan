# 使用小皮现有的 MySQL，默认检查连接、编译并启动完成版。
param(
    [switch]$DatabaseOnly,
    [switch]$Users,
    [switch]$StopDatabase,
    [switch]$StopDemo,
    [string]$MySqlHome = 'D:\phpstudy_pro\Extensions\MySQL8.0.12'
)
$ErrorActionPreference = 'Stop'

# 停止时只处理本脚本启动的完成版，不操作小皮的 MySQL 服务。
if ($StopDemo) {
    $listener = Get-NetTCPConnection -LocalAddress 127.0.0.1 -LocalPort 8081 -State Listen -ErrorAction SilentlyContinue
    if ($listener) {
        $process = Get-CimInstance -ClassName Win32_Process -Filter "ProcessId = $($listener.OwningProcess)"
        if ($process.Name -ne 'java.exe' -or !$process.CommandLine.Contains("$PSScriptRoot\sky-server\target\classes") -or
            !$process.CommandLine.Contains('com.sky.SkyApplication') -or !$process.CommandLine.Contains('-Dcwy.login.demo=true')) {
            throw 'This is not the login-demo process. Stop it separately.'
        }
        Stop-Process -Id $process.ProcessId
        Write-Host 'Login demo stopped.'
    }
    return
}
if ($StopDatabase) {
    Write-Host 'MySQL is managed by phpStudy. No service was stopped.'
    return
}

# 和 application.yml 一样，优先使用环境变量，再读当前用户的本机配置。
$client = Join-Path $MySqlHome 'bin\mysql.exe'
if (!(Test-Path -LiteralPath $client)) { throw "Missing MySQL client: $client" }
$props = Join-Path $env:USERPROFILE '.cwy-kehuduan\xiaopi\connection.properties'
$password = $env:CWY_XIAOPI_PASSWORD
if (!$password -and (Test-Path -LiteralPath $props)) {
    $password = (ConvertFrom-StringData -StringData (Get-Content -LiteralPath $props -Raw -Encoding UTF8)).CWY_XIAOPI_PASSWORD
}
if (!$password) { throw "Set CWY_XIAOPI_PASSWORD or configure $props" }

# 只检查库名、端口和表是否可读。只有显式指定 -Users 才列出账号。
$query = 'SELECT DATABASE() AS db_name, @@port AS db_port, COUNT(*) AS user_count FROM cwy_mysql.user'
if ($Users) { $query = 'SELECT id, username, create_time FROM cwy_mysql.user ORDER BY id' }
$previous = $env:MYSQL_PWD
try {
    # 只传给本次 MySQL 客户端，密码不放进命令行。
    $env:MYSQL_PWD = $password
    & $client --no-defaults --protocol=TCP --host=127.0.0.1 --port=3306 --user=chenweiyu --database=cwy_mysql --connect-timeout=4 --default-character-set=utf8mb4 -t -e $query
    if ($LASTEXITCODE -ne 0) { throw 'Check phpStudy MySQL and the existing cwy_mysql.user table.' }
} finally {
    $env:MYSQL_PWD = $previous
    $password = $null
}
if ($DatabaseOnly -or $Users) { return }

# 已经有后端在运行时，避免重复占用本机端口。
if ([Net.NetworkInformation.IPGlobalProperties]::GetIPGlobalProperties().GetActiveTcpListeners().Port -contains 8081) {
    Write-Host 'Port 8081 is in use. If SkyApplication is already running, open http://127.0.0.1:8081/'
    return
}
# 编译前压缩新放入的球员头像，检查数据库和停止服务时不改文件。
try {
    & (Join-Path $PSScriptRoot 'tools\CompressAvatars.ps1')
} catch {
    Write-Warning "Avatar compression skipped: $($_.Exception.Message)"
}
# 直接编译完成版，使用本机已有的依赖，不要求先生成 Spring Boot 可执行包。
$java = if ($env:JAVA_HOME) { Join-Path $env:JAVA_HOME 'bin\java.exe' } else { 'java.exe' }
$repo = Join-Path $env:USERPROFILE '.m2\repository'
$work = Join-Path $PSScriptRoot 'sky-server\target\login-db-build'
$classes = @('sky-server', 'sky-common', 'sky-pojo') | ForEach-Object { Join-Path $PSScriptRoot "$_\target\classes" }
# 优先使用本机已经下载好的 Maven。
$maven = Get-ChildItem "$env:USERPROFILE\.m2\wrapper\dists\apache-maven-3.9.12-bin" -Filter mvn.cmd -Recurse -File -ErrorAction SilentlyContinue | Select-Object -First 1 -ExpandProperty FullName
if (!$maven) { $maven = 'mvn.cmd' }
# 项目单独使用临时配置，允许读取本地仓库中原先从 public 仓库缓存的插件。
New-Item -ItemType Directory -Path $work -Force | Out-Null
$cfg = Join-Path $work 'offline-plugins.xml'
$local = ([uri]"$repo\").AbsoluteUri
$settings = "<settings><profiles><profile><id>offline</id><pluginRepositories><pluginRepository><id>public</id><url>$local</url></pluginRepository></pluginRepositories></profile></profiles><activeProfiles><activeProfile>offline</activeProfile></activeProfiles></settings>"
[IO.File]::WriteAllText($cfg, $settings, [Text.UTF8Encoding]::new($false))
Write-Host 'Compiling sky-common, sky-pojo and sky-server ...'
$output = & $maven -f "$PSScriptRoot\pom.xml" -o -B -s $cfg -ntp '-Dmaven-resources-plugin.version=3.3.1' '-Dmaven-compiler-plugin.version=3.1' -X compile
if ($LASTEXITCODE -ne 0) {
    $output | Where-Object { $_ -match '^\[ERROR\]' } | Select-Object -First 8
    throw 'Offline compilation failed. Reload Maven in IDEA and start SkyApplication.'
}
# 最后一组编译路径属于 sky-server，另加运行时才用到的 MySQL 驱动。
$line = $output | Where-Object { $_ -match 'classpathElements = \[' } | Select-Object -Last 1
if (!$line) { throw 'Maven classpath unavailable. Start SkyApplication in IDEA.' }
$libs = @(($line -split 'classpathElements = \[')[1].TrimEnd(']') -split ', ' | Where-Object { $_.EndsWith('.jar') -and $_.StartsWith($repo) })
$driver = $output | Select-String 'mysql:mysql-connector-java:jar:([\d.]+):runtime' | Select-Object -First 1
if (!$driver) { throw 'MySQL driver unavailable. Reload Maven in IDEA.' }
$version = $driver.Matches[0].Groups[1].Value
$libs += "$repo\mysql\mysql-connector-java\$version\mysql-connector-java-$version.jar"
$cp = ($classes + $libs) -join ';'
# 兼容本机 JDK 17 启动 Tomcat 时的回环连接。
Write-Host 'After "Started SkyApplication", open http://127.0.0.1:8081/'
& $java '-Dcwy.login.demo=true' '-Dfile.encoding=UTF-8' '-Djdk.net.unixdomain.tmpdir=./cqwm-no-socket-dir' -cp $cp com.sky.SkyApplication
exit $LASTEXITCODE
