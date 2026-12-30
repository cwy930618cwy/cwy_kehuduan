// 保持 CQWM 的包名，后面的控制器和服务也放在这个包的下级包中。
package com.sky;

// 由 Lombok 在编译时生成日志字段 log。
import lombok.extern.slf4j.Slf4j;
// 提供启动 Spring Boot 应用的 run 方法。
import org.springframework.boot.SpringApplication;
// 声明启动配置，并从启动类所在包开始扫描组件。
import org.springframework.boot.autoconfigure.SpringBootApplication;
// 提供开启缓存注解支持的开关。
import org.springframework.cache.annotation.EnableCaching;
// 提供开启定时任务的开关。
import org.springframework.scheduling.annotation.EnableScheduling;
// 提供开启注解方式的事务管理的开关。
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * sky-server 的启动类。Java 启动器调用下面的 main 方法。
 */
// 启用自动配置和组件扫描。
@SpringBootApplication
// 开启注解方式的事务管理。
@EnableTransactionManagement
// 让 Lombok 为当前类生成 log 字段。
@Slf4j
// 让 Spring 识别缓存注解。
@EnableCaching
// 让 Spring 识别定时任务注解。
@EnableScheduling
public class SkyApplication {

    /**
     * Java 启动器调用此入口，启动应用并在启动成功后记录日志。
     *
     * @param args 由启动器传入的命令行参数，没有额外参数时是空数组。
     * 无输出参数，返回类型为 void。启动失败时异常向外传播。
     */
    public static void main(String[] args) {
        // 传入启动类和命令行参数。方法返回应用上下文，这里无需保存。
        SpringApplication.run(SkyApplication.class, args);
        // run 成功返回后，用生成的 log 输出原工程的启动提示。
        log.info("server started1");
    }
}
