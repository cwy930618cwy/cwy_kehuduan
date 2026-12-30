# 11　login-demo.cmd 是谁写的？我怎么没写过？

> **以下保留旧脚本的来历。** 现在根目录的 [login-demo.cmd](../login-demo.cmd.md) 连接小皮已有的 `cwy_mysql`，只读检查后启动 Java，不再建库、建表或启停 MySQL。

**这是我（Codex）给你写的。** 你当时说“先把登录搞通，先跑通一个案例”，我就在 S02B 完成版的根目录加了 `login-demo.cmd` 和 `login-demo.ps1`，让你能用一次双击启动练习数据库和 Java 后端。

前面讲数据库时，我直接让你输入了 `.\login-demo.cmd -Users`，漏讲了这条命令用到的文件是我后来加的。**你没有漏写哪一课，也不用下载这个文件。**

[回到数据库目录](00_打开数据库从这里开始.md) · [第 01 课 · 启动练习库](01_先启动练习数据库.md)

## 第一步　先找到这两个文件

在 IDEA 按 **Alt + 1**，展开最上面的 `cwy_kehuduan`。先留在和根 `pom.xml` 同一层。

```text
E:\kehuduan\cwy_kehuduan
├─ login-demo.cmd             ← 我加的，只有 4 行
├─ login-demo.ps1             ← 我加的，实际准备数据库、执行查询、启动后端
├─ pom.xml
├─ sky-server
└─ AI_Skills
   └─ 学习仿照cqwm项目         ← 你的手写版，里面没有这两个脚本
```

我核对了本机的 CQWM 参考项目和你的手写项目，两边的根目录都没有这两个脚本。它们也不会因为你装了 MySQL、导入 Maven 项目或新建 Spring Boot 工程就自动出现。

只想看代码时，可以在 IDEA 编辑器里打开，或者在资源管理器里右击文件，选 **打开方式 → 记事本**。在资源管理器双击 `.cmd` 会执行它。

## 第二步　分清两个都叫 cmd 的东西

| 你看到的名字 | 谁提供的 | 在这里做什么 |
| --- | --- | --- |
| `C:\Windows\System32\cmd.exe` | Windows 自带 | 读取并执行批处理文件里的命令 |
| [login-demo.cmd](../../../../../login-demo.cmd) | 我为这个案例写的文本文件 | 找到旁边的 PowerShell 脚本，把参数传给它 |
| [login-demo.ps1](../../../../../login-demo.ps1) | 我为这个案例写的 PowerShell 脚本 | 根据参数决定启动练习库、查看数据，还是继续启动后端 |
| `mysqld.exe` 和 `mysql.exe` | 你电脑上已有的 phpStudy 里的 MySQL | 前者运行数据库服务，后者连接服务并执行 SQL |

`login-demo` 是我取的文件名，意思是“登录演示”。`.cmd` 是 Windows 批处理文件的扩展名。你之前在文件夹地址栏输入的 `powershell`，则是用来打开能输入命令的终端。

## 第三步　打开 login-demo.cmd，逐行看它写了什么

这是项目里现有的完整 4 行。你只需要读，不用再建一份。

```bat
@echo off
cd /d "%~dp0"
powershell.exe -NoProfile -ExecutionPolicy RemoteSigned -File "%~dp0login-demo.ps1" %*
if errorlevel 1 pause
```

| 行 | 看哪里 | 用小明登录的例子理解 |
| --- | --- | --- |
| 1 | `@echo off` | 运行时省去逐条回显命令，窗口里主要显示脚本的输出。 |
| 2 | `cd /d` | 把当前工作目录切换到这个批处理文件所在的目录，必要时一起切换盘符。 |
| 2 | `%~dp0` | 在你这里会展开成 `E:\kehuduan\cwy_kehuduan\`，所以能找到同目录的脚本。 |
| 3 | `powershell.exe`、`-File` | 调用 PowerShell，让它运行旁边的 `login-demo.ps1`。 |
| 3 | `-NoProfile`、`-ExecutionPolicy RemoteSigned` | 这次启动不加载个人配置，并给这个 PowerShell 进程指定脚本执行策略。 |
| 3 | `%*` | 把文件名后面附加的参数继续传下去，例如 `-Users`。 |
| 4 | `if errorlevel 1 pause` | 如果上一条命令的退出码大于或等于 1，就暂停，给你时间看报错。 |

## 第四步　为什么加上 -Users 就能看到数据库里的账号？

把你在第 02 课输入的这一行拆开。

```powershell
.\login-demo.cmd -Users
```

- `.\` 表示到当前文件夹里找，所以之前先让你进入项目根目录。
- `login-demo.cmd` 是要运行的文件。
- `-Users` 是我在 `login-demo.ps1` 里写的一个开关。它的含义由那份脚本决定。

```text
你输入 .\login-demo.cmd -Users
          ↓
.cmd 第 3 行通过 %* 把 -Users 传给 .ps1
          ↓
.ps1 识别到 -Users，调用电脑里已有的 mysql.exe
          ↓
连接 127.0.0.1:13306，查询 cwy_login 库的 user 表
          ↓
PowerShell 窗口显示编号、账号、注册时间
```

在 [login-demo.ps1](../../../../../login-demo.ps1) 中按 **Ctrl + F** 搜 `SELECT id, username`，就能找到真正查数据的这句 SQL。

```sql
SELECT id, username, create_time FROM cwy_login.user ORDER BY id
```

这里列出了三列，所以你能看到三项资料。脚本从本机管理配置读取连接信息，数据库已经运行时，这条查看命令不用你再手填口令，也不需要 Java 后端运行。

## 第五步　什么时候用它？手写时要不要写？

| 你想做的事情 | 对应操作 |
| --- | --- |
| 手写注册、登录和查询代码 | 继续看[手写课](../从零开始/00_手写练习目录.md)，两个脚本都不用抄 |
| 只准备练习数据库 | `.\login-demo.cmd -DatabaseOnly` |
| 查看已经注册的账号 | 数据库运行后输入 `.\login-demo.cmd -Users` |
| 同时启动练习库和网页后端 | 在资源管理器双击 `login-demo.cmd`，不带参数 |
| 想用鼠标看表格 | 数据库运行后，按[第 03 课](03_在IDEA打开数据库面板.md)在 IDEA 里连接，之后可直接[点开 user 表](07_点开user表看每一行.md) |

第一次用脚本准备练习库时，它会在当前用户目录下建立独立的数据目录，创建 `cwy_login` 库和连接账号，并执行 [login.sql](../../../../../sky-server/src/main/resources/db/login.sql) 建表。**注册的账号存放在 MySQL 里**。你在 IDEA 看表时，IDEA 也可以直接连接这个运行中的库，不必每次都执行 `-Users`。
