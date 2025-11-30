# Backend multi-stage Dockerfile
# Build using Maven with JDK 21
FROM maven:3.9.4-eclipse-temurin-21 AS build
WORKDIR /app
COPY . /app
# Use the wrapper if present, otherwise mvn in image
RUN mvn -DskipTests clean package

# Runtime image
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
# Copy the packaged jar (artifactId: GestionEmployer, version: 0.0.1-SNAPSHOT)
COPY --from=build /app/target/GestionEmployer-0.0.1-SNAPSHOT.jar /app/app.jar

EXPOSE 9090

ENTRYPOINT ["java","-jar","/app/app.jar"]
