import java.time.LocalDateTime;

/**
 * Domestic flight subclass.
 * Demonstrates: Inheritance, Method Overriding
 */
public class DomesticFlight extends Flight {

    private String regionCode;

    public DomesticFlight() {
        super();
        this.regionCode = "UNKNOWN";
    }

    public DomesticFlight(String flightId, String airlineName, String departureLocation,
                          String destination, LocalDateTime departureTime,
                          LocalDateTime arrivalTime, int capacity, String regionCode) {
        super(flightId, airlineName, departureLocation, destination,
              departureTime, arrivalTime, capacity);
        this.regionCode = regionCode;
    }

    public String getRegionCode() { return regionCode; }
    public void setRegionCode(String regionCode) { this.regionCode = regionCode; }

    @Override
    public String getFlightType() {
        return "Domestic Flight [Region: " + regionCode + "]";
    }

    @Override
    public String calculateFlightDuration() {
        return "Domestic | " + super.calculateFlightDuration();
    }

    @Override
    public String toString() {
        return "DomesticFlight{regionCode='" + regionCode + "', " + super.toString() + "}";
    }
}
