# ---- stage 1: build ----
FROM eclipse-temurin:25-jdk-alpine-3.24 AS build
WORKDIR /build

# (a) copy only what Maven needs to download dependencies
COPY mvnw pom.xml ./
COPY .mvn .mvn
RUN ./mvnw dependency:go-offline

# (b) copy the source and build the jar
COPY src src
RUN ./mvnw package -DskipTests

# ---- stage 2: run ----
FROM eclipse-temurin:25-jre-alpine-3.24
# Alpine uses BusyBox tools: -S = system account, -G = primary group
RUN addgroup -S app && adduser -S -G app app
WORKDIR /app
COPY --from=build /build/target/notes-0.0.1-SNAPSHOT.jar notes-app.jar
RUN mkdir data && chown app:app data
USER app
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "notes-app.jar"]