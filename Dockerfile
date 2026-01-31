FROM amd64/openjdk:21-jdk-slim

WORKDIR /app

# Copy the Spring Boot jar
COPY target/chat-app-backend-0.0.1-SNAPSHOT.jar app.jar

# Expose the port
EXPOSE 8080

# Run the app
ENTRYPOINT ["java", "-jar", "app.jar"]
