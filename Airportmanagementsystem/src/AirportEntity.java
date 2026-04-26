import java.time.LocalDate;

/**
 * Abstract base class for all airport entities.
 * Demonstrates: Abstraction, Encapsulation
 */
public abstract class AirportEntity {

    // Private attributes (Encapsulation)
    private String entityId;
    private String name;
    private String status;
    private LocalDate createdDate;
    private LocalDate lastUpdated;

    // Default constructor
    public AirportEntity() {
        this.entityId = "UNKNOWN";
        this.name = "UNKNOWN";
        this.status = "INACTIVE";
        this.createdDate = LocalDate.now();
        this.lastUpdated = LocalDate.now();
    }

    // Parameterized constructor
    public AirportEntity(String entityId, String name, String status) {
        this.entityId = entityId;
        this.name = name;
        this.status = status;
        this.createdDate = LocalDate.now();
        this.lastUpdated = LocalDate.now();
    }

    // Getters
    public String getEntityId()     { return entityId; }
    public String getName()         { return name; }
    public String getStatus()       { return status; }
    public LocalDate getCreatedDate()  { return createdDate; }
    public LocalDate getLastUpdated()  { return lastUpdated; }

    // Setters
    public void setEntityId(String entityId)   { this.entityId = entityId; }
    public void setName(String name)           { this.name = name; }
    public void setStatus(String status)       { this.status = status; this.lastUpdated = LocalDate.now(); }
    public void setCreatedDate(LocalDate d)    { this.createdDate = d; }
    public void setLastUpdated(LocalDate d)    { this.lastUpdated = d; }

    // Abstract methods (at least 10)
    public abstract boolean validateEntity();
    public abstract void activateEntity();
    public abstract void deactivateEntity();
    public abstract void updateDetails(String field, String value);
    public abstract String generateReport();
    public abstract void logActivity(String activity);
    public abstract String checkStatus();
    public abstract void archiveEntity();
    public abstract void restoreEntity();
    public abstract void displaySummary();

    @Override
    public String toString() {
        return "AirportEntity{" +
                "entityId='" + entityId + '\'' +
                ", name='" + name + '\'' +
                ", status='" + status + '\'' +
                ", createdDate=" + createdDate +
                ", lastUpdated=" + lastUpdated +
                '}';
    }
}
