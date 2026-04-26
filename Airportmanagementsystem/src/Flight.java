import java.time.LocalDateTime;
import java.time.Duration;

/**
 * Base class for all flight types.
 * Demonstrates: Inheritance base, Encapsulation
 */
public class Flight {

    private String flightId;
    private String airlineName;
    private String departureLocation;
    private String destination;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private int capacity;
    private int bookedSeats;

    // Default constructor
    public Flight() {
        this.flightId = "UNKNOWN";
        this.airlineName = "UNKNOWN";
        this.departureLocation = "UNKNOWN";
        this.destination = "UNKNOWN";
        this.departureTime = LocalDateTime.now();
        this.arrivalTime = LocalDateTime.now().plusHours(1);
        this.capacity = 0;
        this.bookedSeats = 0;
    }

    // Parameterized constructor
    public Flight(String flightId, String airlineName, String departureLocation,
                  String destination, LocalDateTime departureTime,
                  LocalDateTime arrivalTime, int capacity) {
        this.flightId = flightId;
        this.airlineName = airlineName;
        this.departureLocation = departureLocation;
        this.destination = destination;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.capacity = capacity;
        this.bookedSeats = 0;
    }

    // Getters
    public String getFlightId()            { return flightId; }
    public String getAirlineName()         { return airlineName; }
    public String getDepartureLocation()   { return departureLocation; }
    public String getDestination()         { return destination; }
    public LocalDateTime getDepartureTime(){ return departureTime; }
    public LocalDateTime getArrivalTime()  { return arrivalTime; }
    public int getCapacity()               { return capacity; }
    public int getBookedSeats()            { return bookedSeats; }
    public int getAvailableSeats()         { return capacity - bookedSeats; }

    // Setters
    public void setFlightId(String flightId)                   { this.flightId = flightId; }
    public void setAirlineName(String airlineName)             { this.airlineName = airlineName; }
    public void setDepartureLocation(String departureLocation) { this.departureLocation = departureLocation; }
    public void setDestination(String destination)             { this.destination = destination; }
    public void setDepartureTime(LocalDateTime departureTime)  { this.departureTime = departureTime; }
    public void setArrivalTime(LocalDateTime arrivalTime)      { this.arrivalTime = arrivalTime; }
    public void setCapacity(int capacity)                      { this.capacity = capacity; }

    public boolean bookSeat() {
        if (bookedSeats < capacity) {
            bookedSeats++;
            return true;
        }
        return false; // Overbooked
    }

    public void releaseSeat() {
        if (bookedSeats > 0) bookedSeats--;
    }

    /** Calculate flight duration in hours and minutes */
    public String calculateFlightDuration() {
        Duration duration = Duration.between(departureTime, arrivalTime);
        long hours   = duration.toHours();
        long minutes = duration.toMinutesPart();
        return hours + "h " + minutes + "m";
    }

    public String getFlightType() {
        return "General Flight";
    }

    @Override
    public String toString() {
        return "Flight{" +
               "flightId='" + flightId + '\'' +
               ", airline='" + airlineName + '\'' +
               ", from='" + departureLocation + '\'' +
               ", to='" + destination + '\'' +
               ", departure=" + departureTime +
               ", arrival=" + arrivalTime +
               ", capacity=" + capacity +
               ", booked=" + bookedSeats +
               '}';
    }
}
