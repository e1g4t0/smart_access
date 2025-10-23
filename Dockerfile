FROM openjdk:17-jdk-slim
WORKDIR /app
ADD ./target/smart_access-0.0.1-SNAPSHOT.jar /app
EXPOSE 8888
ENTRYPOINT ["java", "-jar", "smart_access-0.0.1-SNAPSHOT.jar"]