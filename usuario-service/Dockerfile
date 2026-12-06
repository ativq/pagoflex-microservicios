FROM eclipse-temurin:17-jdk-alpine AS build
RUN apk add --no-cache maven
WORKDIR /app

COPY pom.xml ./pom.xml
COPY usuario-service/pom.xml ./usuario-service/pom.xml
COPY usuario-service/src ./usuario-service/src

RUN mvn package -DskipTests -B -q -f ./usuario-service/pom.xml

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /app/usuario-service/target/usuario-service-*.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]
