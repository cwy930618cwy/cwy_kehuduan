# S03 · 12　按主键删除一条记录

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/src/main/resources/mapper/UserMapper.xml) · [完成版源码](../../../../../sky-server/src/main/resources/mapper/UserMapper.xml) · [文件说明](../sky-server/src/main/resources/mapper/UserMapper.xml.md)

**把 Mapper 接口和 SQL 配对**　CQWM 员工管理提供启用和禁用。用户要求的是删除，所以单独对照分类管理的 deleteById。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\mapper\UserMapper.xml
```

1. 展开 `sky-server → src → main → resources → mapper`，双击 `UserMapper.xml`。
2. 打开原有的 UserMapper.xml，定位最后的 `</mapper>`。把新语句写在它上方，保留原来的 insert、getByUsername、getById。

## 这次只写这一段

```xml
    <!-- 按主键删除一行，保留其他用户。 -->
    <delete id="deleteById">
        DELETE FROM `user` WHERE id = #{id}
    </delete>
```

## 逐行读懂

表中行号对照上方链接里的完成版 `UserMapper.xml` 第 42～45 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 42～43 | delete 表明这是删除语句，deleteById 对应接口名。 |
| 44 | 从 user 表按主键选定一行。#{id} 来自 @Param("id")，不能去掉 WHERE。 |
| 45 | 关掉 delete 后，原文件的 </mapper> 仍保留在最后。 |

**把它放进这次操作里看**　这是物理删除。执行成功后这条记录不再存在。退出登录只结束会话，和这里的操作不同。

**对照出处**　[EmployeeMapper.xml](../../../../../../cwy_java_cqwm/sky-server/src/main/resources/mapper/EmployeeMapper.xml) · [CategoryMapper.xml](../../../../../../cwy_java_cqwm/sky-server/src/main/resources/mapper/CategoryMapper.xml)

---

[上一课 · 只修改指定用户的账号](11_手写练习逐行精讲_UserMapper.xml_只修改指定用户的账号.md) · **[下一课 · 在业务接口中引入三个类型](13_手写练习逐行精讲_UserService.java_在业务接口中引入三个类型.md)**
