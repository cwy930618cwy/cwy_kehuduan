// util 包放与外部系统通信的工具类。
package com.sky.util;

// 用 Jackson 组装请求体和解析 DeepSeek 返回的 JSON。
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
// 打印调用失败原因，便于演示时排查。
import lombok.extern.slf4j.Slf4j;
// 读取配置里的模型地址、密钥和模型名。
import org.springframework.beans.factory.annotation.Value;
// 交给 Spring 管理，供业务层注入。
import org.springframework.stereotype.Component;
// 发送 HTTP POST 请求。
import org.springframework.http.HttpEntity;
// 设置请求头的内容类型和鉴权信息。
import org.springframework.http.HttpHeaders;
// 声明请求体是 JSON。
import org.springframework.http.MediaType;
// 用 RestTemplate 调 DeepSeek 的 OpenAI 兼容接口。
import org.springframework.web.client.RestTemplate;
// 组装请求参数和返回结果都要用 LinkedHashMap 保持字段顺序。
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// 封装对 DeepSeek 的两轮对话：先抽单号(function calling)，再把轨迹润色成一句人话。
@Slf4j
@Component
public class DeepSeekClient {

    // 密钥放在本机 connection.properties，通过环境变量 DEEPSEEK_API_KEY 引用。
    @Value("${deepseek.api-key:}")
    private String apiKey;

    // OpenAI 兼容的接口地址，允许用环境变量覆盖。
    @Value("${deepseek.base-url:https://api.deepseek.com}")
    private String baseUrl;

    // 选便宜且支持 tools 的对话模型。
    @Value("${deepseek.model:deepseek-chat}")
    private String model;

    // Spring Web 自带的 HTTP 客户端，不额外引入第三方依赖。
    private final RestTemplate restTemplate = new RestTemplate();

    // Jackson 的对象映射器，用来读写 JSON 树。
    private final ObjectMapper objectMapper = new ObjectMapper();

    // 从一句话里提取 6 位以上连续数字，作为 function calling 不可用时的降级方案。
    private static final Pattern NUMBER_PATTERN = Pattern.compile("\\d{6,}");

    // 第一轮：告诉模型有一个 query_track 工具，让它从用户原话里抽出单号。
    public String extractNumber(String message) {
        // 系统提示只要求模型抽单号，不要自己编轨迹。
        Map<String, Object> system = message("system", "你是物流查货助手，用户会用一句话问某票货到哪了。"
                + "如果用户给出了物流单号，就调用 query_track 工具，不要自己编造轨迹。");

        // 把用户原话作为本轮输入。
        Map<String, Object> user = message("user", message);

        // 声明可供模型调用的工具，参数只有一个必填的单号。
        Map<String, Object> numberParam = new LinkedHashMap<>();
        numberParam.put("type", "string");
        numberParam.put("description", "物流/转单号");

        Map<String, Object> parameters = new LinkedHashMap<>();
        parameters.put("type", "object");
        parameters.put("properties", single("number", numberParam));
        parameters.put("required", Collections.singletonList("number"));

        Map<String, Object> function = new LinkedHashMap<>();
        function.put("name", "query_track");
        function.put("description", "根据物流单号查最新轨迹");
        function.put("parameters", parameters);

        Map<String, Object> tool = new LinkedHashMap<>();
        tool.put("type", "function");
        tool.put("function", function);

        // 组装第一轮请求体，带上 tools 定义。
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("model", model);
        body.put("messages", Arrays.asList(system, user));
        body.put("tools", Collections.singletonList(tool));

        // 调用 DeepSeek 并解析返回的 message 节点。
        JsonNode reply = post(body);
        if (reply != null) {
            // 模型决定调用工具时，tool_calls 里带有函数名和 arguments。
            JsonNode toolCalls = reply.path("tool_calls");
            if (toolCalls.isArray() && toolCalls.size() > 0) {
                // 取第一个工具调用的参数字符串，里面是 {"number":"..."}。
                String args = toolCalls.get(0).path("function").path("arguments").asText("");
                try {
                    // 解析 arguments 并取出 number 字段。
                    String number = objectMapper.readTree(args).path("number").asText("");
                    if (!number.isEmpty()) {
                        return number.trim();
                    }
                } catch (Exception e) {
                    // 参数不是合法 JSON 时忽略，继续走正则降级。
                    log.warn("解析 DeepSeek tool call 参数失败: {}", args, e);
                }
            }
        }

        // 降级：没配密钥、模型未发起工具调用或解析失败时，直接从原话里抓数字单号。
        Matcher matcher = NUMBER_PATTERN.matcher(message);
        return matcher.find() ? matcher.group() : null;
    }

    // 第二轮：把查到的轨迹事实喂回模型，让它用一句口语回复用户。
    public String polish(String message, String trackText) {
        // 明确要求只依据给定轨迹回答，查不到就如实说明。
        Map<String, Object> system = message("system", "你是物流客服，只依据提供的轨迹事实用一句简洁的中文口语回答用户，"
                + "不要编造不存在的路由或时间。");

        // 把用户原话和查库结果一起交给模型润色。
        Map<String, Object> user = message("user", "用户问：" + message + "\n查到的轨迹：" + trackText);

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("model", model);
        body.put("messages", Arrays.asList(system, user));

        // 调用 DeepSeek 并取出助手的 content 文本。
        JsonNode reply = post(body);
        if (reply != null) {
            String content = reply.path("content").asText("");
            if (!content.isEmpty()) {
                return content.trim();
            }
        }

        // 模型不可用时的兜底：直接把轨迹事实返回，保证演示闭环不断。
        return trackText;
    }

    // 向 DeepSeek 的 chat/completions 发一次 POST，返回 choices[0].message 节点。
    private JsonNode post(Map<String, Object> body) {
        // 密钥为空说明还没配置，直接跳过网络请求让上层走降级。
        if (apiKey == null || apiKey.isEmpty()) {
            log.warn("未配置 DEEPSEEK_API_KEY，本次走降级逻辑");
            return null;
        }
        try {
            // 设置 JSON 内容类型和 Bearer 鉴权头。
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(apiKey);
            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);

            // postForObject 返回原始 JSON 字符串，再解析出 choices[0].message。
            String response = restTemplate.postForObject(baseUrl + "/chat/completions", entity, String.class);
            return objectMapper.readTree(response).path("choices").path(0).path("message");
        } catch (Exception e) {
            // 网络或返回格式异常时只记日志，返回 null 由上层降级。
            log.warn("调用 DeepSeek 失败: {}", e.getMessage());
            return null;
        }
    }

    // 构造一条 role/content 消息，避免重复写 map 的键名。
    private Map<String, Object> message(String role, String content) {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("role", role);
        map.put("content", content);
        return map;
    }

    // 构造只有一个键的对象，用于拼 tools 的 properties。
    private Map<String, Object> single(String key, Object value) {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put(key, value);
        return map;
    }
}
