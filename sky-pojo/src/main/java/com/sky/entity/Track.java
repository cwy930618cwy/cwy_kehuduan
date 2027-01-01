// entity 包里的 Track 对应数据库 track 表的一行轨迹记录。
package com.sky.entity;

// 为业务层生成读取字段的方法。
import lombok.Getter;
// 为 MyBatis 查询结果提供写入字段的方法。
import lombok.Setter;
// 表示轨迹最后更新的时间。
import java.time.LocalDateTime;

// Demo 阶段查自己库里的 mock 轨迹，后续替换真实数据源时仍用这个实体承接。
@Getter
@Setter
public class Track {

    // 数据库自动分配的主键。
    private Long id;

    // 物流单号，Demo 里用来匹配用户输入的一句话。
    private String trackingNumber;

    // 当前状态，例如已到仓、派送中、已签收。
    private String status;

    // 最新一条路由描述，例如"已到深圳仓"。
    private String lastRoute;

    // 这条轨迹的最后更新时间。
    private LocalDateTime updatedAt;
}
