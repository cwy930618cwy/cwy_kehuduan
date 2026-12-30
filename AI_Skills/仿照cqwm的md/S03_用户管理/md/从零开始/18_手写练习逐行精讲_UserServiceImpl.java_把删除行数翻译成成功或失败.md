# S03 · 18　把删除行数翻译成成功或失败

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) · [文件说明](../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java.md)

**把 SQL 交给业务层调用**　页面可能停在旧列表上。点删除时，那条记录可能已被另一个窗口删掉。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\service\impl\UserServiceImpl.java
```

1. 展开 `sky-server → src → main → java → com → sky → service → impl`，双击 `UserServiceImpl.java`。
2. 在 UserServiceImpl.java 里定位最后一个顶格的 `}`，在它前面另起一行。下面这段写在类或接口内部，不能放进上一个方法里。

## 这次只写这一段

```java
    // 只接收控制器允许删除的编号，删除一行才报告成功。
    @Override
    public boolean deleteById(Long id) {
        return userMapper.deleteById(id) == 1;
    }
```

## 逐行读懂

表中行号对照上方链接里的完成版 `UserServiceImpl.java` 第 108～112 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 108～110 | 只接收目标的 Long 编号。 |
| 111 | deleteById 返回 1 时表达式为 true，返回 0 时为 false。 |
| 112 | 结束方法，最下方另外保留类的结束大括号。 |

**把它放进这次操作里看**　第一次删除编号 7 可能影响一行。再次对同一个编号请求删除，业务层会报告没有找到。

**对照出处**　[EmployeeServiceImpl.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/service/impl/EmployeeServiceImpl.java) · [CategoryServiceImpl.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/service/impl/CategoryServiceImpl.java)

---

[上一课 · 把编辑表单复制到实体](17_手写练习逐行精讲_UserServiceImpl.java_把编辑表单复制到实体.md) · **[下一课 · 区分登录人和管理员](19_手写练习逐行精讲_AdminSessionInterceptor.java_区分登录人和管理员.md)**
