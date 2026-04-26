# How to Run the Airport Management System

## Option 1: Run the JAR directly
Make sure Java 25 or later is installed, then run:

```bash
java -jar AirportManagementSystem.jar
```

## Option 2: Run with Docker
Build the image:

```bash
docker build -t airport-management-system .
```

Run the program interactively:

```bash
docker run -it airport-management-system
```

## Alternative Dockerfile
If you want Docker to use the already-built JAR instead of compiling the source code, rename `Dockerfile.prebuilt` to `Dockerfile`, then run the same Docker commands.
