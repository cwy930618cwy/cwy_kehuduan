// vo 包放准备返回给客户端的数据。
package com.sky.vo;

// 生成供 Spring MVC 输出 JSON 的读取方法。
import lombok.Getter;
// 由业务层设置回答和轨迹明细。
import lombok.Setter;
// 一条回答可以附带多段轨迹明细。
import java.util.List;

// 一句话查货的响应：一句人话回答 + 查到的轨迹明细。
@Getter
@Setter
public class ChatReplyVO {

    // DeepSeek 生成（或兜底拼接）的口语化回答。
    private String reply;

    // 本次命中的轨迹列表，查不到时为空列表。
    private List<TrackVO> track;
}
