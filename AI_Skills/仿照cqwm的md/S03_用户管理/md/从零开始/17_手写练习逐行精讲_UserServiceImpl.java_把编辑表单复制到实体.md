# S03 · 17　把编辑表单复制到实体

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) · [文件说明](../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java.md)

**把 SQL 交给业务层调用**　浏览器交给业务层的是 UserDTO，Mapper 的参数类型却是 User。这一步把两种对象接起来。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\service\impl\UserServiceImpl.java
```

1. 展开 `sky-server → src → main → java → com → sky → service → impl`，双击 `UserServiceImpl.java`。
2. 在 UserServiceImpl.java 里定位最后一个顶格的 `}`，在它前面另起一行。下面这段写在类或接口内部，不能放进上一个方法里。

## 这次只写这一段

```java
    // 接收编辑表单，返回是否匹配到目标。重名异常交给管理端处理。
    @Override
    public boolean update(UserDTO userDTO) {
        // 编辑 DTO 只有 id、username，复制到实体后交给 Mapper。
        User user = new User();
        BeanUtils.copyProperties(userDTO, user);
        return userMapper.update(user) == 1;
    }
```

## 逐行读懂

表中行号对照上方链接里的完成版 `UserServiceImpl.java` 第 99～106 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 99～101 | 实现 update 并接收刚才的 DTO。 |
| 102～103 | 创建一个空的 User，暂时没有访问 MySQL。 |
| 104 | copyProperties 的第一个参数是来源，第二个参数是接收方。只复制同名的 id 和 username。 |
| 105～106 | Mapper 执行更新。匹配一行就返回 true，唯一键冲突会交给控制器提示。 |

**把它放进这次操作里看**　将 {"id":7,"username":"xiaoming2"} 复制后，User.passwordHash 仍为空。XML 只更新 username，因此不会清空原密码。

**对照出处**　[EmployeeServiceImpl.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/service/impl/EmployeeServiceImpl.java) · [CategoryServiceImpl.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/service/impl/CategoryServiceImpl.java)

---

[上一课 · 把一页数据和总条数一起返回](16_手写练习逐行精讲_UserServiceImpl.java_把一页数据和总条数一起返回.md) · **[下一课 · 把删除行数翻译成成功或失败](18_手写练习逐行精讲_UserServiceImpl.java_把删除行数翻译成成功或失败.md)**
