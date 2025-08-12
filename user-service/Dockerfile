FROM openjdk:17-jdk-slim
COPY target/*.jar user.jar
ENTRYPOINT ["java","-jar","user.jar"]