# syntax=docker/dockerfile:1.7

# ---------- BUILD ----------
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /workspace

COPY pom.xml .
COPY plovila-service/pom.xml plovila-service/
COPY plovila-service/src plovila-service/src

# cache za ~/.m2 -> drugi build je mnogo brži
RUN --mount=type=cache,target=/root/.m2 \
    mvn -B -pl plovila-service -am clean package -DskipTests

# ---------- RUNTIME ----------
FROM eclipse-temurin:21-jre AS runtime
WORKDIR /app

RUN groupadd --system nautika_admin && useradd --system --gid nautika_admin nautika_admin

COPY --from=build /workspace/plovila-service/target/plovila-service-*.jar app.jar

USER nautika_admin:nautika_admin
EXPOSE 8081

ENV JAVA_TOOL_OPTIONS="-XX:MaxRAMPercentage=75 -XX:+ExitOnOutOfMemoryError"
ENV TZ=Europe/Belgrade

ENTRYPOINT ["java", "-jar", "/app/app.jar"]