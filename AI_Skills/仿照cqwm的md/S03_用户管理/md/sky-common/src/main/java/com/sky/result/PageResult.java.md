# S03 · PageResult.java 怎样参与用户管理？

[完成版入口](../../../../../../../00_用户管理.md) · [打开项目源码](../../../../../../../../../../../sky-common/src/main/java/com/sky/result/PageResult.java) · [手写目录](../../../../../../../从零开始/00_手写练习目录.md)

`sky-common/src/main/java/com/sky/result/PageResult.java`

Service 用它把命中总数和本页多条资料组合起来，Controller 再交给 Result。

## 对照 CQWM

[PageResult.java](../../../../../../../../../../../../cwy_java_cqwm/sky-common/src/main/java/com/sky/result/PageResult.java)

沿用 CQWM 同一包、类名、构造参数和字段名。原文件用原始 List，本课用 List<?> 表示任意元素类型的列表。

## 从哪里进入

在 IDEA 中使用「导航 → 文件」，按上面的模块路径打开 `PageResult.java`。GET /admin/user/page?page=2&pageSize=10 返回的 data.total 是总条数，data.records 是第 2 页数据。

**关联文件**　[UserServiceImpl.java](../../../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java.md) → [UserPageQueryDTO.java](../../../../../../../sky-pojo/src/main/java/com/sky/dto/UserPageQueryDTO.java.md) → [UserController.java](../../../../../../../sky-server/src/main/java/com/sky/controller/admin/UserController.java.md)

## 按代码顺序读

### [05　把总条数和本页记录装在一起](../../../../../../../从零开始/05_手写练习逐行精讲_PageResult.java_把总条数和本页记录装在一起.md)

用户表有 23 条，第 3 页只有 3 条。页面既要显示“共 23 条”，又只能画出 3 行。一个 List 只能直接告诉你这一页有几条。

- 第 1～3 行　包和旧的 Result.java 一致，两个类在同一个 result 目录。
- 第 4～13 行　Lombok 生成构造方法和访问器。List 表示可以放多行，Serializable 沿用 CQWM。
- 第 15～19 行　全参构造方法按字段顺序接收 total、records，空构造保留。
- 第 21～22 行　long total 是符合条件的全部记录数。
- 第 24～26 行　`List<?>` 表示不把公共返回类限定到一个业务类型。本课列表每个元素是 UserLoginVO。

第 3 页会得到 PageResult(23, 三条资料)。最外层 Result 仍然负责 code、msg、data，PageResult 放在 data 里面。
