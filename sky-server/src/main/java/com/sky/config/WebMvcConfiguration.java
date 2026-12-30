// MVC 配置放在 config 包。
package com.sky.config;

// 复用已经交给 Spring 管理的管理端拦截器。
import com.sky.interceptor.AdminSessionInterceptor;
// 让 Spring 注入拦截器。
import org.springframework.beans.factory.annotation.Autowired;
// 启动时加载此配置。
import org.springframework.context.annotation.Configuration;
// 用注册表指定拦截范围。
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
// 保留 Spring Boot 默认的静态页面映射。
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// 为管理接口添加身份判断，登录页和用户端接口仍按上一课运行。
@Configuration
public class WebMvcConfiguration implements WebMvcConfigurer {

    // Spring 提供已读入管理员编号的实例。
    @Autowired
    private AdminSessionInterceptor adminSessionInterceptor;

    // MVC 启动时注册一次，请求到达 /admin/ 下的接口时执行。
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(adminSessionInterceptor).addPathPatterns("/admin/**");
    }
}
