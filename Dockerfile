# Container del test runner — solo necesita Java + Gradle.
# Chrome corre en el servicio selenium/standalone-chrome (ver docker-compose.yml).
FROM eclipse-temurin:17-jdk-jammy

WORKDIR /app

# Cachear dependencias de Gradle en una capa separada
COPY gradlew .
COPY gradle/ gradle/
COPY build.gradle settings.gradle ./
RUN chmod +x gradlew && ./gradlew dependencies --no-daemon -q

# Copiar código fuente
COPY src/ src/

CMD ["./gradlew", "test", "--no-daemon"]
