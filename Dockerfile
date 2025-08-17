# Use OpenJDK 17 as base image
FROM openjdk:17-jdk-alpine

# Set working directory
WORKDIR /app

# Copy the jar file (update the name if needed)
COPY target/schoolmanagement-0.0.1-SNAPSHOT.jar app.jar

# Expose port (update if your app uses a different port)
EXPOSE 8080

# Run the jar file
ENTRYPOINT ["java", "-jar", "app.jar"]