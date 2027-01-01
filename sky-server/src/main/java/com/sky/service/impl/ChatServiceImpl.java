// impl 包放业务接口的具体实现。
package com.sky.service.impl;

// 接收用户一句话的请求数据。
import com.sky.dto.ChatMessageDTO;
// 一行轨迹记录。
import com.sky.entity.Track;
// 负责读写 MySQL 中的轨迹记录。
import com.sky.mapper.TrackMapper;
// 规定查货和对话的方法签名。
import com.sky.service.ChatService;
// 调 DeepSeek 抽单号和润色回答。
import com.sky.util.DeepSeekClient;
// 一句话查货的响应。
import com.sky.vo.ChatReplyVO;
// 返回给客户端的一段轨迹明细。
import com.sky.vo.TrackVO;
// 复制同名的编号、单号、状态等字段。
import org.springframework.beans.BeanUtils;
// 让 Spring 注入数据访问对象和 AI 客户端。
import org.springframework.beans.factory.annotation.Autowired;
// 把业务实现类交给 Spring 创建。
import org.springframework.stereotype.Service;
// 空的轨迹列表用不可变集合表示。
import java.util.Collections;
// 聊天响应里携带的轨迹明细列表。
import java.util.List;

// Spring 创建这个对象，控制器调用 ChatService 时执行这里的代码。
@Service
public class ChatServiceImpl implements ChatService {

    // 注入按单号查轨迹的 Mapper。
    @Autowired
    private TrackMapper trackMapper;

    // 注入调 DeepSeek 的工具类。
    @Autowired
    private DeepSeekClient deepSeekClient;

    // Step 1：按单号查自己库里的 mock 轨迹，查不到返回 null。
    @Override
    public TrackVO queryTrack(String number) {
        // 按单号取最新一条轨迹。
        Track track = trackMapper.getByNumber(number);
        if (track == null) {
            return null;
        }
        // 把实体字段复制到 VO，只暴露可展示的内容。
        TrackVO trackVO = new TrackVO();
        BeanUtils.copyProperties(track, trackVO);
        return trackVO;
    }

    // Step 2：一句话查货的完整编排——抽单号、查轨迹、润色成口语。
    @Override
    public ChatReplyVO chat(ChatMessageDTO chatMessageDTO) {
        // 先让 DeepSeek 从原话里抽出单号（或降级用正则提取）。
        String number = deepSeekClient.extractNumber(chatMessageDTO.getMessage());
        if (number == null) {
            // 没识别到单号，直接提示用户补上。
            return reply("没听出要查哪个单号，麻烦带上物流单号再说一次～", Collections.emptyList());
        }

        // 拿单号去查 mock 轨迹表，这一步就是"手"，后续可替换成真实数据源。
        TrackVO trackVO = queryTrack(number);
        if (trackVO == null) {
            // 单号识别到了但库里没有，如实告知。
            return reply("没查到单号 " + number + " 的轨迹，请确认单号是否正确", Collections.emptyList());
        }

        // 把查到的轨迹拼成事实文本，喂回模型润色成一句人话。
        String trackText = "单号：" + trackVO.getTrackingNumber()
                + "，当前状态：" + trackVO.getStatus()
                + "，最新路由：" + trackVO.getLastRoute();
        String answer = deepSeekClient.polish(chatMessageDTO.getMessage(), trackText);

        // 回答和轨迹明细一起返回给前端。
        return reply(answer, Collections.singletonList(trackVO));
    }

    // 组装聊天响应的便捷方法。
    private ChatReplyVO reply(String answer, List<TrackVO> tracks) {
        ChatReplyVO vo = new ChatReplyVO();
        vo.setReply(answer);
        vo.setTrack(tracks);
        return vo;
    }
}
