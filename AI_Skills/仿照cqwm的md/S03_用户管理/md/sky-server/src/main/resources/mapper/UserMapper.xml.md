# S03 · UserMapper.xml 怎样参与用户管理？

[完成版入口](../../../../../00_用户管理.md) · [打开项目源码](../../../../../../../../../sky-server/src/main/resources/mapper/UserMapper.xml) · [手写目录](../../../../../从零开始/00_手写练习目录.md)

`sky-server/src/main/resources/mapper/UserMapper.xml`

MyBatis 启动时加载映射，调用 Mapper 时才执行对应语句。

## 对照 CQWM

[EmployeeMapper.xml](../../../../../../../../../../cwy_java_cqwm/sky-server/src/main/resources/mapper/EmployeeMapper.xml) · [CategoryMapper.xml](../../../../../../../../../../cwy_java_cqwm/sky-server/src/main/resources/mapper/CategoryMapper.xml)

筛选方式沿用 EmployeeMapper.xml 的 where、if 和 LIKE。编辑只有一列，直接写 SET。删除沿用 CategoryMapper.xml 的主键条件。

## 从哪里进入

在 IDEA 中使用「导航 → 文件」，按上面的模块路径打开 `UserMapper.xml`。namespace 是 com.sky.mapper.UserMapper。方法名对上 XML id，#{username} 等读取参数。列表只取三列，按 UserLoginVO 全参构造方法的顺序排列。

**关联文件**　[UserMapper.java](../../java/com/sky/mapper/UserMapper.java.md) → [UserServiceImpl.java](../../java/com/sky/service/impl/UserServiceImpl.java.md) → [UserPageQueryDTO.java](../../../../../sky-pojo/src/main/java/com/sky/dto/UserPageQueryDTO.java.md)

## 按代码顺序读

### [10　按账号筛选并按编号倒序](../../../../../从零开始/10_手写练习逐行精讲_UserMapper.xml_按账号筛选并按编号倒序.md)

列表最常见的两种情况是打开页面看全部账号，或者输入 xiao 只看匹配的账号。两种请求共用一条查询。

- 第 24～27 行　pageQuery 对应 Mapper 的同名方法。按 UserLoginVO 构造顺序取三列，故意不查 password_hash。
- 第 28～29 行　where 里有条件才生成 WHERE。if 同时排除 null 和空串。
- 第 30～32 行　CONCAT 把 xiao 两侧加上百分号，LIKE 可以匹配 xiaoming。#{username} 交由 MyBatis 绑定，where 自动去掉前面的 AND。
- 第 33～34 行　按唯一编号倒序。翻页时记录顺序明确，新建用户在最前。

空关键词时不生成 WHERE，结果按编号倒序。只取多少行由后面的 PageHelper 决定。

### [11　只修改指定用户的账号](../../../../../从零开始/11_手写练习逐行精讲_UserMapper.xml_只修改指定用户的账号.md)

编辑第 7 个用户时，SQL 要同时写清楚改哪一列、定位哪一行。

- 第 36～37 行　update 标签的 id 对应 UserMapper.update。
- 第 38 行　SET 左边的 username 是表里的列，右边 #{username} 取 Java 对象的新账号。
- 第 39～40 行　WHERE id = #{id} 只定位指定主键。这行必须连同 UPDATE 一起写。

传入 id 7、username xiaoming2，其他用户、密码摘要和注册时间全部保留。

### [12　按主键删除一条记录](../../../../../从零开始/12_手写练习逐行精讲_UserMapper.xml_按主键删除一条记录.md)

CQWM 员工管理提供启用和禁用。用户要求的是删除，所以单独对照分类管理的 deleteById。

- 第 42～43 行　delete 表明这是删除语句，deleteById 对应接口名。
- 第 44 行　从 user 表按主键选定一行。#{id} 来自 @Param("id")，不能去掉 WHERE。
- 第 45 行　关掉 delete 后，原文件的 </mapper> 仍保留在最后。

这是物理删除。执行成功后这条记录不再存在。退出登录只结束会话，和这里的操作不同。
