
# ==========================================
# Stage 1: Build Application
# ==========================================
FROM maven:3.9-eclipse-temurin-17 AS builder

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests


# ==========================================
# Stage 2: Runtime Environment
# ==========================================
FROM eclipse-temurin:17-jre

WORKDIR /app

# Create an unprivileged user
RUN groupadd -g 10001 appgroup && \
    useradd -u 10001 -g appgroup -s /sbin/nologin appuser

# Copy executable JAR from build stage
COPY --from=builder /app/target/student-api-0.0.1-SNAPSHOT.jar app.jar

# Set ownership
RUN chown appuser:appgroup app.jar

# Run as non-root user
USER 10001:10001

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
