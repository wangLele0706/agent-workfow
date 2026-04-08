# AgentX 项目

AgentX 是一个功能强大的智能代理平台，提供了丰富的AI代理、RAG（检索增强生成）、工具集成等功能。

## 功能特性

- **智能代理管理**：创建、配置和管理AI代理
- **RAG系统**：文档处理、知识库构建和智能检索
- **工具集成**：支持多种工具的集成和调用
- **会话管理**：智能会话管理和上下文保持
- **用户管理**：用户认证、授权和配置管理
- **API密钥管理**：安全的API密钥生成和验证
- **计费系统**：使用量跟踪和计费
- **文件存储**：支持多种存储策略的文件管理
- **容器管理**：容器化部署和管理

## 技术栈

- Java 17+
- Spring Boot 3.2+
- MyBatis Plus
- PostgreSQL
- RabbitMQ
- AWS S3 (文件存储)
- LangChain4J
- Docker
- Maven

## 快速开始

### 环境要求

- JDK 17 或更高版本
- Maven 3.6 或更高版本
- PostgreSQL 12 或更高版本
- RabbitMQ 3.8 或更高版本
- Docker (可选，用于容器化部署)

### 配置

1. 复制 `.env.example` 文件为 `.env`
2. 根据你的环境修改 `.env` 文件中的配置

### 构建和运行

```bash
# 构建项目
mvn clean package

# 运行项目
java -jar target/agent-0.0.1-SNAPSHOT.jar
```

### Docker 运行

```bash
# 启动容器
docker-compose up -d

# 查看日志
docker-compose logs -f
```

## 项目结构

```
src/
├── main/
│   ├── java/com/wzj/
│   │   ├── application/      # 应用服务层
│   │   │   ├── account/      # 账户相关服务
│   │   │   ├── agent/        # 代理相关服务
│   │   │   ├── auth/         # 认证相关服务
│   │   │   ├── rag/          # RAG相关服务
│   │   │   ├── tool/         # 工具相关服务
│   │   │   └── user/         # 用户相关服务
│   │   ├── domain/           # 领域模型层
│   │   │   ├── agent/        # 代理领域
│   │   │   ├── auth/         # 认证领域
│   │   │   ├── conversation/ # 会话领域
│   │   │   └── container/    # 容器领域
│   │   └── AgentXApplication.java
│   └── resources/            # 资源文件
├── .env                      # 环境变量配置
├── .gitignore                # Git忽略文件
├── pom.xml                   # Maven依赖配置
└── README.md                 # 项目说明
```

## API文档

项目启动后，可以通过以下地址访问API文档：

```
http://localhost:8080/swagger-ui.html
```

## 核心模块

### 1. 智能代理模块
- 代理创建和配置
- 代理版本管理
- 代理工作区管理
- 代理执行跟踪

### 2. RAG系统模块
- 文档处理和解析
- 知识库构建和管理
- 智能检索和问答
- 版本控制

### 3. 工具集成模块
- 工具注册和管理
- 工具版本控制
- 工具执行和跟踪

### 4. 会话管理模块
- 会话创建和管理
- 消息处理和存储
- 上下文管理

### 5. 用户管理模块
- 用户注册和认证
- 用户设置和配置
- 权限管理

## 贡献指南

1. Fork 本仓库
2. 创建特性分支 (`git checkout -b feature/amazing-feature`)
3. 提交更改 (`git commit -m 'Add some amazing feature'`)
4. 推送到分支 (`git push origin feature/amazing-feature`)
5. 打开 Pull Request

## 许可证

本项目采用 MIT 许可证 - 详情请参阅 LICENSE 文件
