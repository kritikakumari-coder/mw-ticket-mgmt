FROM adoptopenjdk:11-jre-hotspot
WORKDIR /
ENV TZ="Asia/Qatar"
COPY target/*.jar ticket-mgmt-1.0.jar
#ENV JAVA_OPTS="-Xms256m -Xmx1024m"
# Copy the Application Insights Java Agent JAR file to the container
#COPY applicationinsights-agent-3.2.9.jar /applicationinsights-agent-3.2.9.jar

#COPY applicationinsights.json /applicationinsights.json

# Set the Application Insights Instrumentation Key as an environment variable
#ENV APPLICATION_INSIGHTS_IKEY=5029d0f4-d00b-4404-8145-584398155d65

# Set the Java options to include the Application Insights agent
#ENV JAVA_TOOL_OPTIONS="-javaagent:/applicationinsights-agent-3.2.9.jar -DAPPLICATION_INSIGHTS_IKEY=5029d0f4-d00b-4404-8145-584398155d65"

ENTRYPOINT ["java","-jar","ticket-mgmt-1.0.jar"]