FROM eclipse-temurin:21 as base

WORKDIR /application
LABEL authors="globalNail"

FROM gradle:8.9-jdk21 AS builder

WORKDIR /application-builder
COPY . .
RUN gradle clean bootJar --no-daemon


FROM base as deploy

WORKDIR /application

COPY --from=builder /application-builder/build/libs/*.jar /app/app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]