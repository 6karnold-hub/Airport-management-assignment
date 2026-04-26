/**
 * Base class for all airport staff.
 * Demonstrates: Inheritance base
 */
public class Staff {

    private String staffId;
    private String name;
    private String role;
    private double salary;

    // Default constructor
    public Staff() {
        this.staffId = "UNKNOWN";
        this.name    = "UNKNOWN";
        this.role    = "UNKNOWN";
        this.salary  = 0.0;
    }

    // Parameterized constructor
    public Staff(String staffId, String name, String role, double salary) {
        this.staffId = staffId;
        this.name    = name;
        this.role    = role;
        this.salary  = salary;
    }

    // Getters
    public String getStaffId()  { return staffId; }
    public String getName()     { return name; }
    public String getRole()     { return role; }
    public double getSalary()   { return salary; }

    // Setters
    public void setStaffId(String staffId) { this.staffId = staffId; }
    public void setName(String name)       { this.name = name; }
    public void setRole(String role)       { this.role = role; }
    public void setSalary(double salary)   { this.salary = salary; }

    public String getStaffType() { return "General Staff"; }

    @Override
    public String toString() {
        return "Staff{staffId='" + staffId + "', name='" + name
               + "', role='" + role + "', salary=" + salary + "}";
    }
}
