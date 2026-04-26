/**
 * Represents a flight ticket.
 */
public class Ticket {

    private String ticketId;
    private Passenger passenger;
    private Flight flight;
    private String seatNumber;
    private String classType; // Economy / Business / First
    private double price;

    // Default constructor
    public Ticket() {
        this.ticketId   = "UNKNOWN";
        this.seatNumber = "UNKNOWN";
        this.classType  = "Economy";
        this.price      = 0.0;
    }

    // Parameterized constructor
    public Ticket(String ticketId, Passenger passenger, Flight flight,
                  String seatNumber, String classType) {
        this.ticketId   = ticketId;
        this.passenger  = passenger;
        this.flight     = flight;
        this.seatNumber = seatNumber;
        this.classType  = classType;
        this.price      = calculateTicketPrice();
    }

    // Getters
    public String getTicketId()      { return ticketId; }
    public Passenger getPassenger()  { return passenger; }
    public Flight getFlight()        { return flight; }
    public String getSeatNumber()    { return seatNumber; }
    public String getClassType()     { return classType; }
    public double getPrice()         { return price; }

    // Setters
    public void setTicketId(String ticketId)       { this.ticketId = ticketId; }
    public void setPassenger(Passenger passenger)  { this.passenger = passenger; }
    public void setFlight(Flight flight)           { this.flight = flight; }
    public void setSeatNumber(String seatNumber)   { this.seatNumber = seatNumber; }
    public void setClassType(String classType)     { this.classType = classType; this.price = calculateTicketPrice(); }

    /** Calculate price based on class type */
    public double calculateTicketPrice() {
        return switch (classType.toUpperCase()) {
            case "FIRST"    -> 800.00;
            case "BUSINESS" -> 400.00;
            default         -> 150.00; // Economy
        };
    }

    /** Generate formatted ticket details */
    public String generateTicketDetails() {
        return """
               ╔══════════════════════════════════════╗
               ║           FLIGHT TICKET              ║
               ╠══════════════════════════════════════╣
               ║ Ticket ID   : %s
               ║ Passenger   : %s
               ║ Passport    : %s
               ║ Flight      : %s
               ║ From        : %s
               ║ To          : %s
               ║ Departure   : %s
               ║ Seat        : %s
               ║ Class       : %s
               ║ Price       : $%.2f
               ╚══════════════════════════════════════╝
               """.formatted(
                ticketId,
                passenger.getFullName(),
                passenger.getPassportNumber(),
                flight.getFlightId(),
                flight.getDepartureLocation(),
                flight.getDestination(),
                flight.getDepartureTime(),
                seatNumber,
                classType,
                price
        );
    }

    @Override
    public String toString() {
        return "Ticket{ticketId='" + ticketId + "', passenger=" + passenger.getFullName()
               + ", flight=" + flight.getFlightId() + ", seat='" + seatNumber
               + "', class='" + classType + "', price=$" + price + "}";
    }
}
