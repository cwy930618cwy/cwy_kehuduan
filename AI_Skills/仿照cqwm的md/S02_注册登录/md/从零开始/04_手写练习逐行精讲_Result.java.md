# S02 · 04　注册和登录怎样共用一份返回格式？

**[先看一个例子 · 输错密码时，哪一步用到了 sky-common？](../答疑/04_sky-common是干嘛的_登录时在哪一步用到.md)**

[课程目录](../00_账号密码注册登录.md) · [完成版源码](../../../../../sky-common/src/main/java/com/sky/result/Result.java) · [文件说明](../sky-common/src/main/java/com/sky/result/Result.java.md)

注册成功只要告诉客户端“成功了”，登录成功还需要显示账号。把两种响应上下放在一起看，只有 `data` 的内容不同。

```json
{"code":1,"msg":null,"data":null}
```

```json
{"code":1,"msg":null,"data":{"username":"xiaoming"}}
```

两个接口都用得到这段逻辑，所以把 `Result` 放在 `sky-common`。

## 在 IDEA 里写在哪里

沿用 S01 的手写项目 `AI_Skills/学习仿照cqwm项目`，本课新建 `sky-common/src/main/java/com/sky/result/Result.java`。

1. 在手写项目里展开 `sky-common → src → main → java`。缺少目录时，先在模块下按层级新建目录 `src/main/java`。
2. 右击 `java`，选择 **新建 → 包**，输入 `com.sky.result`。已有这个包时直接打开。
3. 右击 `com.sky.result`，选择 **新建 → Java 类**，输入 `Result`，类型选 **类（Class）**。IDEA 自动生成的 `package` 和类声明各保留一份。

## 这个文件的完整写法

```java
// result 包放各接口共用的返回格式。
package com.sky.result;

// 沿用 CQWM 的结果类定义，支持 Java 对象序列化。
import java.io.Serializable;
// 生成字段的读写方法等，方便 Spring MVC 读取并返回 JSON。
import lombok.Data;

// T 表示这次接口要返回的具体数据类型，由调用方决定。
@Data
public class Result<T> implements Serializable {

    // 业务结果由下面的静态方法设置，1 表示成功，0 表示失败。
    private Integer code;

    // 失败时由控制器传入的提示，成功时默认为 null。
    private String msg;

    // 成功时携带的业务数据，没有数据时默认为 null。
    private T data;

    // 注册成功时控制器无参调用，返回不带数据的成功结果。
    public static <T> Result<T> success() {
        // 每次调用都创建新的结果，避免不同请求共用一个对象。
        Result<T> result = new Result<>();
        result.code = 1;
        return result;
    }

    // 登录成功时控制器传入要展示的对象，返回带有该对象的成功结果。
    public static <T> Result<T> success(T object) {
        // 复用上面的无参方法设置成功标记。
        Result<T> result = success();
        result.data = object;
        return result;
    }

    // 控制器传入失败原因，返回带提示且不携带业务数据的结果。
    public static <T> Result<T> error(String msg) {
        // 只填失败标记与提示，保留 data 的默认值。
        Result<T> result = new Result<>();
        result.code = 0;
        result.msg = msg;
        return result;
    }
}
```

## 逐行读懂

行号从上面文件最上面的包说明注释开始，空行也计入。IDEA 折叠了导入语句时，点 `import` 旁的省略号即可展开。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1～7 | `Serializable`、`Data` | 前者是 Java 对象序列化的标记接口，沿用 CQWM。后者来自 Lombok，生成字段读写等方法。HTTP 响应转 JSON 由 Spring MVC 配合 Jackson 完成。 |
| 9～11 | `Result<T>` | `T` 是类型占位符。用 `Result<UserLoginVO>` 时，接下来看到的 `T data` 就是 `UserLoginVO data`。 |
| 13～20 | 三个字段 | `code` 表示业务是否成功，`msg` 放失败原因，`data` 放具体数据。这里用的都是引用类型，没赋值时为 `null`。 |
| 22～23 | `static <T> Result<T> success()` | `static` 允许直接写 `Result.success()`。方法前的 `<T>` 给静态方法声明自己的类型参数，`Result<T>` 是返回值类型。空括号表示调用时不用传数据。 |
| 24～28 | `new Result<>()` | 创建本次响应，`<>` 让编译器推断类型。把 `code` 设为 `1`，然后返回这个对象。 |
| 30～36 | `success(T object)` | 和前一个方法同名，参数不同，这叫重载。先调用无参 `success()`，再让 `data` 指向传入的对象。 |
| 38～46 | `error(String msg)` | 创建失败结果，把 `code` 设为 `0`。`result.msg = msg` 左边是字段，右边是调用方传来的参数。 |

### 注册时的 Void 是什么？

注册方法会返回完整的 `Result`，所以整个方法有返回值。尖括号里的 `Void` 只说明里面的 `data` 没有额外数据。登录需要返回账号，所以写成 `Result<UserLoginVO>`。

再看重名时的结果。这里的 `0` 表示业务拒绝了这次注册，客户端可以读 `msg` 告诉用户原因。

```json
{"code":0,"msg":"账号已存在","data":null}
```

---

[上一课 · 登录成功为什么只返回账号？](03_手写练习逐行精讲_UserLoginVO.java.md) · **[下一课 · 密码处理工具从哪里来？](05_手写练习逐行精讲_sky-server.pom.xml.md)**
