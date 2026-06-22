# Shared multi-stage Dockerfile for all Java microservices.
# Build context must be the project root.
# Pass MODULE_NAME as a build arg (e.g., whale-gateway)

ARG MODULE_NAME

# ---------- Stage 1: Maven Build ----------
FROM maven:3.9-eclipse-temurin-17-alpine AS build
ARG MODULE_NAME
WORKDIR /workspace

# Copy parent pom and all module poms for dependency resolution
COPY pom.xml .
COPY whale-common/pom.xml whale-common/pom.xml
COPY whale-gateway/pom.xml whale-gateway/pom.xml
COPY whale-auth/pom.xml whale-auth/pom.xml
COPY whale-container/pom.xml whale-container/pom.xml
COPY whale-customer/pom.xml whale-customer/pom.xml
COPY whale-delivery/pom.xml whale-delivery/pom.xml
COPY whale-notification/pom.xml whale-notification/pom.xml
COPY whale-detention/pom.xml whale-detention/pom.xml

# Download dependencies (cached unless pom changes)
RUN mvn dependency:go-offline -B 2>/dev/null || true

# Copy source code
COPY whale-common/ whale-common/
COPY ${MODULE_NAME}/ ${MODULE_NAME}/

# Build target module + its dependencies
RUN mvn clean package -DskipTests -B -pl whale-common,${MODULE_NAME} -am

# ---------- Stage 2: Runtime ----------
FROM eclipse-temurin:17-jre-alpine
ARG MODULE_NAME
WORKDIR /app
COPY --from=build /workspace/${MODULE_NAME}/target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
