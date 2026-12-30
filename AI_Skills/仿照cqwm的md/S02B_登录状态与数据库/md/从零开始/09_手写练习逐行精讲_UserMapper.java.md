# S02B · 09　把读写文件的类改成数据库接口

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/mapper/UserMapper.java) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/mapper/UserMapper.java) · [文件说明](../sky-server/src/main/java/com/sky/mapper/UserMapper.java.md)

这一课把你原来读写 properties 文件的 `UserMapper` 改成 MyBatis 接口。**使用原有文件，包名和文件名都保留。**

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\mapper\UserMapper.java
```

1. 展开手写版 `sky-server → src → main → java → com.sky → mapper`，打开 `UserMapper.java`。
2. 旧版里有 `@Repository`、`Path file`、文件流和两个 `synchronized` 方法。新版本用数据库，旧的文件读写代码和相关 import 都不再使用。只在手写副本中对照下面的完整内容改写。
3. 先写包名和三个 import。把旧的 `public class UserMapper` 换成 `public interface UserMapper`，上方写 `@Mapper`。
4. 在接口的两只花括号之间依次写三个方法声明。每个方法到分号就结束。

## 用这份接口替换旧文件读写类

```java
// mapper 包是业务层访问数据库的入口。
package com.sky.mapper;

// 用 User 接收查询结果或传入待保存的账号。
import com.sky.entity.User;
// 标记 MyBatis 要为这个接口生成实现对象。
import org.apache.ibatis.annotations.Mapper;
// 给 SQL 中使用的参数命名。
import org.apache.ibatis.annotations.Param;

// MyBatis 根据接口全名找到 UserMapper.xml，再根据方法名选择 SQL。
@Mapper
public interface UserMapper {

    // 注册时插入账号和密码摘要。账号重复时数据库触发唯一键异常。
    void insert(User user);

    // 登录时根据账号读取含密码摘要的记录，没有找到就返回 null。
    User getByUsername(@Param("username") String username);

    // 刷新页面时根据会话中的编号查用户资料，没有找到就返回 null。
    User getById(@Param("id") Long id);
}
```

## 逐行读懂

行号从上面这段代码的第一行算起，空行也计入。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1～2 | `package com.sky.mapper` | 继续使用同一个包，下一课 namespace 要用到这个名字。 |
| 4～5 | `import com.sky.entity.User` | 使用第 07 课写的实体，插入时传进去，查询时返回。 |
| 6～9 | `Mapper、Param` | 两个注解都来自第 01 课引入的 MyBatis。Mapper 标记接口，Param 给查询参数命名。 |
| 11～13 | `@Mapper、interface` | 让 MyBatis 为这个接口提供代理对象。具体 SQL 下一课另写。 |
| 15～16 | `void insert(User user)` | 接收一份待保存的用户数据。旧方法返回 boolean，现在插入成功就正常结束，重名异常交由业务层处理。 |
| 18～19 | `getByUsername` | 括号里是账号字符串。`@Param("username")` 给它起 SQL 能引用的名字。查询返回 User，没找到返回 null。 |
| 21～23 | `getById` | 参数换成第 07 课定义的 Long 类型编号。查询当前用户时用这个方法。 |

### 为什么这里只写 3 个分号？

| 接口中刚写的方法 | 接下来在哪一课把实现补齐 |
| --- | --- |
| insert | 第 10 课，写 INSERT |
| getByUsername | 第 11 课，按账号查 |
| getById | 第 12 课，按编号查 |

这个接口的实现由 MyBatis 提供，不用再建 UserMapperImpl.java。

---

[上一课 · 让登录结果能带回编号、账号和注册时间](08_手写练习逐行精讲_UserLoginVO.java.md) · **[下一课 · 新建映射文件，先写注册的 INSERT](10_手写练习逐行精讲_UserMapper.xml_注册.md)**
