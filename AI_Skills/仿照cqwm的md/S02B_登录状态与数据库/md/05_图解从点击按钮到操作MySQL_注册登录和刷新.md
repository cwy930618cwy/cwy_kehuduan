# 05　看图学注册和登录，从点击按钮到 MySQL

[回到第 02 篇逐行讲解](02_从点击按钮到操作MySQL_接口是怎么连到数据库的.md) · [图 1　对比两个按钮](图解/接口与MySQL/01_注册和登录.png) · [图 2　两个端口](图解/接口与MySQL/02_浏览器和数据库的连接.png) · [图 3　四列数据](图解/接口与MySQL/03_两项输入和四列数据.png) · [图 4　登录状态](图解/接口与MySQL/04_登录和刷新.png)

小明在网页填入账号 `xiaoming` 和密码，先点「注册账号」，再点「登录」，最后按 F5。**这三次操作，只有第一次会往用户表里增加记录。**

四张图讲的是 `cwy_kehuduan` 完成版。假设注册成功后小明分到编号 `7`，后面的图都跟着这个人走。编号、时间和数据是举例。用 IDEA 看时，点编辑器右上角的「预览」即可看图，也可以点上面的图名打开大图。

## 图 1　同一张表单，为什么点两个按钮结果不同？

先沿着左边绿色的一列看完注册，再沿着右边蓝色的一列看登录。**重点对照第 4、5 步**，看看 Java 方法名和 SQL 怎么一起变。

![注册和登录逐层对照。注册调用 insert 新增用户，登录调用 getByUsername 查询已有用户。](图解/接口与MySQL/01_注册和登录.png)

在 [index.html 第 57～58 行](../../../../sky-server/src/main/resources/static/index.html) 找两个按钮的 `value`。它决定了 `send(action)` 收到什么，接着 `fetch` 才会发出对应的请求。

| 从哪一行接着看 | 点「注册账号」 | 点「登录」 |
| --- | --- | --- |
| [UserController.java](../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java) | 第 51 行 `userService.register(...)` | 第 64 行 `userService.login(...)` |
| [UserServiceImpl.java](../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) | 第 49 行 `userMapper.insert(user)` | 第 61 行 `userMapper.getByUsername(...)` |
| [UserMapper.xml](../../../../sky-server/src/main/resources/mapper/UserMapper.xml) | 第 7～10 行 `INSERT INTO` | 第 13～16 行 `SELECT ... WHERE` |

## 图 2　Java 怎么知道该操作哪个库、哪张表？

看图中间并排的两个文件。左边选中 `cwy_mysql` 库，右边选中 `user` 表。合起来，这条注册请求最终写进 `cwy_mysql.user`。

![浏览器向 8081 发送请求，Java 通过 MySQL 驱动连接 3306，在 cwy_mysql 库里操作 user 表。](图解/接口与MySQL/02_浏览器和数据库的连接.png)

- 在 [application.yml](../../../../sky-server/src/main/resources/application.yml) 搜 `jdbc:mysql`，能看到数据库地址、端口、库名。`chenweiyu` 是 Java 使用的 MySQL 账号。
- 在 [UserMapper.xml](../../../../sky-server/src/main/resources/mapper/UserMapper.xml) 搜 `INSERT INTO`，能看到表名和要填的列。`xiaoming` 是小明在网页填的账号，会成为 `username` 列中的一个值。

## 图 3　只输入账号和密码，表里为什么有四列？

这次只跟着右边的密码走。网页传来 `password`，业务层算出 `passwordHash`，MyBatis 再把它绑定到 SQL 参数，最终存进 `password_hash` 这一列。

![网页传两项，Java 处理后传给 MyBatis。MySQL 写入账号和密码摘要，再自动生成编号及时间。](图解/接口与MySQL/03_两项输入和四列数据.png)

**哪一行才会触发写入？** 对照 [UserServiceImpl.java 第 45～49 行](../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java)。

```java
// 给内存里的 User 对象填写账号。
user.setUsername(username);
// 把已经算好的密码摘要放进同一个对象。
user.setPasswordHash(passwordHash);
// 调用 Mapper。MyBatis 找到插入语句，再交给 MySQL 执行。
userMapper.insert(user);
```

这里省略了原方法里处理账号重名的 `try/catch`。如果只执行完前两行，数据库不会多出记录。第三行成功执行后，[建表时定义的规则](../../../../sky-server/src/main/resources/db/login.sql) 会让 MySQL 自动分配 `id` 并填好 `create_time`。

注册成功时，控制器调用 `Result.success()`，所以 `data` 为空。登录成功时，控制器调用 `Result.success(toVO(user))`，网页才会收到用户资料。

## 图 4　按 F5 后，网页凭什么知道我是谁？

先看登录成功后分出来的两条箭头。左边的 Session 留在后端，供下一次请求使用。右边的三项资料放进这次响应，供网页立刻显示。

![登录后 Session 保存用户编号，按 F5 访问 me。有编号时按编号查表，没有编号时直接提示请先登录。](图解/接口与MySQL/04_登录和刷新.png)

沿着图的下半段读 [UserController.me() 第 77～93 行](../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java)。

- **第一次打开页面**，会话里还没有 `userId`。第 84 行就返回「请先登录」，没查用户表。
- **登录后按 F5**，后端从会话里取到 `7`，第 87 行调用 `userService.getById(7)`。查到后，[UserLoginVO](../../../../sky-pojo/src/main/java/com/sky/vo/UserLoginVO.java) 带回用户编号、账号和注册时间。
- **退出后再按 F5**，原会话已经失效，网页回到「请先登录」。小明的那条数据库记录仍然在。

以后读其他接口时，也可以像图 1 那样从按钮往下找。先看 **请求发到哪个地址**，再看 **Service 调用了哪个 Mapper 方法**，最后去 **XML 找同名的 SQL**。如果中途已经 `return`，就不用继续往数据库找了。
