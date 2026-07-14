FROM eclipse-temurin:21-jdk-alpine

WORKDIR /app

COPY ./target/msvc-ususarios-0.0.1-SNAPSHOT.jar .

EXPOSE 8001

ENTRYPOINT ["java", "-jar", "msvc-ususarios-0.0.1-SNAPSHOT.jar"]