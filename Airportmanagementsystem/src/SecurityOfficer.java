/**
 * SecurityOfficer subclass of Staff.
 */
public class SecurityOfficer extends Staff {

    private int securityLevel; // 1 = basic, 2 = intermediate, 3 = advanced

    public SecurityOfficer() {
        super();
        this.securityLevel = 1;
    }

    public SecurityOfficer(String staffId, String name, double salary, int securityLevel) {
        super(staffId, name, "Security Officer", salary);
        this.securityLevel = securityLevel;
    }

    public int getSecurityLevel()              { return securityLevel; }
    public void setSecurityLevel(int level)    { this.securityLevel = level; }

    @Override
    public String getStaffType() { return "Security Officer [Level: " + securityLevel + "]"; }

    @Override
    public String toString() {
        return "SecurityOfficer{securityLevel=" + securityLevel + ", " + super.toString() + "}";
    }
}
