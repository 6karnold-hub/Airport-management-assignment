import java.time.LocalDateTime;

/**
 * Emergency flight subclass.
 */
public class EmergencyFlight extends Flight {

    private int emergencyLevel; // 1 = low, 2 = medium, 3 = critical

    public EmergencyFlight() {
        super();
        this.emergencyLevel = 1;
    }

    public EmergencyFlight(String flightId, String airlineName, String departureLocation,
                           String destination, LocalDateTime departureTime,
                           LocalDateTime arrivalTime, int capacity, int emergencyLevel) {
        super(flightId, airlineName, departureLocation, destination,
              departureTime, arrivalTime, capacity);
        this.emergencyLevel = emergencyLevel;
    }

    public int getEmergencyLevel()              { return emergencyLevel; }
    public void setEmergencyLevel(int level)    { this.emergencyLevel = level; }

    public String getEmergencyDescription() {
        return switch (emergencyLevel) {
            case 1  -> "LOW";
            case 2  -> "MEDIUM";
            case 3  -> "CRITICAL";
            default -> "UNKNOWN";
        };
    }

    @Override
    public String getFlightType() {
        return "Emergency Flight [Level: " + getEmergencyDescription() + "]";
    }

    @Override
    public String calculateFlightDuration() {
        return "EMERGENCY | " + super.calculateFlightDuration();
    }

    @Override
    public String toString() {
        return "EmergencyFlight{emergencyLevel=" + emergencyLevel
               + " (" + getEmergencyDescription() + "), " + super.toString() + "}";
    }
}
