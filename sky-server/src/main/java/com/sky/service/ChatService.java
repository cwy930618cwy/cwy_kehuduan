// service 包放业务接口。
package com.sky.service;

// 接收用户一句话的请求数据。
import com.sky.dto.ChatMessageDTO;
// 一句话查货的响应：回答 + 轨迹明细。
import com.sky.vo.ChatReplyVO;
// 纯查货返回的一段轨迹明细。
import com.sky.vo.TrackVO;

// 控制器调用这些方法，具体步骤由 ChatServiceImpl 实现。
public interface ChatService {

    // Step 1：按单号直接查轨迹，查不到返回 null。
    TrackVO queryTrack(String number);

    // Step 2：听懂一句话里的单号、查轨迹、再生成一句人话回复。
    ChatReplyVO chat(ChatMessageDTO chatMessageDTO);
}
