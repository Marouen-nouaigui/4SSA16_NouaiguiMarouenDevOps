# Base image: Java 21 (runtime only, lighter than a full JDK)
FROM eclipse-temurin:21-jre

# Working folder inside the container
WORKDIR /app

# Copy the .jar built by Maven into the image
COPY target/*.jar app.jar

# Port the Spring Boot app listens on
EXPOSE 8080

# Command run when the container starts
ENTRYPOINT ["java", "-jar", "app.jar"]
