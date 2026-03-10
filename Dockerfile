# Use a lightweight OpenJDK base image
FROM amazoncorretto:21-alpine

# Set the working directory inside the container
WORKDIR /app

# Copy the application's JAR file into the container
COPY . .
# The 'target/*.jar' assumes a Maven build; for Gradle it would be 'build/libs/*.jar'
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar

# Expose the port Spring Boot runs on by default
EXPOSE 8080

# Define the command to run the application when the container starts
ENTRYPOINT ["java", "-jar", "app.jar"]