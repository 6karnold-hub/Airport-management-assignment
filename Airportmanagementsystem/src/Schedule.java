import java.time.LocalDateTime;

/**
 * Represents a flight schedule entry.
 */
public class Schedule {

    private String scheduleId;
    private Flight flight;
    private Gate gate;
    private LocalDateTime departureTime;

    public Schedule() {
        this.scheduleId    = "UNKNOWN";
        this.departureTime = LocalDateTime.now();
    }

    public Schedule(String scheduleId, Flight flight, Gate gate, LocalDateTime departureTime) {
        this.scheduleId    = scheduleId;
        this.flight        = flight;
        this.gate          = gate;
        this.departureTime = departureTime;
    }

    public String getScheduleId()           { return scheduleId; }
    public Flight getFlight()               { return flight; }
    public Gate getGate()                   { return gate; }
    public LocalDateTime getDepartureTime() { return departureTime; }

    public void setScheduleId(String scheduleId)         { this.scheduleId = scheduleId; }
    public void setFlight(Flight flight)                 { this.flight = flight; }
    public void setGate(Gate gate)                       { this.gate = gate; }
    public void setDepartureTime(LocalDateTime time)     { this.departureTime = time; }

    @Override
    public String toString() {
        return "Schedule{scheduleId='" + scheduleId
               + "', flight=" + (flight != null ? flight.getFlightId() : "N/A")
               + ", gate=" + (gate != null ? gate.getGateId() : "N/A")
               + ", departureTime=" + departureTime + "}";
    }
}
