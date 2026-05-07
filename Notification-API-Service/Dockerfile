# Step 1: Use lightweight Java image
FROM eclipse-temurin:21-jdk-alpine

# Step 2: Set working directory
WORKDIR /app

# Step 3: Copy jar file
COPY target/*.jar app.jar

# Step 4: Expose port
EXPOSE 8080

# Step 5: Run application
ENTRYPOINT ["java","-jar","app.jar"]