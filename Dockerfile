# syntax=docker/dockerfile:1

FROM eclipse-temurin:17-jdk AS build
WORKDIR /workspace
COPY mvnw pom.xml ./
COPY .mvn .mvn
RUN ./mvnw dependency:go-offline -B
COPY src src
RUN ./mvnw clean package -DskipTests

FROM eclipse-temurin:17-jre
WORKDIR /app
RUN useradd --create-home --uid 10001 employee-api
COPY --from=build /workspace/target/*.jar app.jar
USER employee-api
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
