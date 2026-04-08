# Agent Workflow

## 🚀 项目概述

**Agent Workflow** 是一个集成了智能代理（Agent）和 API 高可用网关（API-Premium-Gateway）的完整工作流系统。该系统旨在提供智能对话能力和稳定可靠的 API 调用管理，为企业级应用提供一站式解决方案。

### 核心价值

- **智能对话能力**：通过 Agent 模块提供基于容器隔离的智能对话服务
- **API 高可用保障**：通过 API-Premium-Gateway 确保后端 API 的稳定调用
- **模块化设计**：清晰的模块划分，便于维护和扩展
- **企业级架构**：采用 DDD 领域驱动设计，确保系统的可扩展性和可维护性

## 📁 项目结构

```
agent-workflow/
├── Agent/              # 智能代理模块
│   ├── docs/           # Agent 模块文档
│   ├── src/            # Agent 模块源码
│   └── target/         # 构建输出
├── API-Premium-Gateway/ # API 高可用网关模块
│   ├── docs/           # 网关模块文档
│   ├── src/            # 网关模块源码
│   └── target/         # 构建输出
├── logs/               # 系统日志
└── pom.xml             # 总项目配置
```

## ✨ 核心功能

### Agent 模块

**Docker 容器管理系统**
- **容器生命周期管理**：创建、启动、停止、删除用户隔离的 MCP 网关容器
- **MCP 网关集成**：支持动态工具部署和管理
- **容器监控**：实时监控容器状态和资源使用情况
- **端口管理**：自动分配和管理网络端口
- **对话流程集成**：与智能对话系统无缝集成

**技术特性**：
- 基于 Docker 容器的隔离环境
- 支持用户级别的资源隔离
- 实时容器状态监控
- 自动健康检查和故障恢复

### API-Premium-Gateway 模块

**API 高可用与智能调度**
- **API 高可用**：支持平替（Fallback）、降级（Degradation）、熔断（Circuit Breaker）和限流（Rate Limiting）
- **智能调度与负载均衡**：基于实时性能指标、成本和优先级动态选择最佳 API 调用路径
- **安全与隔离**：支持多项目、多用户的 API 资源隔离管理
- **调用可观测性**：实时收集和分析 API 调用结果
- **简洁高效**：基于 Spring Boot 自研，轻量级高性能

**技术特性**：
- 基于 Spring Boot 3.2.0 构建
- 支持 PostgreSQL 数据存储
- 提供完整的 Docker 部署方案
- 易于集成的 SDK 接口

## 🛠️ 技术栈

| 技术类别 | Agent 模块 | API-Premium-Gateway 模块 |
|---------|-----------|------------------------|
| 后端框架 | Spring Boot | Spring Boot 3.2.0 |
| Java 版本 | Java 17+ | Java 17 |
| 数据存储 | PostgreSQL 12+ | PostgreSQL 15 |
| ORM 框架 | - | MyBatis Plus |
| 容器化 | Docker Engine | Docker + Docker Compose |
| 架构模式 | DDD (领域驱动设计) | DDD (领域驱动设计) |
| 特殊依赖 | docker-java 3.3.4 | - |

## 📦 部署方式

### 1. 整体部署

**使用 Docker Compose 部署完整系统**

```bash
# 克隆项目
git clone <repository-url>
cd agent-workflow

# 启动完整系统
docker compose up -d --build
```

### 2. 单独部署

**Agent 模块**

```bash
# 进入 Agent 目录
cd Agent

# 构建项目
mvn clean package -DskipTests

# 运行应用
java -jar target/agent-*.jar
```

**API-Premium-Gateway 模块**

```bash
# 进入网关目录
cd API-Premium-Gateway

# 构建项目
mvn clean package -DskipTests

# 运行应用
java -jar target/api-premium-gateway-*.jar
```

### 3. Docker 镜像部署

**API-Premium-Gateway 镜像**

