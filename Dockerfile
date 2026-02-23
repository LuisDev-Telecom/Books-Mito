FROM eclipse-temurin:21-jre

LABEL maintainer="mitocode.com"

COPY target/mito-books-0.0.1-SNAPSHOT.jar app.jar

ENTRYPOINT ["java", "-jar", "/app.jar"]
