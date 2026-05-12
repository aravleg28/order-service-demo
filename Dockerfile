# Use a lightweight OpenJDK runtime as a parent image
FROM eclipse-temurin:17-jre-alpine

# Set the working directory inside the container
WORKDIR /app

# Copy the executable JAR from your local machine to the container
# Replace 'target/*.jar' with 'build/libs/*.jar' if using Gradle
COPY target/orderservice-0.0.1-SNAPSHOT.jar orderservice.jar

# Expose the port your Spring Boot app runs on (default is 8080)
EXPOSE 8080

# Run the JAR file
ENTRYPOINT ["java", "-jar", "/app/orderservice.jar"]