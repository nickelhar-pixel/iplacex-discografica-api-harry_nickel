# Stage 1: Construcción de la aplicación con Gradle y Java 17
FROM gradle:8.10.2-jdk17 AS build

WORKDIR /app

COPY . .

RUN chmod +x gradlew && ./gradlew clean bootJar --no-daemon

# Stage 2: Ejecución con OpenJDK 17
FROM eclipse-temurin:17-jre-jammy

WORKDIR /app

COPY --from=build /app/build/libs/discografia-1.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]