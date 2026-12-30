// 声明启动类所在的包，目录对应 java/com/sky。
package com.sky;

// 引入 Lombok 的日志注解。
import lombok.extern.slf4j.Slf4j;
// 引入提供 run 方法的 Spring Boot 启动类。
import org.springframework.boot.SpringApplication;
// 引入标记主配置类的注解。
import org.springframework.boot.autoconfigure.SpringBootApplication;
// 引入缓存支持注解。
import org.springframework.cache.annotation.EnableCaching;
// 引入定时任务支持注解。
import org.springframework.scheduling.annotation.EnableScheduling;
// 引入事务管理支持注解。
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * sky-server 的启动入口，Java 启动器调用这个类的 main 方法。
 */
// 让 Spring Boot 读取配置、启用自动配置并扫描组件。
@SpringBootApplication
// 让 Spring 支持用注解管理事务。
@EnableTransactionManagement
// 编译时让 Lombok 为当前类生成日志字段 log。
@Slf4j
// 让 Spring 支持缓存注解。
@EnableCaching
// 让 Spring 支持定时任务注解。
@EnableScheduling
public class SkyApplication {

    /**
     * Java 启动器调用此方法，启动后端并在启动成功后记录日志。
     *
     * @param args 启动器传入的命令行参数，未提供额外参数时是空数组。
     * 方法无返回值。启动过程中未处理的异常会向调用方传播。
     */
    public static void main(String[] args) {
        // 以当前类作为主要配置来源，把启动参数交给 Spring Boot。
        SpringApplication.run(SkyApplication.class, args);
        // 上一行正常返回后，输出启动提示。
        log.info("server started");
    }
}