# My-Paicoding: Java Spring Boot 技术论坛

**My-Paicoding** 是一个基于 **Java 17** 和 **Spring Boot 3** 构建的轻量级技术论坛社区项目。它采用了经典的前后端分离（API 层面）与服务端渲染（Thymeleaf）相结合的架构，集成了 MySQL、Redis、Elasticsearch、RabbitMQ 等主流中间件，旨在提供一个高性能、可扩展的交流平台。

## ✨ 核心特性

* **用户系统**: 支持用户注册、登录（JWT + 盐值加密）、个人中心、阅读历史等功能。
* **内容管理**:
    * 文章发布、编辑、阅读、点赞、评论。
    * 文章标签与分类管理。
    * **敏感词过滤**: 内置敏感词校验机制，支持自定义黑白名单。
* **全文搜索**: 集成 **Elasticsearch 8.x**，提供高效的文章搜索能力。
* **排行榜**: 基于 Redis 实现活跃度排行、文章热度排行等。
* **文件存储**: 支持 **阿里云 OSS** 和本地文件存储多种策略。
* **API 文档**: 集成 **Knife4j (Swagger 3)**，自动生成美观的接口文档，分为 `front` (前台) 和 `admin` (后台) 两个分组。
* **性能优化**:
    * **多级缓存**: 使用 Caffeine (本地) + Redis (分布式) 缓存策略。
    * **异步处理**: 使用 `@EnableAsync` 处理非核心业务逻辑。
    * **响应压缩**: 开启 HTTP 响应压缩，减少传输耗时。

## 🛠️ 技术栈

| 技术 | 说明 | 版本 |
| :--- | :--- | :--- |
| **Java** | 开发语言 | 17+ |
| **Spring Boot** | 核心框架 | 3.5.3 |
| **MyBatis Plus** | ORM 框架 | 3.5.5 |
| **MySQL** | 关系型数据库 | 8.0.29 |
| **Redis** | 缓存与排行榜 | - |
| **Elasticsearch** | 全文检索引擎 | 8.17.4 |
| **RabbitMQ** | 消息队列 | - |
| **Thymeleaf** | 模板引擎 | - |
| **Knife4j** | API 文档 | 4.5.0 |
| **Hutool** | 工具库 | 5.8.15 |
| **Guava** | 工具库 | 31.1-jre |

## 📂 模块结构

项目采用 Maven 多模块架构：

* `paicoding-api`: 定义通用的 POJO、DTO、VO、Enums 以及接口契约。
* `paicoding-core`: 核心工具类、通用配置、全局异常处理、第三方 SDK 封装（如 OSS、Email）。
* `paicoding-service`: 业务逻辑层，包含 Service 实现和 DAO 层（Mapper）。
* `paicoding-ui`: 前端静态资源（HTML/CSS/JS）。
* `paicoding-web`: Web 入口，包含 Controller、启动类、拦截器配置。

## 🚀 快速开始

### 1. 环境准备
确保您的开发环境已安装：
* JDK 17+
* Maven 3.x
* MySQL 8.x
* Redis
* Elasticsearch 8.x (可选，不启动搜索功能可忽略)
* RabbitMQ (可选)

### 2. 数据库配置
在 MySQL 中创建数据库 `pai_coding`，并导入项目提供的 SQL 脚本（如果有）。

### 3. 修改配置文件
修改 `paicoding-web/src/main/resources/application.yml` 中的配置项：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/pai_coding?...
    username: your_username  # 修改为你的数据库账号
    password: your_password  # 修改为你的数据库密码
  data:
    redis:
      host: 127.0.0.1        # 修改为你的 Redis 地址
      port: 6379
  elasticsearch:
    uris: [http://127.0.0.1:9200](http://127.0.0.1:9200) # 修改为你的 ES 地址
