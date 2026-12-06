FROM eclipse-temurin:17-jdk-alpine AS build
RUN apk add --no-cache maven
WORKDIR /app

COPY pom.xml ./pom.xml
COPY compromiso-service/pom.xml ./compromiso-service/pom.xml
COPY compromiso-service/src ./compromiso-service/src

RUN mvn package -DskipTests -B -q -f ./compromiso-service/pom.xml

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /app/compromiso-service/target/compromiso-service-*.jar app.jar
EXPOSE 8082
ENTRYPOINT ["java", "-jar", "app.jar"]
