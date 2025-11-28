FROM eclipse-temurin:17-jdk
WORKDIR /app

# Adjust this line to whatever JAR Maven generates
COPY target/mini-cdn-1.0.0.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
