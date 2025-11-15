# Build stage
FROM eclipse-temurin:21-jdk AS build

WORKDIR /app
COPY . .

RUN ./mvnw -q -DskipTests package

# Run stage
FROM eclipse-temurin:21-jre

WORKDIR /app
COPY --from=build /app/target/tourbot-1.0.0.jar app.jar

ENV TELEGRAM_BOT_TOKEN=""
ENV TELEGRAM_BOT_USERNAME=""
ENV GROQ_API_KEY=""

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
