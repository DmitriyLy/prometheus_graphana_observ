#FROM maven:3.9.11-eclipse-temurin-24 AS builder
#WORKDIR /app
#COPY . .
# Build the application using Maven
#RUN mvn clean package -DskipTests

FROM eclipse-temurin:24-jdk-alpine
WORKDIR /app
#COPY --from=builder /app/target/*.jar app.jar
COPY ./target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
