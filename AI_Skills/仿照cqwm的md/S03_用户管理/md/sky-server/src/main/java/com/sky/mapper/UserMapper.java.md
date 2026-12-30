# S03 · UserMapper.java 怎样参与用户管理？

[完成版入口](../../../../../../../00_用户管理.md) · [打开项目源码](../../../../../../../../../../../sky-server/src/main/java/com/sky/mapper/UserMapper.java) · [手写目录](../../../../../../../从零开始/00_手写练习目录.md)

`sky-server/src/main/java/com/sky/mapper/UserMapper.java`

MyBatis 为接口创建代理，业务层调用代理时按接口全名和方法名定位 SQL。

## 对照 CQWM

[EmployeeMapper.java](../../../../../../../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/mapper/EmployeeMapper.java) · [CategoryMapper.java](../../../../../../../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/mapper/CategoryMapper.java)

分页和更新参考 EmployeeMapper，按编号删除参考 CategoryMapper。更改操作用 int 返回影响行数，以识别已不存在的目标。

## 从哪里进入

在 IDEA 中使用「导航 → 文件」，按上面的模块路径打开 `UserMapper.java`。pageQuery 接收整份筛选条件，update 用实体的两个属性，deleteById 用 @Param 指定 id。insert 和 getById 继续使用上一课的定义。

**关联文件**　[UserServiceImpl.java](../service/impl/UserServiceImpl.java.md) → [UserMapper.xml](../../../../resources/mapper/UserMapper.xml.md) → [UserPageQueryDTO.java](../../../../../../../sky-pojo/src/main/java/com/sky/dto/UserPageQueryDTO.java.md)

## 按代码顺序读

### [08　给原 Mapper 引入分页类型](../../../../../../../从零开始/08_手写练习逐行精讲_UserMapper.java_给原 Mapper 引入分页类型.md)

上一课已有按账号查一人、按编号查一人和注册。保留这三个方法，只增加列表、更新和删除。

- 第 3～4 行　UserPageQueryDTO 接收整组搜索条件。
- 第 5～6 行　UserLoginVO 已有编号、账号和创建时间，列表正好用到这三项。
- 第 7～8 行　Page 要选 com.github.pagehelper 包。它既能装多行，也能提供 getTotal()。

这里的 import 只让 Java 认识类型。下一步才声明调用数据库的方法。

### [09　声明列表修改删除三个方法](../../../../../../../从零开始/09_手写练习逐行精讲_UserMapper.java_声明列表修改删除三个方法.md)

先把 Java 这边的三个方法名定下来。后面 XML 的三个 id 要逐字相同。

- 第 30～31 行　pageQuery 收一个查询对象，返回 `Page<UserLoginVO>`。尖括号里是每行的类型。
- 第 33～34 行　update 接收已有的 User 实体。int 用来报告数据库返回的行数。
- 第 36～37 行　deleteById 只接收一个编号。@Param 给这个参数命名为 id，XML 用 #{id} 读它。

新增继续调用 insert，详情继续调用 getById。五个管理操作里只要补这三个方法。
