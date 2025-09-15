# Use OpenJDK 17
FROM openjdk:21

# Set working directory inside container
WORKDIR /app

# Copy built JAR into container
COPY target/demo.ai-powered-recruitment-portal-0.0.1-SNAPSHOT.jar app.jar

# Expose port
EXPOSE 8081

# Run the JAR
ENTRYPOINT ["java", "-jar", "app.jar"]
