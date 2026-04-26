/**
 * Represents a security check for a passenger.
 */
public class SecurityCheck {

    private String checkId;
    private Passenger passenger;
    private String status; // PENDING / PASSED / FAILED
    private String remarks;

    public SecurityCheck() {
        this.checkId  = "UNKNOWN";
        this.status   = "PENDING";
        this.remarks  = "";
    }

    public SecurityCheck(String checkId, Passenger passenger, String status, String remarks) {
        this.checkId   = checkId;
        this.passenger = passenger;
        this.status    = status;
        this.remarks   = remarks;
    }

    public String getCheckId()       { return checkId; }
    public Passenger getPassenger()  { return passenger; }
    public String getStatus()        { return status; }
    public String getRemarks()       { return remarks; }

    public void setCheckId(String checkId)         { this.checkId = checkId; }
    public void setPassenger(Passenger passenger)  { this.passenger = passenger; }
    public void setStatus(String status)           { this.status = status; }
    public void setRemarks(String remarks)         { this.remarks = remarks; }

    @Override
    public String toString() {
        return "SecurityCheck{checkId='" + checkId + "', passenger="
               + (passenger != null ? passenger.getFullName() : "N/A")
               + ", status='" + status + "', remarks='" + remarks + "'}";
    }
}
