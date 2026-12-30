# S03 · UserController.java 怎样参与用户管理？

[完成版入口](../../../../../../../../00_用户管理.md) · [打开项目源码](../../../../../../../../../../../../sky-server/src/main/java/com/sky/controller/admin/UserController.java) · [手写目录](../../../../../../../../从零开始/00_手写练习目录.md)

`sky-server/src/main/java/com/sky/controller/admin/UserController.java`

管理端接收五种请求。路径前缀是 /admin/user，和上一课 /user/user 并存。

## 对照 CQWM

[EmployeeController.java](../../../../../../../../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/EmployeeController.java) · [CategoryController.java](../../../../../../../../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/CategoryController.java) · [ShopController.java](../../../../../../../../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/ShopController.java)

用 EmployeeController 的新增、分页、查询详情和编辑方式，加上 CategoryController 的删除参数。两个包下同名类的命名处理参照 ShopController。原项目没有这套用户管理路径。

## 从哪里进入

在 IDEA 中使用「导航 → 文件」，按上面的模块路径打开 `UserController.java`。查询读取 URL，新增和编辑读取 JSON，删除同时读目标 id 和会话 userId。只有公开的编号、账号和时间可以返回给浏览器。

**关联文件**　[AdminSessionInterceptor.java](../../interceptor/AdminSessionInterceptor.java.md) → [UserService.java](../../service/UserService.java.md) → [UserPageQueryDTO.java](../../../../../../../../sky-pojo/src/main/java/com/sky/dto/UserPageQueryDTO.java.md) → [UserDTO.java](../../../../../../../../sky-pojo/src/main/java/com/sky/dto/UserDTO.java.md) → [users.js](../../../../../resources/static/users.js.md)

## 按代码顺序读

### [23　在 admin 包另建 UserController](../../../../../../../../从零开始/23_手写练习逐行精讲_UserController.java_在 admin 包另建 UserController.md)

原来的 controller/user/UserController.java 负责用户自己登录。现在要由管理端操作用户，按 CQWM 的分包方式另开一个文件。

- 第 1～9 行　核对 package 结尾为 controller.admin。编辑、注册、查询分别采用三种输入对象。
- 第 10～19 行　引入实体、两种返回结果、业务接口和公开资料类型。
- 第 20～27 行　引入注入、重名异常、文本判断和请求注解。这里的星号表示同一注解包。
- 第 29～32 行　两个同名类在不同包。仿照原项目的 ShopController，用 adminUserController 作为 Bean 名，用 /admin/user 作为地址前缀。
- 第 34～36 行　把原来的 UserService 注入进来，不用新建第二份业务实现。

adminUserController 解决的是 Spring 里的重名。/admin/user 解决的是网页该向哪个地址发送请求。

### [24　先写新增和编辑都会用的判断](../../../../../../../../从零开始/24_手写练习逐行精讲_UserController.java_先写新增和编辑都会用的判断.md)

先把共用的判断写在类底部。后面五个接口都插入到它上面。

- 第 95～96 行　private 表示只供这个控制器内部调用。参数是表单里的账号。
- 第 97 行　hasText 排除 null、空字符串和纯空格。前面成立才执行 trim 和长度判断。
- 第 98 行　结束这个方法，保留文件最后原有的类结束符。

用户表的 username 长度为 64。新增和修改共用这条规则，不再添加手机号、身份证等员工字段。

### [25　新增用户复用注册逻辑](../../../../../../../../从零开始/25_手写练习逐行精讲_UserController.java_新增用户复用注册逻辑.md)

新增用户和自己注册，都需要把一个新账号和密码摘要放进 user 表。直接使用上一课已经写好的方法。

- 第 38～40 行　@PostMapping 没写子路径，因此请求是 POST /admin/user。@RequestBody 把请求体转换成 UserLoginDTO。
- 第 41～43 行　新增要求有账号和非空密码。
- 第 44～46 行　register 内部编码密码、调用 insert、处理唯一键冲突。返回 true 走问号后面，false 走冒号后面。

管理员创建小明后，浏览器仍是管理员自己。这个方法只创建用户，不会改写 Session 里的登录编号。

### [26　让 GET 参数进入分页对象](../../../../../../../../从零开始/26_手写练习逐行精讲_UserController.java_让 GET 参数进入分页对象.md)

这次请求不带 JSON，参数写在地址的问号后面。

- 第 48～50 行　类前缀加 /page。框架根据名字把查询串放进 UserPageQueryDTO。
- 第 51～53 行　page 从 1 开始，pageSize 限制为 1 到 100，防止一次取整张表。
- 第 54～57 行　有关键词时才修剪首尾空格。
- 第 58～59 行　Service 返回 PageResult，控制器用 Result.success 放到 data 里。

查询结果中 `data.total` 给底部总数用，`data.records` 给表格用。

### [27　按编号查详情给编辑框回填](../../../../../../../../从零开始/27_手写练习逐行精讲_UserController.java_按编号查详情给编辑框回填.md)

点编辑先读一次数据库，表单会显示服务器里的当前值。

- 第 61～63 行　路径里的 {id} 是占位符。GET /admin/user/7 会把数字 7 交给参数 id。
- 第 64～68 行　复用原来的 getById，空结果表示用户已经不存在。
- 第 69～70 行　只取 id、username、createTime 三项组装 UserLoginVO。

用编号查一人返回 data.username。搜索列表返回 data.records，两处取值方式不同。

### [28　用 PUT 保存新账号](../../../../../../../../从零开始/28_手写练习逐行精讲_UserController.java_用 PUT 保存新账号.md)

输入新账号后，浏览器把选中行的编号和输入的文字放在同一个请求体里。

- 第 72～74 行　PUT /admin/user 用 UserDTO 接收 JSON。
- 第 75～78 行　必须有目标 ID 和新账号，写入前去掉两端空格。
- 第 79～80 行　正常更新返回成功。编号已不存在时返回提示。
- 第 81～84 行　数据库拒绝重名，捕获 DuplicateKeyException 并告知网页保留输入重新改。

编号 7 改名成功后仍为 7，旧账号不能再用来登录，原密码仍可配合新账号使用。

### [29　把目标编号和当前管理员编号分开](../../../../../../../../从零开始/29_手写练习逐行精讲_UserController.java_把目标编号和当前管理员编号分开.md)

参考 CQWM 分类删除，用问号参数指定一条记录。后端对每个登录用户都保留「不能删除当前登录账号」的保护，即使暂时关闭管理员编号校验也会执行。

- 第 86～88 行　DELETE /admin/user?id=7 的 7 来自请求。currentId 从服务器会话的 userId 取出。
- 第 89～91 行　比较两个编号，不能删除本人。这个判断在后端也执行。
- 第 92～93 行　调用 deleteById，删除一行返回成功，零行提示用户不存在。

管理员 3 可以删除用户 7。请求删除 3 时会提前返回，因此不会执行 DELETE SQL。
