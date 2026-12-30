# 36　Result.success(toVO(user)) 里哪行真正给 data 赋值？

小明登录　/　[上一课 · 35](35_从User挑三项给VO.md) · [分步目录](00_分步学习目录.md) · [手写顺序](../从零开始/00_手写练习目录.md)

切到 `sky-common/src/main/java/com/sky/result/Result.java`，找到两个同名的 success。

[Result.java](../../../../../sky-common/src/main/java/com/sky/result/Result.java) · 第 22–36 行

```java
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
```

Java 根据参数选择同名方法。控制器传进一个 VO，先进入第 31 行带参数的版本。在这个版本里，又调用一次不带参数的版本。

| 真正执行的顺序 | 代码位置 | 此时发生了什么 |
| --- | --- | --- |
| 1 | 第 31 行 | 形参 object 接到 VO |
| 2 | 第 33 行 | 先调用无参 success() |
| 3 | 第 25–27 行 | 创建 Result，把 code 设成 1，交还给第 33 行 |
| 4 | 第 34 行 | `result.data = object` 把刚才的 VO 放进去 |
| 5 | 第 35 行 | 把装好资料的 Result 返回给控制器 |

### 尖括号里那个 T

在这次调用里，把 T 读成 UserLoginVO。`Result<UserLoginVO>` 的意思就是“data 可以装 UserLoginVO 的返回对象”。以前的注册只调用无参版本，所以没有第 4 步。

```text
Result
├─ code = 1
├─ msg  = null
└─ data → UserLoginVO
           ├─ id = 7
           ├─ username = xiaoming
           └─ createTime = 小明注册时的时间
```

---

sky-common 确定外层的三个字段，sky-pojo 确定 data 内层的三个字段。

[下一课 · 37　控制器没写字符串拼接，网页为什么能收到 JSON？](37_Java对象怎样变成JSON.md)
