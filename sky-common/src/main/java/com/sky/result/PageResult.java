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
