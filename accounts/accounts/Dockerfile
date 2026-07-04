FROM openjdk:26-ea-17-jdk-slim

RUN apt-get update && \
    apt-get install -y curl && \
    rm -rf /var/lib/apt/lists/*

COPY build/libs/accounts-0.0.4.jar accounts-0.0.4.jar

ENTRYPOINT ["java","-jar","accounts-0.0.4.jar"]