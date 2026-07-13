FROM eclipse-temurin:26-jdk

WORKDIR /app

COPY /target/dockerizeSpringBootApp-0.0.1-SNAPSHOT.jar  dockerize-springboot-app.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","dockerize-springboot-app.jar"]