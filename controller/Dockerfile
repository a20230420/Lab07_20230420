FROM maven:3.9-eclipse-temurin-21 AS builder
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline -q
COPY src ./src
RUN mvn package -DskipTests -q

FROM eclipse-temurin:21-jre-jammy
WORKDIR /app
COPY --from=builder /app/target/sdn-controller-1.0.0.jar app.jar

EXPOSE 2551

ENTRYPOINT ["java", "-jar", "app.jar"]
