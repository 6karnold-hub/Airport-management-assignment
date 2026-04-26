import java.time.LocalDateTime;

/**
 * Represents a boarding pass issued to a passenger.
 */
public class BoardingPass {

    private String boardingPassId;
    private Ticket ticket;
    private String gateNumber;
    private LocalDateTime boardingTime;

    // Default constructor
    public BoardingPass() {
        this.boardingPassId = "UNKNOWN";
        this.gateNumber     = "UNKNOWN";
        this.boardingTime   = LocalDateTime.now();
    }

    // Parameterized constructor
    public BoardingPass(String boardingPassId, Ticket ticket,
                        String gateNumber, LocalDateTime boardingTime) {
        this.boardingPassId = boardingPassId;
        this.ticket         = ticket;
        this.gateNumber     = gateNumber;
        this.boardingTime   = boardingTime;
    }

    // Getters
    public String getBoardingPassId()       { return boardingPassId; }
    public Ticket getTicket()               { return ticket; }
    public String getGateNumber()           { return gateNumber; }
    public LocalDateTime getBoardingTime()  { return boardingTime; }

    // Setters
    public void setBoardingPassId(String boardingPassId) { this.boardingPassId = boardingPassId; }
    public void setTicket(Ticket ticket)                 { this.ticket = ticket; }
    public void setGateNumber(String gateNumber)         { this.gateNumber = gateNumber; }
    public void setBoardingTime(LocalDateTime time)      { this.boardingTime = time; }

    /** Generate formatted boarding pass */
    public String generateBoardingPassDetails() {
        Passenger p = ticket.getPassenger();
        Flight f    = ticket.getFlight();
        return """
               ╔══════════════════════════════════════╗
               ║           BOARDING PASS              ║
               ╠══════════════════════════════════════╣
               ║ BP ID       : %s
               ║ Passenger   : %s
               ║ Flight      : %s
               ║ From        : %s → To: %s
               ║ Seat        : %s  Class: %s
               ║ Gate        : %s
               ║ Boarding    : %s
               ╚══════════════════════════════════════╝
               """.formatted(
                boardingPassId,
                p.getFullName(),
                f.getFlightId(),
                f.getDepartureLocation(), f.getDestination(),
                ticket.getSeatNumber(), ticket.getClassType(),
                gateNumber,
                boardingTime
        );
    }

    @Override
    public String toString() {
        return "BoardingPass{boardingPassId='" + boardingPassId + "', gate='" + gateNumber
               + "', boardingTime=" + boardingTime + "}";
    }
}
