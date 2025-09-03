FROM eclipse-temurin:17-jdk AS builder

WORKDIR /workspace

# Copy only what is needed for dependency resolution first to leverage Docker layer cache
COPY gradlew gradlew

COPY gradle gradle

COPY build.gradle settings.gradle ./

COPY src src

RUN chmod +x gradlew \
    && ./gradlew clean bootJar --no-daemon

FROM eclipse-temurin:17-jre

WORKDIR /app

COPY --from=builder /workspace/build/libs/*.jar app.jar

EXPOSE 8000

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
