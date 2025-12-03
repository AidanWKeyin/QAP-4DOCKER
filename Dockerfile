# ===========================
# BUILD STAGE
# ===========================
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn -q -DskipTests package

# ===========================
# RUNTIME STAGE
# ===========================
# Use non-alpine to avoid platform issues on Apple Silicon
FROM eclipse-temurin:17-jdk

WORKDIR /app
COPY --from=build /app/target/docker-qap-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
