FROM acripaydev.azurecr.io/adoptopenjdk:11-jre-hotspot
WORKDIR /
ENV TZ="Asia/Qatar"
COPY target/*.jar ticket-mgmt-1.0.jar
#ENV JAVA_OPTS="-Xms256m -Xmx1024m"

ENTRYPOINT ["java","-jar","ticket-mgmt-1.0.jar"]