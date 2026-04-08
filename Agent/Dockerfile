# 使用官方的OpenJDK 17作为基础镜像
FROM openjdk:17-jre-slim

# 设置工作目录
WORKDIR /app

# 复制Maven构建的jar文件到容器中
COPY target/agent-0.0.1-SNAPSHOT.jar /app/agent.jar

# 暴露应用端口
EXPOSE 8080

# 设置环境变量
ENV JAVA_OPTS="-Xms1g -Xmx2g -Djava.security.egd=file:/dev/./urandom"

# 运行应用
CMD ["sh", "-c", "java $JAVA_OPTS -jar agent.jar"]
