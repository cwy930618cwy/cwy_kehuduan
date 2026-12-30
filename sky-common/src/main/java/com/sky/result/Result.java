// result 包放各接口共用的返回格式。
package com.sky.result;

// 沿用 CQWM 的结果类定义，支持 Java 对象序列化。
import java.io.Serializable;
// 生成字段的读写方法等，方便 Spring MVC 读取并返回 JSON。
import lombok.Data;

// T 表示这次接口要返回的具体数据类型，由调用方决定。
@Data
public class Result<T> implements Serializable {

    // 业务结果由下面的静态方法设置，1 表示成功，0 表示失败。
    private Integer code;

    // 失败时由控制器传入的提示，成功时默认为 null。
    private String msg;

    // 成功时携带的业务数据，没有数据时默认为 null。
    private T data;

    // 注册成功时控制器无参调用，返回不带数据的成功结果。
    public static <T> Result<T> success() {
        // 每次调用都创建新的结果，避免不同请求共用一个对象。
        Result<T> result = new Result<>();
        result.code = 1;
        return result;
    }

    // 登录成功时控制器传入要展示的对象，返回带有该对象的成功结果。
    public static <T> Result<T> success(T object) {
        // 复用上面的无参方法设置成功标记。
        Result<T> result = success();
        result.data = object;
        return result;
    }

    // 控制器传入失败原因，返回带提示且不携带业务数据的结果。
    public static <T> Result<T> error(String msg) {
        // 只填失败标记与提示，保留 data 的默认值。
        Result<T> result = new Result<>();
        result.code = 0;
        result.msg = msg;
        return result;
    }
}
