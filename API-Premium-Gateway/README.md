# API Premium Gateway

API Premium Gateway 是一个高级API网关系统，提供API实例管理、负载均衡、监控和认证等功能。

## 功能特性

- API实例管理：创建、编辑、删除API实例
- 负载均衡：支持多种负载均衡策略（轮询、延迟优先、成功率优先、智能策略）
- 监控系统：实时监控API实例的性能和健康状态
- 认证系统：基于API Key的认证机制
- 项目管理：组织和管理API实例
- 亲和性绑定：基于请求参数的实例亲和性

## 技术栈

- Java 11+
- Spring Boot 2.7+
- MyBatis Plus
- PostgreSQL
- Maven

## 快速开始

### 环境要求

- JDK 11 或更高版本
- Maven 3.6 或更高版本
- PostgreSQL 12 或更高版本

### 配置

1. 复制 `.env.example` 文件为 `.env`
2. 根据你的环境修改 `.env` 文件中的配置

### 构建和运行

```bash
# 构建项目
mvn clean package

# 运行项目
java -jar target/api-premium-gateway.jar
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
│   ├── java/com/wzj/gateway/
│   │   ├── application/      # 应用服务层
│   │   ├── domain/           # 领域模型层
│   │   ├── infrastructure/   # 基础设施层
│   │   ├── interfaces/       # 接口层
│   │   └── ApiPremiumGatewayApplication.java
│   └── resources/
│       ├── docs/             # 文档和SQL脚本
│       ├── static/           # 静态资源
│       └── application.yml   # 应用配置
├── .env                      # 环境变量配置
├── .gitignore                # Git忽略文件
├── pom.xml                   # Maven依赖配置
└── README.md                 # 项目说明
```

## API文档

项目启动后，可以通过以下地址访问API文档：

```
http://localhost:8081/swagger-ui.html
```

## 贡献指南

1. Fork 本仓库
2. 创建特性分支 (`git checkout -b feature/amazing-feature`)
3. 提交更改 (`git commit -m 'Add some amazing feature'`)
4. 推送到分支 (`git push origin feature/amazing-feature`)
5. 打开 Pull Request

## 许可证

本项目采用 MIT 许可证 - 详情请参阅 LICENSE 文件
