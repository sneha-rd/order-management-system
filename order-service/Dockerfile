FROM openjdk:17-jdk-slim
COPY target/*.jar order.jar
ENTRYPOINT ["java","-jar","order.jar"]