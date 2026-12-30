# S02 · 01　JSON 里的账号和密码，Java 用什么接收？

[课程目录](../00_账号密码注册登录.md) · [完成版源码](../../../../../sky-pojo/src/main/java/com/sky/dto/UserLoginDTO.java) · [文件说明](../sky-pojo/src/main/java/com/sky/dto/UserLoginDTO.java.md)

假设小明点了“注册”，客户端发来一段 JSON。

```json
{"username":"xiaoming","password":"lesson-demo"}
```

这里用的是虚构的练习数据。左侧的 `username` 和 `password` 是两个字段名，右侧的值由用户输入。Java 代码想用 `getUsername()` 读到 `xiaoming`，先要有一个类来接住这两项数据。

DTO 是 Data Transfer Object，中文常叫“数据传输对象”。注册和登录填写的内容一样，所以两个接口共用 `UserLoginDTO`。

## 在 IDEA 里写在哪里

> **右键菜单里找不到“Java 类”，或者只看到带齿轮的 `com.sky.dto.properties`？** 先看[按截图找到正确的 java 目录，一次建好包和类](../答疑/01_新建里没有Java类_怎么创建UserLoginDTO.md)。用这个方法建好后，直接从下方“这个文件的完整写法”继续。

沿用 S01 的手写项目 `AI_Skills/学习仿照cqwm项目`，本课新建 `sky-pojo/src/main/java/com/sky/dto/UserLoginDTO.java`。

1. 在手写项目里展开 `sky-pojo → src → main → java`。缺少目录时，先在模块下按层级新建目录 `src/main/java`。
2. 右击 `java`，选择 **新建 → 包**，输入 `com.sky.dto`。已有这个包时直接打开。
3. 右击 `com.sky.dto`，选择 **新建 → Java 类**，输入 `UserLoginDTO`，类型选 **类（Class）**。IDEA 自动生成的 `package` 和类声明各保留一份。

## 这个文件的完整写法

```java
// dto 包放接收请求参数的类。
package com.sky.dto;

// 生成读取字段的方法，供控制器和业务层取值。
import lombok.Getter;
// 生成写入字段的方法，供 Spring MVC 把 JSON 内容填进来。
import lombok.Setter;

// 注册和登录都只提交账号、密码，两个接口共用这个类。
@Getter
@Setter
public class UserLoginDTO {

    // 用户输入的账号，对应 JSON 中的 username。
    private String username;

    // 本次请求输入的密码，只用于注册或比对。
    private String password;
}
```

## 逐行读懂

**先认识工具**　[Lombok 是什么、JAR 里有什么、为什么要用它](../答疑/01_先认识Lombok_它是什么_里面有什么_为什么要用.md)

**再看代码**　[对照手写代码，看懂 @Getter 和 @Setter 生成的四个方法](../答疑/01_Lombok是什么_Getter和Setter帮我写了什么.md)

行号从上面文件最上面的包说明注释开始，空行也计入。IDEA 折叠了导入语句时，点 `import` 旁的省略号即可展开。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1～2 | `package com.sky.dto;` | 声明这个类属于哪个包。其他模块写 `import com.sky.dto.UserLoginDTO;` 就能引用它。 |
| 4～7 | `import` | 引入 Lombok 的两个注解。S01 已经在 `sky-pojo/pom.xml` 里引入 Lombok。 |
| 9～11 | `@Getter`、`@Setter` | 编译时给两个字段生成读写方法。以账号为例，写入用 `setUsername(...)`，读取用 `getUsername()`。 |
| 12 | `public class UserLoginDTO` | `public` 让 `sky-server` 也能使用这个类。`class` 后是类名，左大括号开始类的内容。 |
| 14～15 | `private String username;` | `private` 让外面通过方法读写字段。账号用字符串表示，这样 `001` 前面的两个零也保留。 |
| 17～18 | `private String password;` | 存本次请求的密码。此时还没有做存储处理。这里不要写固定值，也不要把整个请求对象打印出来。 |
| 19 | `}` | 结束类定义。每个请求可以有自己的 DTO。 |

### 从一段 JSON 到一个对象

等写到第 09 课，控制器参数上会出现 `@RequestBody`。Spring MVC 让 Jackson 读 JSON，创建一个 `UserLoginDTO` 对象，再把同名字段的值填进去。

| JSON 的键 | 填入对象 | 业务层读取 |
| --- | --- | --- |
| `username` | `setUsername("xiaoming")` | `getUsername()` |
| `password` | `setPassword(...)` | `getPassword()` |

`UserLoginDTO` 是类名，`userLoginDTO` 是后面方法里使用的变量名。就像一张表格可以印很多份，每次请求带来的是其中一份。

---

[S02 课程首页](../00_账号密码注册登录.md) · **[下一课 · 保存一条账号记录需要什么？](02_手写练习逐行精讲_User.java.md)**
