FROM gradle:8-jdk19 AS build

LABEL maintainer="Бикмаев Денис"
LABEL version="1.0"
LABEL description="Multi-stage Spring Boot application with PostgreSQL"

WORKDIR /app

COPY gradlew .
COPY gradle ./gradle
COPY build.gradle .
COPY settings.gradle .

# Скачиваем зависимости (кэшируется Docker)
RUN ./gradlew build -x test --no-daemon || return 0

# Теперь копируем исходники
COPY src ./src

# Сборка JAR
RUN ./gradlew bootJar --no-daemon

FROM eclipse-temurin:19-jre

WORKDIR /app

COPY --from=build /app/build/libs/*.jar app.jar

EXPOSE 8000

ONBUILD RUN echo "Сборка и запуск произведены. Автор: Бикмаев Денис"

ENTRYPOINT ["java", "-jar", "app.jar"]