/**
 * Pilot subclass of Staff.
 */
public class Pilot extends Staff {

    private double flightHours;

    public Pilot() {
        super();
        this.flightHours = 0.0;
    }

    public Pilot(String staffId, String name, double salary, double flightHours) {
        super(staffId, name, "Pilot", salary);
        this.flightHours = flightHours;
    }

    public double getFlightHours()              { return flightHours; }
    public void setFlightHours(double hours)    { this.flightHours = hours; }

    @Override
    public String getStaffType() { return "Pilot [Flight Hours: " + flightHours + "]"; }

    @Override
    public String toString() {
        return "Pilot{flightHours=" + flightHours + ", " + super.toString() + "}";
    }
}
