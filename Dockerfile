FROM adoptopenjdk:11-jre-hotspot
WORKDIR /
ENV TZ="Asia/Kolkata"
COPY target/*.jar ticket-mgmt-1.0.jar
ENV JAVA_OPTS="-Xms1024m -Xmx1024m"

ENTRYPOINT ["java","-jar","ticket-mgmt-1.0.jar"]