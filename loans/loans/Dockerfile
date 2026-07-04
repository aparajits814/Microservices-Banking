FROM openjdk:26-ea-17-jdk-slim

RUN apt-get update && \
    apt-get install -y curl && \
    rm -rf /var/lib/apt/lists/*

COPY build/libs/loans-0.0.4.jar loans-0.0.4.jar

ENTRYPOINT ["java","-jar","loans-0.0.4.jar"]