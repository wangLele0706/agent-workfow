# 使用官方的OpenJDK 11作为基础镜像
FROM openjdk:11-jre-slim

# 设置工作目录
WORKDIR /app

# 复制Maven构建的jar文件到容器中
COPY target/api-premium-gateway.jar /app/api-premium-gateway.jar

# 暴露应用端口
EXPOSE 8080

# 设置环境变量
ENV JAVA_OPTS="-Xms512m -Xmx1024m -Djava.security.egd=file:/dev/./urandom"

# 运行应用
CMD ["sh", "-c", "java $JAVA_OPTS -jar api-premium-gateway.jar"]
