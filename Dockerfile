
# Java 17 Runtime
FROM eclipse-temurin:17-jre

WORKDIR /app

# Create non-root application user
RUN groupadd -g 10001 appgroup && \
    useradd -u 10001 -g appgroup -s /sbin/nologin appuser

# Copy pre-built Spring Boot JAR
COPY --chown=10001:10001 target/student-api-0.0.1-SNAPSHOT.jar app.jar

# Run as non-root user
USER 10001:10001

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
