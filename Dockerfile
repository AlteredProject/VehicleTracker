# Start with Eclipse Temurin 25 JDK Alpine base image
FROM eclipse-temurin:25-jdk-alpine

# Install curl on Alpine
RUN apk update && apk add --no-cache curl

# Copy the JAR file into the image
COPY target/vehicleTracker.jar /app.jar

# Expose the port your app runs on
EXPOSE 7070

# Command to run your app
CMD ["java", "-jar", "/app.jar"]
