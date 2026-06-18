# syntax=docker/dockerfile:1

# ---------- Stage 1: build the executable jar ----------
FROM eclipse-temurin:26-jdk AS build
WORKDIR /app

# Copy Gradle wrapper and build files first to leverage Docker layer caching.
COPY gradlew settings.gradle build.gradle ./
COPY gradle ./gradle
RUN chmod +x gradlew

# Pre-download dependencies (cached unless build files change).
RUN ./gradlew --no-daemon dependencies > /dev/null 2>&1 || true

# Copy the source and build the jar (skip tests for a faster image build).
COPY src ./src
RUN ./gradlew --no-daemon clean bootJar -x test

# ---------- Stage 2: minimal runtime image ----------
FROM eclipse-temurin:26-jre AS runtime
WORKDIR /app

# Run as a non-root user for safety.
RUN useradd --system --create-home appuser
USER appuser

# Copy only the built jar from the build stage.
COPY --from=build /app/build/libs/routestock-0.0.1-SNAPSHOT.jar app.jar

# Render injects the PORT env var; the app reads it via server.port=${PORT}.
EXPOSE 8080

# Activate the production profile by default; can be overridden at runtime.
ENV SPRING_PROFILES_ACTIVE=prod

ENTRYPOINT ["java", "-jar", "app.jar"]
