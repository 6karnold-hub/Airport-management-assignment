import java.time.LocalDate;

/**
 * Represents a flight reservation.
 */
public class Reservation {

    private String reservationId;
    private Passenger passenger;
    private Flight flight;
    private LocalDate bookingDate;
    private String status; // PENDING / CONFIRMED / CANCELLED

    // Default constructor
    public Reservation() {
        this.reservationId = "UNKNOWN";
        this.bookingDate   = LocalDate.now();
        this.status        = "PENDING";
    }

    // Parameterized constructor
    public Reservation(String reservationId, Passenger passenger, Flight flight) {
        this.reservationId = reservationId;
        this.passenger     = passenger;
        this.flight        = flight;
        this.bookingDate   = LocalDate.now();
        this.status        = "PENDING";
    }

    // Getters
    public String getReservationId()  { return reservationId; }
    public Passenger getPassenger()   { return passenger; }
    public Flight getFlight()         { return flight; }
    public LocalDate getBookingDate() { return bookingDate; }
    public String getStatus()         { return status; }

    // Setters
    public void setReservationId(String reservationId) { this.reservationId = reservationId; }
    public void setPassenger(Passenger passenger)      { this.passenger = passenger; }
    public void setFlight(Flight flight)               { this.flight = flight; }
    public void setBookingDate(LocalDate bookingDate)  { this.bookingDate = bookingDate; }
    public void setStatus(String status)               { this.status = status; }

    /** Confirm the reservation */
    public boolean confirmReservation() {
        if (flight.bookSeat()) {
            this.status = "CONFIRMED";
            System.out.println("Reservation " + reservationId + " confirmed.");
            return true;
        } else {
            System.out.println("ERROR: No available seats on flight " + flight.getFlightId());
            return false;
        }
    }

    /** Cancel the reservation */
    public void cancelReservation() {
        if ("CONFIRMED".equals(status)) {
            flight.releaseSeat();
        }
        this.status = "CANCELLED";
        System.out.println("Reservation " + reservationId + " cancelled.");
    }

    /** Update a reservation field */
    public void updateReservation(String field, String value) {
        if ("STATUS".equalsIgnoreCase(field)) {
            this.status = value;
        }
        System.out.println("Reservation " + reservationId + " updated: " + field + " -> " + value);
    }

    @Override
    public String toString() {
        return "Reservation{" +
               "reservationId='" + reservationId + '\'' +
               ", passenger=" + (passenger != null ? passenger.getFullName() : "N/A") +
               ", flight=" + (flight != null ? flight.getFlightId() : "N/A") +
               ", bookingDate=" + bookingDate +
               ", status='" + status + '\'' +
               '}';
    }
}
