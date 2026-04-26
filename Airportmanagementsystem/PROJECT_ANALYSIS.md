# Project Analysis: Airport Management System

## Overview
This is a console-based Java OOP project for an Airport Management System. The main entry point is `AirportSystem`, which starts the program, displays menus, receives user input, and connects the main features of the system.

## Main Features
- Passenger registration
- Flight booking
- Viewing available flights
- Viewing passenger details
- Generating reports
- Manager operations
- Ticket, baggage, payment, schedule, and notification handling

## OOP Concepts Used
- **Encapsulation:** Classes such as `Passenger`, `Flight`, `Ticket`, and `Payment` keep their data in fields and expose behaviour through methods.
- **Inheritance:** Classes such as `DomesticFlight`, `InternationalFlight`, `CargoFlight`, `CharterFlight`, and `EmergencyFlight` extend the base `Flight` class. Staff roles also extend the `Staff` class.
- **Polymorphism:** The system handles different flight types through the common `Flight` parent type.
- **Abstraction:** `AirportEntity` acts as an abstract base class, while interfaces such as `Payable`, `Reservable`, and `Trackable` define common behaviours.
- **Factory Pattern:** `FlightFactory` creates different types of flight objects depending on the selected flight category.

## Main Class
`AirportSystem` contains the `public static void main(String[] args)` method and is used as the executable main class in the JAR file.

## Docker Notes
The application is terminal-based. When running it in Docker, use interactive mode:

```bash
docker build -t airport-app .
docker run -it airport-app
```

## JAR Notes
The included JAR file is executable and uses `AirportSystem` as the main class:

```bash
java -jar AirportManagementSystem.jar
```

Because the uploaded `.class` files were compiled with a newer Java version, Java 25 or later is recommended.
