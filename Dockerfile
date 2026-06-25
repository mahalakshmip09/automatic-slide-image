# ===========================================
# Stage 1: Build the application with Maven
# ===========================================
FROM maven:3.9.6-eclipse-temurin-17 AS build

WORKDIR /app

# Copy pom.xml first so Maven can cache dependencies separately from source code
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Now copy the actual source code and build the jar
COPY src ./src
RUN mvn clean package -DskipTests

# ===========================================
# Stage 2: Run the application (lightweight image)
# ===========================================
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Copy only the built jar from the previous stage
COPY --from=build /app/target/*.jar app.jar

# Render injects $PORT at runtime — Spring Boot must listen on it
EXPOSE 8080

ENTRYPOINT ["sh", "-c", "java -jar app.jar --server.port=${PORT:-8080}"]
