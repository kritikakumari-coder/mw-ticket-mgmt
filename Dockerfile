FROM eclipse-temurin:11-jdk
WORKDIR /
ENV TZ="Asia/Qatar"
COPY target/*.jar ticket-mgmt-1.0.jar

# JVM tuning using container-aware memory percentages
ENV JAVA_OPTS="\
-XX:+UseContainerSupport \
-XX:InitialRAMPercentage=30 \
-XX:MaxRAMPercentage=70 \
-XX:+UseG1GC \
-XX:MaxGCPauseMillis=200 \
-XX:+UseStringDeduplication \
-XX:+ParallelRefProcEnabled \
-XX:+ExitOnOutOfMemoryError \
"

# Start application with JAVA_OPTS
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar ticket-mgmt-1.0.jar"]