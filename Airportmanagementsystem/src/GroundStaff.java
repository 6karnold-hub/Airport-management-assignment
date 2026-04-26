/**
 * GroundStaff subclass of Staff.
 */
public class GroundStaff extends Staff {

    private String department;

    public GroundStaff() {
        super();
        this.department = "UNKNOWN";
    }

    public GroundStaff(String staffId, String name, double salary, String department) {
        super(staffId, name, "Ground Staff", salary);
        this.department = department;
    }

    public String getDepartment()              { return department; }
    public void setDepartment(String dept)     { this.department = dept; }

    @Override
    public String getStaffType() { return "Ground Staff [Dept: " + department + "]"; }

    @Override
    public String toString() {
        return "GroundStaff{department='" + department + "', " + super.toString() + "}";
    }
}
