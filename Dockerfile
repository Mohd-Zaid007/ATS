# 1. We start with a lightweight Linux server that already has Java 17 installed
FROM eclipse-temurin:17-jdk-jammy

# 2. We copy the compiled JAR file from your target folder into the container
COPY target/*.jar app.jar

# 3. We tell the container to expose port 8080 to the outside world
EXPOSE 8080

# 4. The exact command to start the application when the container boots
ENTRYPOINT ["java", "-jar", "/app.jar"]