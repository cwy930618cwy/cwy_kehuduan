# S03 · 05　把总条数和本页记录装在一起

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-common/src/main/java/com/sky/result/PageResult.java) · [文件说明](../sky-common/src/main/java/com/sky/result/PageResult.java.md)

**接收条件，封装结果**　用户表有 23 条，第 3 页只有 3 条。页面既要显示“共 23 条”，又只能画出 3 行。一个 List 只能直接告诉你这一页有几条。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-common\src\main\java\com\sky\result\PageResult.java
```

1. 在手写区展开 `sky-common → src → main → java → com → sky → result`。缺少哪一级目录就在它的上一级右击 **新建 → 目录**，只填缺少的名字。
2. 右击最后一级目录，选 **新建 → 文件**，输入 `PageResult.java`。如果用「新建 → Java 类」，只保留一份 package、类声明和最后的大括号。
3. 把下面这份完整文件写进去。

## 这次只写这一段

```java
// 公共分页结果。
package com.sky.result;

// 生成按字段顺序赋值的构造方法。
import lombok.AllArgsConstructor;
// 生成访问器。
import lombok.Data;
// 保留空构造方法。
import lombok.NoArgsConstructor;
// 与 CQWM 一样支持序列化。
import java.io.Serializable;
// 保存当前页的多条记录。
import java.util.List;

// 业务层创建，控制器把它放进 Result.data。
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PageResult implements Serializable {

    // 符合筛选条件的总条数，来自 Page.getTotal()。
    private long total;

    // 当前页的记录，元素类型由具体的查询决定。
    private List<?> records;
}
```

## 逐行读懂

表中行号对照上方链接里的完成版 `PageResult.java` 第 1～26 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 1～3 | 包和旧的 Result.java 一致，两个类在同一个 result 目录。 |
| 4～13 | Lombok 生成构造方法和访问器。List 表示可以放多行，Serializable 沿用 CQWM。 |
| 15～19 | 全参构造方法按字段顺序接收 total、records，空构造保留。 |
| 21～22 | long total 是符合条件的全部记录数。 |
| 24～26 | `List<?>` 表示不把公共返回类限定到一个业务类型。本课列表每个元素是 UserLoginVO。 |

**把它放进这次操作里看**　第 3 页会得到 PageResult(23, 三条资料)。最外层 Result 仍然负责 code、msg、data，PageResult 放在 data 里面。

**对照出处**　[PageResult.java](../../../../../../cwy_java_cqwm/sky-common/src/main/java/com/sky/result/PageResult.java)

---

[上一课 · 补上 CQWM 的分页兼容配置](04_手写练习逐行精讲_application.yml_补上 CQWM 的分页兼容配置.md) · **[下一课 · 用一个对象接收三个查询参数](06_手写练习逐行精讲_UserPageQueryDTO.java_用一个对象接收三个查询参数.md)**
