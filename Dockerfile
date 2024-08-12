FROM adoptopenjdk/openjdk11
WORKDIR /
ENV TZ="Asia/Qatar"
COPY target/*.jar ticket-mgmt-1.0.jar
COPY applicationinsights-agent-3.5.4.jar /applicationinsights-agent-3.5.4.jar

COPY applicationinsights.json /applicationinsights.json

# Set the Application Insights Instrumentation Key as an environment variable
ENV APPLICATION_INSIGHTS_IKEY=5029d0f4-d00b-4404-8145-584398155d65

# Set the Java options to include the Application Insights agent
ENV JAVA_TOOL_OPTIONS="-javaagent:/applicationinsights-agent-3.5.4.jar -DAPPLICATION_INSIGHTS_IKEY=5029d0f4-d00b-4404-8145-584398155d65 -Dapplicationinsights.role.name=ticket-mgmt -Dapplicationinsights.internal.max.concurrent.exports=5"

ENTRYPOINT ["java","-jar","ticket-mgmt-1.0.jar"]