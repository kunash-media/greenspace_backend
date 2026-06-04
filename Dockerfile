# Step 1: Use Java 21 as base (like installing Java on a fresh computer)
FROM eclipse-temurin:21-jdk-alpine

# Step 2: Set a working directory inside the container
WORKDIR /app

# Step 3: Copy your JAR file into the container
COPY target/greenspace-0.0.1-SNAPSHOT.jar app.jar

# Step 4: Tell Docker which port your app uses
EXPOSE 8087

# Step 5: Command to run your app
ENTRYPOINT ["java", "-jar", "app.jar"]