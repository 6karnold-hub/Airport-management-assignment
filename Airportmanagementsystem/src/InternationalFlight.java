import java.time.LocalDateTime;

/**
 * International flight subclass.
 */
public class InternationalFlight extends Flight {

    private boolean passportRequired;
    private String visaRequirement;

    public InternationalFlight() {
        super();
        this.passportRequired = true;
        this.visaRequirement = "NONE";
    }

    public InternationalFlight(String flightId, String airlineName, String departureLocation,
                               String destination, LocalDateTime departureTime,
                               LocalDateTime arrivalTime, int capacity,
                               boolean passportRequired, String visaRequirement) {
        super(flightId, airlineName, departureLocation, destination,
              departureTime, arrivalTime, capacity);
        this.passportRequired = passportRequired;
        this.visaRequirement = visaRequirement;
    }

    public boolean isPassportRequired()              { return passportRequired; }
    public String getVisaRequirement()               { return visaRequirement; }
    public void setPassportRequired(boolean req)     { this.passportRequired = req; }
    public void setVisaRequirement(String visa)      { this.visaRequirement = visa; }

    @Override
    public String getFlightType() {
        return "International Flight [Passport: " + (passportRequired ? "Required" : "Not Required")
               + ", Visa: " + visaRequirement + "]";
    }

    @Override
    public String calculateFlightDuration() {
        return "International | " + super.calculateFlightDuration();
    }

    @Override
    public String toString() {
        return "InternationalFlight{passportRequired=" + passportRequired
               + ", visaRequirement='" + visaRequirement + "', " + super.toString() + "}";
    }
}
