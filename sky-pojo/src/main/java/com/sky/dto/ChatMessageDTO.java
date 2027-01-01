// dto 包放接收请求参数的类。
package com.sky.dto;

// 生成读取字段的方法，供控制器和业务层取值。
import lombok.Getter;
// 生成写入字段的方法，供 Spring MVC 把 JSON 内容填进来。
import lombok.Setter;

// 客户端一句话查货时提交的请求体，对应 JSON 中的 message。
@Getter
@Setter
public class ChatMessageDTO {

    // 用户输入的自然语言，例如"帮我查下 1234567890 到哪了"。
    private String message;
}
