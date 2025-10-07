FROM openjdk:18-jdk-slim

WORKDIR /app

COPY target/twofa-1.0.jar /app/twofa.jar

EXPOSE 8081

ENTRYPOINT ["java", "-jar", "/app/twofa.jar"]