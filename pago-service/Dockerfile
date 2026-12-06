FROM eclipse-temurin:17-jdk-alpine AS build
RUN apk add --no-cache maven
WORKDIR /app

COPY pom.xml ./pom.xml
COPY pago-service/pom.xml ./pago-service/pom.xml
COPY pago-service/src ./pago-service/src

RUN mvn package -DskipTests -B -q -f ./pago-service/pom.xml

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /app/pago-service/target/pago-service-*.jar app.jar
EXPOSE 8083
ENTRYPOINT ["java", "-jar", "app.jar"]
