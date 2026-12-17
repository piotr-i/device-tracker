FROM eclipse-temurin:25-jdk AS builder
WORKDIR /workspace

COPY gradlew .
COPY gradle gradle
COPY build.gradle settings.gradle ./
RUN chmod +x gradlew && ./gradlew dependencies

COPY src src
RUN ./gradlew bootJar

FROM eclipse-temurin:25-jre
WORKDIR /app

COPY --from=builder /workspace/build/libs/DeviceTracker-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]