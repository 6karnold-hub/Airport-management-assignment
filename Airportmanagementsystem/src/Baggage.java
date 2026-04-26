/**
 * Represents passenger baggage.
 */
public class Baggage {

    private String baggageId;
    private double weight; // in kg
    private Passenger owner;
    private String status; // CHECKED_IN / IN_TRANSIT / DELIVERED / LOST

    public Baggage() {
        this.baggageId = "UNKNOWN";
        this.weight    = 0.0;
        this.status    = "CHECKED_IN";
    }

    public Baggage(String baggageId, double weight, Passenger owner, String status) {
        this.baggageId = baggageId;
        this.weight    = weight;
        this.owner     = owner;
        this.status    = status;
    }

    public String getBaggageId()    { return baggageId; }
    public double getWeight()       { return weight; }
    public Passenger getOwner()     { return owner; }
    public String getStatus()       { return status; }

    public void setBaggageId(String baggageId) { this.baggageId = baggageId; }
    public void setWeight(double weight)       { this.weight = weight; }
    public void setOwner(Passenger owner)      { this.owner = owner; }
    public void setStatus(String status)       { this.status = status; }

    @Override
    public String toString() {
        return "Baggage{baggageId='" + baggageId + "', weight=" + weight + " kg"
               + ", owner=" + (owner != null ? owner.getFullName() : "N/A")
               + ", status='" + status + "'}";
    }
}
