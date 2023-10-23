FROM adoptopenjdk/openjdk8:alpine-slim
WORKDIR /
ENV TZ="Asia/Kolkata"
COPY target/*.jar ticket-mgmt-1.0.jar

ENTRYPOINT ["java","-jar","ticket-mgmt-1.0.jar"]