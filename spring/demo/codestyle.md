# 后端代码规范

本项目后端代码遵循主流的 Java 和 Spring Boot 开发规范，主要参考：

1.  **[Google Java Style Guide](https://google.github.io/styleguide/javaguide.html)**: 作为基础的 Java 代码格式化和命名约定。
2.  **Spring Boot 官方推荐实践**:
    - **分层结构**: 代码遵循 `Controller` -> `Service` (本项目简化，逻辑直接在 Controller) -> `Repository` -> `Model` 的经典分层结构。
    - **RESTful API 设计**: API 接口遵循 RESTful 风格，使用名词复数作为资源路径 (`/api/contacts`)，并利用 HTTP 方法 (GET, POST, PUT, DELETE) 表达操作意图。
    - **依赖注入**: 使用 `@Autowired` 进行依赖注入，实现组件间的解耦。
