FROM openjdk:17-jdk-slim
COPY target/*.jar inventory.jar
ENTRYPOINT ["java","-jar","inventory.jar"]