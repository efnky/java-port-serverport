FROM maven:3.9-eclipse-temurin-21 AS builder
WORKDIR /build
COPY pom.xml ./
RUN mvn dependency:go-offline -B
COPY src ./src
RUN mvn package -DskipTests -B

FROM eclipse-temurin:21-jre-jammy
WORKDIR /app
RUN groupadd -r appuser && useradd -r -g appuser -u 1001 appuser
COPY --from=builder /build/target/*.jar app.jar
EXPOSE 8080
USER 1001
ENV SERVER_PORT=8080
ENTRYPOINT ["java", "-jar", "app.jar"]