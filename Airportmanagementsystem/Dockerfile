# Airport Management System Dockerfile
# This project was compiled originally using a recent Java version, so Java 25 is used.

FROM eclipse-temurin:25-jdk AS build

WORKDIR /build
COPY src/ ./

# Compile all Java source files and create an executable JAR
RUN javac *.java \
    && printf 'Main-Class: AirportSystem\n' > manifest.txt \
    && jar cfm AirportManagementSystem.jar manifest.txt *.class

FROM eclipse-temurin:25-jre

WORKDIR /app
COPY --from=build /build/AirportManagementSystem.jar /app/AirportManagementSystem.jar

# The system is console-based, so run container with: docker run -it airport-management-system
CMD ["java", "-jar", "AirportManagementSystem.jar"]
