# =========================
# Stage 1 -> Build
# =========================
FROM maven:3.9.15-eclipse-temurin-17-noble AS builder

WORKDIR /app

# Copy pom first for Docker cache optimization
COPY pom.xml .

# Download dependencies separately
RUN mvn dependency:go-offline

# Copy source code
COPY src ./src

# Build application
RUN mvn clean package -DskipTests

# =========================
# Stage 2 -> Runtime
# =========================

FROM eclipse-temurin:17-jre-noble

WORKDIR /app

ENV PORT=6001

COPY --from=BUILDER /app/target/*.jar app.jar

EXPOSE ${PORT}

ENTRYPOINT ["sh", "-c", "java -Dserver.port=${PORT} -jar app.jar"]





