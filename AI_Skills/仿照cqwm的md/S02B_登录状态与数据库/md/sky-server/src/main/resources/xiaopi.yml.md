# xiaopi.yml 什么时候会用到？

[打开完成版 xiaopi.yml](../../../../../../../../sky-server/src/main/resources/xiaopi.yml) · [看连接配置](application.yml.md)

如果你沿用了第 09 课的旧运行配置，IDEA 会把 `SPRING_CONFIG_NAME=xiaopi` 传给 Spring Boot。它会先读这个文件。

```yaml
spring:
  config:
    import: "classpath:application.yml"
```

`import` 让 Spring Boot 继续读取同一个资源目录下的 `application.yml`。两个入口共用一份库名、用户名、网页端口和密码来源，以后只要在一个地方调整。

直接启动 `SkyApplication` 时，Spring Boot 默认读取 `application.yml`。这台电脑可以直接使用默认入口。
