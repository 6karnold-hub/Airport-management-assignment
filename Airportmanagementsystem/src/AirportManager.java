import java.util.ArrayList;
import java.util.List;

/**
 * AirportManager extends AirportEntity and implements all three interfaces.
 * Demonstrates: Inheritance, Polymorphism, Interface implementation
 */
public class AirportManager extends AirportEntity implements Reservable, Payable, Trackable {

    private String airportName;
    private int terminalNumber;
    private String managerName;
    private String currentLocation;
    private List<String> activityLog;

    // Default constructor
    public AirportManager() {
        super();
        this.airportName = "UNKNOWN";
        this.terminalNumber = 0;
        this.managerName = "UNKNOWN";
        this.currentLocation = "UNKNOWN";
        this.activityLog = new ArrayList<>();
    }

    // Parameterized constructor
    public AirportManager(String entityId, String name, String airportName,
                          int terminalNumber, String managerName) {
        super(entityId, name, "ACTIVE");
        this.airportName = airportName;
        this.terminalNumber = terminalNumber;
        this.managerName = managerName;
        this.currentLocation = airportName;
        this.activityLog = new ArrayList<>();
    }

    // Getters
    public String getAirportName()   { return airportName; }
    public int getTerminalNumber()   { return terminalNumber; }
    public String getManagerName()   { return managerName; }

    // Setters
    public void setAirportName(String airportName)     { this.airportName = airportName; }
    public void setTerminalNumber(int terminalNumber)  { this.terminalNumber = terminalNumber; }
    public void setManagerName(String managerName)     { this.managerName = managerName; }

    // ─── AirportEntity abstract methods ───────────────────────────────────────

    @Override
    public boolean validateEntity() {
        return InputValidator.isNotEmpty(airportName)
                && InputValidator.isNotEmpty(managerName)
                && terminalNumber > 0;
    }

    @Override
    public void activateEntity() {
        setStatus("ACTIVE");
        logActivity("AirportManager activated.");
    }

    @Override
    public void deactivateEntity() {
        setStatus("INACTIVE");
        logActivity("AirportManager deactivated.");
    }

    @Override
    public void updateDetails(String field, String value) {
        switch (field.toUpperCase()) {
            case "AIRPORTNAME"  -> setAirportName(value);
            case "MANAGERNAME"  -> setManagerName(value);
            case "NAME"         -> setName(value);
            default             -> System.out.println("Unknown field: " + field);
        }
        logActivity("Updated field: " + field + " to " + value);
    }

    @Override
    public String generateReport() {
        return "=== Airport Manager Report ===\n" +
               "Manager  : " + managerName + "\n" +
               "Airport  : " + airportName + "\n" +
               "Terminal : " + terminalNumber + "\n" +
               "Status   : " + getStatus();
    }

    @Override
    public void logActivity(String activity) {
        activityLog.add(activity);
        System.out.println("[LOG] " + activity);
    }

    @Override
    public String checkStatus() {
        return "AirportManager [" + managerName + "] status: " + getStatus();
    }

    @Override
    public void archiveEntity() {
        setStatus("ARCHIVED");
        logActivity("AirportManager archived.");
    }

    @Override
    public void restoreEntity() {
        setStatus("ACTIVE");
        logActivity("AirportManager restored.");
    }

    @Override
    public void displaySummary() {
        System.out.println(generateReport());
    }

    // ─── Reservable ───────────────────────────────────────────────────────────

    @Override
    public Reservation createReservation(Passenger passenger, Flight flight) {
        String resId = "RES-" + System.currentTimeMillis();
        Reservation res = new Reservation(resId, passenger, flight);
        logActivity("Reservation created: " + resId);
        return res;
    }

    @Override
    public boolean cancelReservation(String reservationId) {
        logActivity("Reservation cancelled: " + reservationId);
        return true;
    }

    @Override
    public boolean modifyReservation(String reservationId, String field, String newValue) {
        logActivity("Reservation " + reservationId + " modified: " + field + " -> " + newValue);
        return true;
    }

    // ─── Payable ──────────────────────────────────────────────────────────────

    @Override
    public boolean processPayment(Payment payment) {
        payment.setPaymentStatus("COMPLETED");
        logActivity("Payment processed: " + payment.getPaymentId());
        return true;
    }

    @Override
    public double calculateAmount(String serviceType, int quantity) {
        return switch (serviceType.toUpperCase()) {
            case "ECONOMY"  -> 150.0 * quantity;
            case "BUSINESS" -> 400.0 * quantity;
            case "FIRST"    -> 800.0 * quantity;
            default         -> 100.0 * quantity;
        };
    }

    @Override
    public String generateReceipt(Payment payment) {
        return "=== Payment Receipt ===\n" +
               "Payment ID : " + payment.getPaymentId() + "\n" +
               "Amount     : $" + payment.getAmount() + "\n" +
               "Method     : " + payment.getPaymentMethod() + "\n" +
               "Status     : " + payment.getPaymentStatus();
    }

    // ─── Trackable ────────────────────────────────────────────────────────────

    @Override
    public String trackStatus() {
        return "Manager [" + managerName + "] is at " + currentLocation;
    }

    @Override
    public void updateLocation(String newLocation) {
        this.currentLocation = newLocation;
        logActivity("Location updated to: " + newLocation);
    }

    @Override
    public String getCurrentLocation() {
        return currentLocation;
    }

    @Override
    public String toString() {
        return "AirportManager{" +
               "airportName='" + airportName + '\'' +
               ", terminalNumber=" + terminalNumber +
               ", managerName='" + managerName + '\'' +
               ", " + super.toString() + '}';
    }
}
