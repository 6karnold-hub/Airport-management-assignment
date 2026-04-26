/**
 * MaintenanceStaff subclass of Staff.
 */
public class MaintenanceStaff extends Staff {

    private String specialization;

    public MaintenanceStaff() {
        super();
        this.specialization = "UNKNOWN";
    }

    public MaintenanceStaff(String staffId, String name, double salary, String specialization) {
        super(staffId, name, "Maintenance Staff", salary);
        this.specialization = specialization;
    }

    public String getSpecialization()              { return specialization; }
    public void setSpecialization(String spec)     { this.specialization = spec; }

    @Override
    public String getStaffType() { return "Maintenance Staff [Spec: " + specialization + "]"; }

    @Override
    public String toString() {
        return "MaintenanceStaff{specialization='" + specialization + "', " + super.toString() + "}";
    }
}
