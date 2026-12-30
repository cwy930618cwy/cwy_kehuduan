# S03 · UserServiceImpl.java 怎样参与用户管理？

[完成版入口](../../../../../../../../00_用户管理.md) · [打开项目源码](../../../../../../../../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) · [手写目录](../../../../../../../../从零开始/00_手写练习目录.md)

`sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java`

Spring 通过 @Service 创建实现类，负责组合参数、执行分页和判断影响行数。

## 对照 CQWM

[EmployeeServiceImpl.java](../../../../../../../../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/service/impl/EmployeeServiceImpl.java) · [CategoryServiceImpl.java](../../../../../../../../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/service/impl/CategoryServiceImpl.java)

分页的 startPage、Mapper 查询、PageResult 顺序与 EmployeeServiceImpl 相同。编辑用 BeanUtils。删除沿用分类单条删除写法，当前 user 表没有菜品或套餐关联。

## 从哪里进入

在 IDEA 中使用「导航 → 文件」，按上面的模块路径打开 `UserServiceImpl.java`。按编号查一人和注册继续走 S02B 代码。注册只存密码摘要。更新不会调用密码编码器，也不会改变密码。

**关联文件**　[UserService.java](../UserService.java.md) → [UserMapper.java](../../mapper/UserMapper.java.md) → [UserMapper.xml](../../../../../resources/mapper/UserMapper.xml.md) → [PageResult.java](../../../../../../../../sky-common/src/main/java/com/sky/result/PageResult.java.md)

## 按代码顺序读

### [15　实现类引入分页和复制工具](../../../../../../../../从零开始/15_手写练习逐行精讲_UserServiceImpl.java_实现类引入分页和复制工具.md)

同一组参数在接口里只出现于声明，在实现类里才需要真正调用工具。

- 第 3～8 行　与 UserService 使用同一套 DTO 和分页结果。
- 第 9～12 行　UserLoginVO 是单行公开资料，Page 是装着多行的查询结果。
- 第 13～14 行　PageHelper 用于指定页码和数量。
- 第 15～16 行　选 org.springframework.beans.BeanUtils，与 CQWM 员工编辑使用同一工具。

从 UserServiceImpl 继续写，已有的 passwordEncoder、register、login 和 getById 不动。

### [16　把一页数据和总条数一起返回](../../../../../../../../从零开始/16_手写练习逐行精讲_UserServiceImpl.java_把一页数据和总条数一起返回.md)

SQL 里没写 LIMIT，为什么只返回 10 条？答案是调用 Mapper 之前的这一行。

- 第 89～91 行　@Override 表示实现 UserService.pageQuery。
- 第 92～93 行　startPage 记住本次查询的页码和数量，后面紧接目标 Mapper 查询，中间不要插入别的查询。
- 第 94～95 行　Mapper 用同一组条件筛选记录，插件计算总数和本页记录。
- 第 96～97 行　getTotal() 是总条数，getResult() 是本页的资料集合，顺序对应 PageResult 构造方法。

23 条记录，page=3，pageSize=10。total 仍是 23，records 只有最后 3 条。

### [17　把编辑表单复制到实体](../../../../../../../../从零开始/17_手写练习逐行精讲_UserServiceImpl.java_把编辑表单复制到实体.md)

浏览器交给业务层的是 UserDTO，Mapper 的参数类型却是 User。这一步把两种对象接起来。

- 第 99～101 行　实现 update 并接收刚才的 DTO。
- 第 102～103 行　创建一个空的 User，暂时没有访问 MySQL。
- 第 104 行　copyProperties 的第一个参数是来源，第二个参数是接收方。只复制同名的 id 和 username。
- 第 105～106 行　Mapper 执行更新。匹配一行就返回 true，唯一键冲突会交给控制器提示。

将 {"id":7,"username":"xiaoming2"} 复制后，User.passwordHash 仍为空。XML 只更新 username，因此不会清空原密码。

### [18　把删除行数翻译成成功或失败](../../../../../../../../从零开始/18_手写练习逐行精讲_UserServiceImpl.java_把删除行数翻译成成功或失败.md)

页面可能停在旧列表上。点删除时，那条记录可能已被另一个窗口删掉。

- 第 108～110 行　只接收目标的 Long 编号。
- 第 111 行　deleteById 返回 1 时表达式为 true，返回 0 时为 false。
- 第 112 行　结束方法，最下方另外保留类的结束大括号。

第一次删除编号 7 可能影响一行。再次对同一个编号请求删除，业务层会报告没有找到。
