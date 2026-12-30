# S03 · pom.xml 怎样参与用户管理？

[完成版入口](../00_用户管理.md) · [打开项目源码](../../../../../sky-server/pom.xml) · [手写目录](../从零开始/00_手写练习目录.md)

`sky-server/pom.xml`

让运行网站的模块拿到分页插件。Maven 编译后端时解析这条依赖。

## 对照 CQWM

[pom.xml](../../../../../../cwy_java_cqwm/sky-server/pom.xml)

参考工程 sky-server 也在 dependencies 里直接引入这个 starter，版本交由父工程。

## 从哪里进入

在 IDEA 中使用「导航 → 文件」，按上面的模块路径打开 `pom.xml`。从 mybatis-spring-boot-starter 往下看。两个组件配合，让分页插件拦截 Mapper 触发的查询。

**关联文件**　[pom.xml](../pom.xml.md) → [UserServiceImpl.java](src/main/java/com/sky/service/impl/UserServiceImpl.java.md) → [application.yml](src/main/resources/application.yml.md)

## 按代码顺序读

### [03　让运行后端的模块用上分页](../从零开始/03_手写练习逐行精讲_sky-server.pom.xml_让运行后端的模块用上分页.md)

真正调用 PageHelper.startPage 的代码放在 sky-server。这个模块必须自己声明使用分页启动器。

- 第 47～48 行　直接放进 dependencies，和 MyBatis 那组相邻。
- 第 49～50 行　两个名字与父工程完全一致。
- 第 51 行　版本已从父工程取得，这里直接结束。

根 POM 管版本，sky-server 引用。原来的 MyBatis、MySQL 驱动和密码编码器都保留。
