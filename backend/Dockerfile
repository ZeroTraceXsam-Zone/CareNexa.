FROM eclipse-temurin:21-jdk AS build
WORKDIR /app
COPY . .
RUN apt-get update && apt-get install -y maven && mvn -q -DskipTests package
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/carenexa-backend-1.0.0.jar app.jar
EXPOSE 8080 9090
ENTRYPOINT ["java","-jar","app.jar"]