```bash
docker run -d \
  --name api-premium-gateway \
  -p 8081:8081 \
  -v gateway_data:/var/lib/postgresql/data \
  -v gateway_logs:/app/logs \
  ghcr.io/lucky-aeon/api-premium-gateway:latest
```

## 🌐 服务访问

| 服务 | 地址 | 描述 |
|------|------|------|
| Agent 服务 | http://localhost:8080 | 智能代理服务 |
| API 网关 | http://localhost:8081 | API 高可用网关 |
| Agent 健康检查 | http://localhost:8080/api/health | Agent 服务健康状态 |
| 网关健康检查 | http://localhost:8081/api/health | 网关服务健康状态 |

## 🎯 集成指南

### 上游服务集成

**Agent 模块集成**
- 通过 REST API 与 Agent 服务交互
- 支持容器管理和工具部署操作

**API-Premium-Gateway 集成**

1. **添加 SDK 依赖**：
   ```xml
   <dependency>
       <groupId>com.wzj</groupId>
       <artifactId>api-premium-gateway-sdk</artifactId>
       <version>1.0.0-SNAPSHOT</version>
   </dependency>
   ```

2. **配置 SDK**：在 Spring Boot 应用中配置 Gateway 的基础 URL 和 API Key

3. **注册 API 实例**：
   ```java
   gatewaySdkClient.registerApi(
       "my-project-id",
       "user-id-optional",
       "gpt4o-model",
       "model",
       "my-gpt4o-business-id-001",
       "https://api.openai.com/v1/chat/completions",
       Map.of("provider", "OpenAI", "version", "gpt-4o"),
       Map.of("priority", 100, "costPerToken", 0.000015)
   );
   ```

4. **选择并调用 API**：
   ```java
   // 1. 请求 Gateway 选择最佳 API
   SelectedApiInstance selectedApi = gatewaySdkClient.selectApi(
       "my-project-id",
       "user-id-optional",
       "gpt4o-model",
       "model"
   );

   // 2. 根据 Gateway 返回信息，执行实际调用
   // ... 使用 selectedApi.getActualEndpoint() 和 selectedApi.getProviderInfo()

   // 3. 上报调用结果
   gatewaySdkClient.reportApiResult(
       "my-project-id",
       "user-id-optional",
       "gpt4o-model",
       selectedApi.getBusinessId(),
       true, // success
       150L, // latencyMs
       null, // errorMessage
       null, // errorType
       Map.of("promptTokens", 100, "completionTokens", 200)
   );
   ```

## 🔧 管理命令

### Docker 管理

```bash
# 查看所有容器
docker ps -a

# 查看容器日志
docker logs <container-id>

# 停止容器
docker stop <container-id>

# 重启容器
docker restart <container-id>
```

### 服务管理

```bash
# 查看服务状态
docker compose ps

# 查看服务日志
docker compose logs -f

# 停止所有服务
docker compose down

# 重启所有服务
docker compose restart
```

## 📊 监控和维护

### 监控指标

- **Agent 模块**：容器总数、运行中容器数、CPU/内存使用率、端口分配情况
- **API 网关**：API 调用成功率、延迟、错误率、Token 使用情况

### 日志管理

- **Agent 日志**：`logs/agent-x.log`
- **网关日志**：`logs/api-premium-gateway.log`

### 故障排除

**常见问题**

1. **Docker 连接失败**
   - 检查 Docker Engine 是否运行
   - 验证 socket 权限: `/var/run/docker.sock`

2. **端口分配失败**
   - 检查端口范围是否被占用
   - 调整端口分配范围配置

3. **API 调用失败**
   - 检查网关健康状态
   - 查看 API 实例配置

4. **容器创建失败**
   - 检查镜像是否存在
   - 验证网络配置
   - 查看 Docker 日志

## 🤝 贡献

我们欢迎所有形式的贡献！如果您有任何问题、建议或发现了 Bug，请随时提交 Issue 或 Pull Request。

## 📄 许可证

本项目采用 [MIT 许可证](LICENSE) 发布。
