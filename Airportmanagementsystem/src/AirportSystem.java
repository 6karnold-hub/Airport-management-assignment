import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * AirportSystem — Main class.
 * Handles all user interaction, input validation, object creation,
 * reservation processing, and output generation.
 *
 * Demonstrates: All OOP concepts integrated together.
 */
public class AirportSystem {

    // ─── System-wide data stores ───────────────────────────────────────────────
    private static final List<Flight>      flights      = new ArrayList<>();
    private static final List<Passenger>   passengers   = new ArrayList<>();
    private static final List<Reservation> reservations = new ArrayList<>();
    private static final List<Payment>     payments     = new ArrayList<>();
    private static final List<Ticket>      tickets      = new ArrayList<>();

    private static final Scanner scanner = new Scanner(System.in);
    private static AirportManager manager;
    private static ReportGenerator reportGenerator = new ReportGenerator();

    // ─── Entry point ──────────────────────────────────────────────────────────

    public static void main(String[] args) {
        initializeSystem();
        showWelcome();

        boolean running = true;
        while (running) {
            showMainMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> registerPassenger();
                case "2" -> bookFlight();
                case "3" -> viewAllFlights();
                case "4" -> viewPassengerDetails();
                case "5" -> generateReports();
                case "6" -> managerOperations();
                case "0" -> {
                    System.out.println("\nThank you for using the Airport Management System. Goodbye!");
                    running = false;
                }
                default  -> System.out.println("  Invalid option. Please enter a number from the menu.");
            }
        }
        scanner.close();
    }

    // ─── System Initialization ────────────────────────────────────────────────

    private static void initializeSystem() {
        // Create airport manager
        manager = new AirportManager("MGR-001", "Main Manager",
                "Nairobi International Airport", 3, "John Kamau");

        // Pre-load sample flights using the factory (polymorphism)
        flights.add(FlightFactory.createFlight("DOMESTIC",
                "KQ101", "Kenya Airways", "Nairobi", "Mombasa",
                LocalDateTime.now().plusHours(2), LocalDateTime.now().plusHours(3),
                120, "COAST"));

        flights.add(FlightFactory.createFlight("INTERNATIONAL",
                "EK202", "Emirates", "Nairobi", "Dubai",
                LocalDateTime.now().plusHours(5), LocalDateTime.now().plusHours(10),
                300, "VISA_ON_ARRIVAL"));

        flights.add(FlightFactory.createFlight("CARGO",
                "DH303", "DHL Air", "Nairobi", "London",
                LocalDateTime.now().plusHours(8), LocalDateTime.now().plusHours(18),
                50, "20000"));

        flights.add(FlightFactory.createFlight("CHARTER",
                "PV404", "Private Air", "Nairobi", "Zanzibar",
                LocalDateTime.now().plusHours(1), LocalDateTime.now().plusHours(2),
                20, "Safaricom Ltd"));

        flights.add(FlightFactory.createFlight("EMERGENCY",
                "EM505", "Air Rescue", "Nairobi", "Kisumu",
                LocalDateTime.now().plusMinutes(30), LocalDateTime.now().plusHours(1),
                10, "3"));
    }

    // ─── Menus ────────────────────────────────────────────────────────────────

    private static void showWelcome() {
        System.out.println("""
                ╔══════════════════════════════════════════════╗
                ║    NAIROBI INTERNATIONAL AIRPORT SYSTEM      ║
                ║         Airport Management System v1.0       ║
                ╚══════════════════════════════════════════════╝
                """);
    }

    private static void showMainMenu() {
        System.out.println("""
                ┌──────────────────────────────────────┐
                │              MAIN MENU               │
                ├──────────────────────────────────────┤
                │  1. Register Passenger               │
                │  2. Book a Flight                    │
                │  3. View All Flights                 │
                │  4. View Passenger Details           │
                │  5. Generate Reports                 │
                │  6. Manager Operations               │
                │  0. Exit                             │
                └──────────────────────────────────────┘
                Enter choice: """);
    }

    // ─── 1. Register Passenger ────────────────────────────────────────────────

    private static void registerPassenger() {
        System.out.println("\n─── Register New Passenger ───");

        String fullName       = promptValidated("Full Name", "name");
        String passportNumber = promptValidated("Passport Number (e.g. AB123456)", "passport");
        String nationality    = promptValidated("Nationality", "name");
        String phoneNumber    = promptValidated("Phone Number (e.g. +254712345678)", "phone");

        // Check for duplicate passport
        for (Passenger p : passengers) {
            if (p.getPassportNumber().equalsIgnoreCase(passportNumber)) {
                System.out.println("  ERROR: A passenger with passport " + passportNumber + " is already registered.");
                return;
            }
        }

        String passengerId = "PAX-" + (passengers.size() + 1);
        Passenger passenger = new Passenger(passengerId, fullName, passportNumber, nationality, phoneNumber);
        passengers.add(passenger);

        System.out.println("\n  ✔ Passenger registered successfully!");
        System.out.println("  " + passenger);
    }

    // ─── 2. Book a Flight ─────────────────────────────────────────────────────

    private static void bookFlight() {
        System.out.println("\n─── Book a Flight ───");

        if (passengers.isEmpty()) {
            System.out.println("  No passengers registered. Please register a passenger first.");
            return;
        }

        // Select passenger
        System.out.println("  Registered Passengers:");
        for (int i = 0; i < passengers.size(); i++) {
            System.out.printf("  [%d] %s (%s)%n", i + 1,
                    passengers.get(i).getFullName(), passengers.get(i).getPassengerId());
        }
        int passengerIndex = promptIntInRange("Select passenger number", 1, passengers.size()) - 1;
        Passenger selectedPassenger = passengers.get(passengerIndex);

        // Select flight
        System.out.println("\n  Available Flights:");
        for (int i = 0; i < flights.size(); i++) {
            Flight f = flights.get(i);
            System.out.printf("  [%d] %s | %s → %s | %s | Seats: %d/%d%n",
                    i + 1, f.getFlightId(), f.getDepartureLocation(), f.getDestination(),
                    f.getFlightType(), f.getAvailableSeats(), f.getCapacity());
        }
        int flightIndex = promptIntInRange("Select flight number", 1, flights.size()) - 1;
        Flight selectedFlight = flights.get(flightIndex);

        // Check overbooking
        if (selectedFlight.getAvailableSeats() <= 0) {
            System.out.println("  ERROR: Flight " + selectedFlight.getFlightId() + " is fully booked.");
            return;
        }

        // Seat number
        String seatNumber = promptValidated("Seat Number (e.g. 12A)", "seat");

        // Class type
        String classType = promptValidated("Class Type (Economy / Business / First)", "classtype");

        // Payment method
        String paymentMethod = promptValidated("Payment Method (Cash / Card / Online)", "paymentmethod");

        // ── Create objects ──
        // Reservation
        Reservation reservation = manager.createReservation(selectedPassenger, selectedFlight);
        boolean confirmed = reservation.confirmReservation();
        if (!confirmed) return;
        reservations.add(reservation);

        // Ticket
        String ticketId = "TKT-" + (tickets.size() + 1);
        Ticket ticket = new Ticket(ticketId, selectedPassenger, selectedFlight, seatNumber, classType);
        tickets.add(ticket);

        // Payment
        String paymentId = "PAY-" + (payments.size() + 1);
        Payment payment = new Payment(paymentId, ticket.getPrice(), paymentMethod);
        manager.processPayment(payment);
        payments.add(payment);

        // Boarding pass
        String bpId = "BP-" + ticketId;
        LocalDateTime boardingTime = selectedFlight.getDepartureTime().minusMinutes(30);
        BoardingPass boardingPass = new BoardingPass(bpId, ticket, "G" + (flightIndex + 1), boardingTime);

        // Security check
        SecurityCheck secCheck = new SecurityCheck("SEC-" + ticketId, selectedPassenger, "PASSED", "All clear");

        // Baggage
        System.out.print("  Baggage weight in kg (e.g. 23.5): ");
        double baggageWeight = 0;
        while (true) {
            try {
                baggageWeight = InputValidator.validatePositiveDouble(scanner.nextLine(), "Baggage weight");
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("  " + e.getMessage());
                System.out.print("  Re-enter baggage weight: ");
            }
        }
        Baggage baggage = new Baggage("BAG-" + ticketId, baggageWeight, selectedPassenger, "CHECKED_IN");

        // Notification
        Notification notification = new Notification(
                "NOTIF-" + ticketId,
                "Your booking for flight " + selectedFlight.getFlightId() + " is confirmed!",
                selectedPassenger.getFullName());
        notification.send();

        // ── Print all outputs ──
        System.out.println("\n" + ticket.generateTicketDetails());
        System.out.println(boardingPass.generateBoardingPassDetails());
        System.out.println(manager.generateReceipt(payment));
        System.out.println("\n  Security Check : " + secCheck);
        System.out.println("  Baggage        : " + baggage);
        System.out.println("  Flight Duration: " + selectedFlight.calculateFlightDuration());
    }

    // ─── 3. View All Flights ──────────────────────────────────────────────────

    private static void viewAllFlights() {
        System.out.println("\n" + reportGenerator.generateDailyFlightsReport(flights));
    }

    // ─── 4. View Passenger Details ────────────────────────────────────────────

    private static void viewPassengerDetails() {
        System.out.println("\n─── Passenger Details ───");
        if (passengers.isEmpty()) {
            System.out.println("  No passengers registered yet.");
            return;
        }
        for (Passenger p : passengers) {
            System.out.println("  " + p);
        }
    }

    // ─── 5. Generate Reports ──────────────────────────────────────────────────

    private static void generateReports() {
        System.out.println("""
                \n─── Reports ───
                  1. Daily Flights Report
                  2. Passenger Statistics
                  3. Revenue Report
                  4. Delays Report
                  Enter choice: """);
        String choice = scanner.nextLine().trim();
        switch (choice) {
            case "1" -> System.out.println(reportGenerator.generateDailyFlightsReport(flights));
            case "2" -> System.out.println(reportGenerator.generatePassengerStatisticsReport(passengers));
            case "3" -> System.out.println(reportGenerator.generateRevenueReport(payments));
            case "4" -> System.out.println(reportGenerator.generateDelaysReport(new ArrayList<>()));
            default  -> System.out.println("  Invalid report option.");
        }
    }

    // ─── 6. Manager Operations ────────────────────────────────────────────────

    private static void managerOperations() {
        System.out.println("\n─── Manager Operations ───");
        manager.displaySummary();
        System.out.println("  Location : " + manager.getCurrentLocation());
        System.out.println("  Status   : " + manager.checkStatus());
        System.out.println("  Tracking : " + manager.trackStatus());
        System.out.println("  Valid    : " + manager.validateEntity());
    }

    // ─── Input Helpers ────────────────────────────────────────────────────────

    /**
     * Prompts the user for input and validates it based on the field type.
     * Re-prompts until valid input is provided.
     */
    private static String promptValidated(String label, String validationType) {
        while (true) {
            System.out.print("  " + label + ": ");
            String input = scanner.nextLine();
            try {
                return switch (validationType.toLowerCase()) {
                    case "passport"     -> InputValidator.validatePassportNumber(input);
                    case "seat"         -> InputValidator.validateSeatNumber(input);
                    case "phone"        -> InputValidator.validatePhoneNumber(input);
                    case "classtype"    -> InputValidator.validateClassType(input);
                    case "paymentmethod"-> InputValidator.validatePaymentMethod(input);
                    default             -> InputValidator.validateNotEmpty(input, label);
                };
            } catch (IllegalArgumentException e) {
                System.out.println("  " + e.getMessage());
            }
        }
    }

    /**
     * Prompts for an integer within a given range, re-prompting on invalid input.
     */
    private static int promptIntInRange(String label, int min, int max) {
        while (true) {
            System.out.print("  " + label + " (" + min + "-" + max + "): ");
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value < min || value > max) {
                    System.out.println("  ERROR: Please enter a number between " + min + " and " + max + ".");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("  ERROR: '" + input + "' is not a valid number.");
            }
        }
    }
}
