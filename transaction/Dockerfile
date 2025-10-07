
FROM openjdk:17-jdk-slim

WORKDIR /app

COPY build/libs/transaction-0.0.1-SNAPSHOT.jar /app/transaction.jar

EXPOSE 8086

ENTRYPOINT ["java", "-jar", "/app/transaction.jar"]
