// 用户端的请求入口放在 controller.user 包。
package com.sky.controller.user;

// 接收用户一句话。
import com.sky.dto.ChatMessageDTO;
// 统一封装成功和失败的结果。
import com.sky.result.Result;
// 编排 AI 与查库。
import com.sky.service.ChatService;
// 一句话查货的响应：回答 + 轨迹明细。
import com.sky.vo.ChatReplyVO;
// 纯查货返回的一段轨迹明细。
import com.sky.vo.TrackVO;
// 让 Spring 注入业务对象。
import org.springframework.beans.factory.annotation.Autowired;
// 判断输入是否有实际内容。
import org.springframework.util.StringUtils;
// 接收按单号查轨迹的 GET 请求。
import org.springframework.web.bind.annotation.GetMapping;
// 接收一句话查货的 POST 请求。
import org.springframework.web.bind.annotation.PostMapping;
// 让 Spring MVC 把 JSON 转换为 Java 对象。
import org.springframework.web.bind.annotation.RequestBody;
// 声明两个接口共用的路径。
import org.springframework.web.bind.annotation.RequestMapping;
// 读取查询参数。
import org.springframework.web.bind.annotation.RequestParam;
// 把方法返回的结果写入响应体。
import org.springframework.web.bind.annotation.RestController;

// 完整地址由类路径和方法路径拼成。
@RestController
@RequestMapping("/user/chat")
public class ChatController {

    // Spring 注入 ChatService 的实现对象 ChatServiceImpl。
    @Autowired
    private ChatService chatService;

    // Step 1 · 纯查货，不接 AI：浏览器敲单号就能出轨迹，先打通"手"。
    @GetMapping("/track/query")
    public Result<TrackVO> queryTrack(@RequestParam("number") String number) {
        // 单号为空时给出提示，避免查库。
        if (!StringUtils.hasText(number)) {
            return Result.error("单号不能为空");
        }
        // 按单号查轨迹，查不到时返回提示。
        TrackVO trackVO = chatService.queryTrack(number.trim());
        return trackVO == null ? Result.error("没查到该单号的轨迹") : Result.success(trackVO);
    }

    // Step 2 · 一句话查货：用户说一句话，AI 听懂单号、查轨迹、再回一句人话。
    @PostMapping
    public Result<ChatReplyVO> chat(@RequestBody ChatMessageDTO chatMessageDTO) {
        // 请求体或内容为空时直接返回提示。
        if (chatMessageDTO == null || !StringUtils.hasText(chatMessageDTO.getMessage())) {
            return Result.error("请输入要查询的内容");
        }
        return Result.success(chatService.chat(chatMessageDTO));
    }
}
