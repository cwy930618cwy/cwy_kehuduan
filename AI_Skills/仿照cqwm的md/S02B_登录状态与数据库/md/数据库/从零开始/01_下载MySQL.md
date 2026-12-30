# 01　电脑上没有 MySQL，先下载哪两个文件？

> **仅供在空白电脑独立安装 MySQL 时学习。** 你在小皮已经用 `chenweiyu` 连上了 `cwy_mysql`。本机直接读[建库笔记](../小皮从零开始/建库.md)或[下一步，配置 Java](../小皮从零开始/08_让Java连接小皮.md)，跳过本页操作。

[从零建库目录](00_从一台空白电脑开始.md)

桌面上什么开发软件都没有也可以开始。本课先下载 Windows 版 **MySQL Community Server 8.4 LTS**，它包含数据库服务程序和配置向导。补丁号以下载页为准。

## 第一步　看电脑是什么系统

1. 按 **Win + I**，打开 **系统 → 系统信息**，部分版本叫“关于”。
2. 看“系统类型”。这套步骤对应 **64 位操作系统、基于 x64 的处理器**。
3. 安装运行库和注册 Windows 服务时可能需要管理员确认。准备好能安装软件的 Windows 账号。

## 第二步　准备微软运行库

MySQL 8.4 的 Windows 版本用到了微软的 Visual C++ 运行库。参见 [MySQL 的安装要求](https://dev.mysql.com/doc/refman/8.4/en/windows-installation.html)和[微软的运行库说明](https://learn.microsoft.com/zh-cn/cpp/windows/latest-supported-vc-redist?view=msvc-170)。

1. 打开微软提供的 [x64 运行库安装包](https://aka.ms/vc14/vc_redist.x64.exe)。
2. 在浏览器按 **Ctrl + J** 找到下载，打开 `vc_redist.x64.exe`。
3. 若尚未安装，阅读条款、同意后点 **Install / 安装**。如果提示已有相同或较新版本，关闭即可，保留原来的版本。
4. 安装器提示重启时，重启后再继续。这里不用安装整个 Visual Studio。

## 第三步　下载真正的服务器

1. 打开 [MySQL Community Server 8.4 官方下载页](https://dev.mysql.com/downloads/mysql/8.4.html)。
2. 版本选择 **8.4 系列 LTS**，操作系统选 **Microsoft Windows**。
3. 在名称里找 **Windows (x86, 64-bit), MSI Installer** 这一行，点右边的 **Download**。用文件扩展名区分，结尾是 `.msi`。
4. 如果出现 Oracle 登录页，找页面下面可以直接开始下载的链接。回到浏览器下载列表。

```text
下载文件夹
├─ vc_redist.x64.exe            微软运行库
└─ mysql-8.4.…-winx64.msi      下一课双击这个，省略号表示版本号
```

本课后续用 MSI 自带的配置向导。ZIP 压缩包、Workbench 和给 Java 用的 Connector/J 都不是这里要双击的安装包。

---

**[下一步 · 运行安装包，装好 MySQL Server](02_安装服务器.md)**
