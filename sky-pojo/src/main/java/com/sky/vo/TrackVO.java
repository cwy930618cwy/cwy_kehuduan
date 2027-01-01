// vo 包放准备返回给客户端的数据。
package com.sky.vo;

// 生成供 Spring MVC 输出 JSON 的读取方法。
import lombok.Getter;
// 由业务层把实体字段复制到 VO 时写入。
import lombok.Setter;
// 表示轨迹最后更新的时间。
import java.time.LocalDateTime;

// 纯查货接口和聊天接口共用的一段轨迹明细，只暴露可展示的字段。
@Getter
@Setter
public class TrackVO {

    // 数据库生成的主键。
    private Long id;

    // 物流单号。
    private String trackingNumber;

    // 当前状态。
    private String status;

    // 最新一条路由描述。
    private String lastRoute;

    // 最后更新时间。
    private LocalDateTime updatedAt;
}
