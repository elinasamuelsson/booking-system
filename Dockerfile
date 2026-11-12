FROM eclipse-temurin:25-jdk AS build

WORKDIR /workspace
COPY . .
RUN chmod +x gradlew \
    && ./gradlew --no-daemon bootJar \
    && cp "$(find build/libs -maxdepth 1 -type f -name '*.jar' ! -name '*-plain.jar' -print -quit)" /app.jar

FROM eclipse-temurin:25-jre

WORKDIR /app
COPY --from=build /app.jar ./app.jar

EXPOSE 3000
ENTRYPOINT ["java", "-jar", "app.jar"]