FROM adoptopenjdk/openjdk8
WORKDIR /
ENV TZ="Asia/Kolkata"
COPY target/*.jar ticket-mgt-0.0.1-SNAPSHOT.jar

ENTRYPOINT ["java","-jar","ticket-mgt-0.0.1-SNAPSHOT.jar"]