import java.time.LocalDateTime;

/**
 * Charter flight subclass.
 */
public class CharterFlight extends Flight {

    private String privateClientName;

    public CharterFlight() {
        super();
        this.privateClientName = "UNKNOWN";
    }

    public CharterFlight(String flightId, String airlineName, String departureLocation,
                         String destination, LocalDateTime departureTime,
                         LocalDateTime arrivalTime, int capacity, String privateClientName) {
        super(flightId, airlineName, departureLocation, destination,
              departureTime, arrivalTime, capacity);
        this.privateClientName = privateClientName;
    }

    public String getPrivateClientName()              { return privateClientName; }
    public void setPrivateClientName(String client)   { this.privateClientName = client; }

    @Override
    public String getFlightType() {
        return "Charter Flight [Client: " + privateClientName + "]";
    }

    @Override
    public String calculateFlightDuration() {
        return "Charter | " + super.calculateFlightDuration();
    }

    @Override
    public String toString() {
        return "CharterFlight{privateClientName='" + privateClientName + "', " + super.toString() + "}";
    }
}
