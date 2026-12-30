# S02 · 01　右键“新建”里没有 Java 类，点哪个？

## 已经右击 java，还是没有“Java 类”

**第二张图里，你选对了 `java`。** 左边同时能看到 `AI_Skills` 和下方加粗的三个 `sky-...` 模块，说明这个窗口打开的是完成版。上方手写项目的 `java` 显示为普通文件夹。

### 想在当前窗口继续手写

直接用你截图右侧菜单里的 **目录** 和 **文件**，可以先把这一课写下去，无需改完成版的源码目录设置。

1. 在右侧菜单点第 3 项 **目录**，输入 `com/sky/dto`，按回车。这里用斜杠 `/` 创建三层目录。
2. 展开 `java → com → sky → dto`，右击最后的 **dto**，选 **新建 → 文件**（第 1 项）。输入 `UserLoginDTO.java`，这次要写上 `.java` 后缀。
3. 普通文件打开时是空白的。手写下面两行声明，再把本课的代码补进去。

```java
// 声明文件所在的包，Java 代码里用点号分隔。
package com.sky.dto;

// 类名与文件名 UserLoginDTO.java 对应。
public class UserLoginDTO {
}
```

**[接着写第 01 课的字段和注解](../从零开始/01_手写练习逐行精讲_UserLoginDTO.java.md#这个文件的完整写法)**。普通文件和“Java 类”最终都可以写出同一个 `.java` 文件。要让 IDEA 识别手写项目自己的依赖和源码目录，按下文单独打开手写工程。

### 想让 IDEA 显示“Java 类”

左侧长菜单倒数第二项 **将目录标记为** 就在 **图表** 上面。展开它可以找到 **源根（Sources Root）**。这个操作会影响当前窗口所属的模块，所以先按下文第一步打开手写项目，避免把练习代码加入完成版。若手写窗口里的 `java` 仍是普通目录，再在那个窗口标记源根。

[JetBrains 官方说明 · 源码目录标记](https://www.jetbrains.com/help/idea/content-roots.html) · [JetBrains 官方说明 · 新建多层目录和文件](https://www.jetbrains.com/help/idea/add-items-to-project.html)

## 如果选中的是带齿轮的 properties 文件

第一张图里先按 `Esc` 关掉菜单。蓝色高亮的“TypeScript 文件”用来写 TypeScript。“资源包”会创建 `.properties` 文件。

截图里有两个容易点错的地方。

- 左边齿轮图标那行的完整名字是 `com.sky.dto.properties`。它是一个配置文件，先留着就行。要右击的是它**上面一行的 `java` 文件夹**。
- 你现在从完成版窗口展开了 `AI_Skills` 里的手写工程。手写工程有自己的 `pom.xml`。先单独打开它，让 IDEA 按 Maven 工程识别里面的 Java 源码目录。

## 第一步　打开手写项目

1. 点 IDEA 左上角的 **☰ → 文件 → 打开**。
2. 选择下面这个文件。它和手写项目里的三个 `sky-...` 文件夹在同一层。

   ```text
   E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\pom.xml
   ```

3. 弹出选择时点 **作为项目打开（Open as Project）**。如果问在哪个窗口打开，选 **新窗口**。等 Maven 加载完，再在新窗口里操作。

[JetBrains 官方说明 · 打开已有 Maven 项目](https://www.jetbrains.com/help/idea/maven-support.html)

## 第二步　一次建好包和类

如果刚才已经用“新建 → 文件”创建了 `UserLoginDTO.java`，直接打开它继续写，跳过本步。

展开左侧的项目树，找到下面标出的那一行。

```text
学习仿照cqwm项目
└─ sky-pojo
   └─ src
      └─ main
         └─ java                     ← 右击这一行
            └─ com.sky.dto.properties   先放着
```

1. 右击 **java → 新建 → Java 类**，也可以选中 `java` 后按 `Alt + Insert`，再选 **Java 类**。
2. 在名称框里输入下面这一整行，末尾不用加 `.java`。

   ```text
   com.sky.dto.UserLoginDTO
   ```

3. 类型选 **类（Class）**，按回车。IDEA 会把前半段 `com.sky.dto` 当作包名，把最后的 `UserLoginDTO` 当作类名。用这种写法就可以跳过原课件里单独建包的步骤。

| 你右击的位置 | 在“新建 → Java 类”里输入 |
| --- | --- |
| `java` 源码目录，包还没建 | `com.sky.dto.UserLoginDTO` |
| 已经建好的 `com.sky.dto` 包 | `UserLoginDTO` |

[JetBrains 官方说明 · 创建 Java 包和类](https://www.jetbrains.com/help/idea/add-items-to-project.html)

## 如果右击 java 仍然只有“目录”和“文件”

> 重新加载时遇到 `spring-security-crypto:5.5.8` 下载失败？打开[这次 Maven 403 的处理说明](01_Maven重新加载时密码库报403.md)。

先在新窗口右侧 **Maven** 面板点 **重新加载所有 Maven 项目**。如果 `sky-pojo/src/main/java` 仍显示为普通目录，右击这个 **java** 文件夹，选择 **将目录标记为 → 源根（Sources Root）**。再右击它选 **新建 → Java 类**。只标记 `java` 这一层。

## 原课件说的“各保留一份”是什么意思？

新文件位于 `sky-pojo/src/main/java/com/sky/dto/UserLoginDTO.java`。IDEA 会生成下面这样的骨架。这里的中文注释是为了说明每一行。

```java
// 这个类属于 com.sky.dto 包。
package com.sky.dto;

// 这个类接收注册和登录时填写的账号和密码。
public class UserLoginDTO {
    // 后面把 username 和 password 两个字段写在这里。
}
```

如果编辑器里已经有了 `package com.sky.dto;` 和 `public class UserLoginDTO { ... }`，这两处各留一次就够了。下一步把 `import` 写在包声明下方，`@Getter` 和 `@Setter` 写在类名上方，两个字段写进类的大括号里。

**[回到第 01 课，接着写 UserLoginDTO](../从零开始/01_手写练习逐行精讲_UserLoginDTO.java.md#这个文件的完整写法)**
