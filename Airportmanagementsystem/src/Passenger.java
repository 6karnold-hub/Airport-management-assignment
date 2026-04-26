/**
 * Represents an airport passenger.
 * Demonstrates: Encapsulation
 */
public class Passenger {

    private String passengerId;
    private String fullName;
    private String passportNumber;
    private String nationality;
    private String phoneNumber;

    // Default constructor
    public Passenger() {
        this.passengerId   = "UNKNOWN";
        this.fullName      = "UNKNOWN";
        this.passportNumber = "UNKNOWN";
        this.nationality   = "UNKNOWN";
        this.phoneNumber   = "UNKNOWN";
    }

    // Parameterized constructor
    public Passenger(String passengerId, String fullName, String passportNumber,
                     String nationality, String phoneNumber) {
        this.passengerId    = passengerId;
        this.fullName       = fullName;
        this.passportNumber = passportNumber;
        this.nationality    = nationality;
        this.phoneNumber    = phoneNumber;
    }

    // Getters
    public String getPassengerId()     { return passengerId; }
    public String getFullName()        { return fullName; }
    public String getPassportNumber()  { return passportNumber; }
    public String getNationality()     { return nationality; }
    public String getPhoneNumber()     { return phoneNumber; }

    // Setters
    public void setPassengerId(String passengerId)       { this.passengerId = passengerId; }
    public void setFullName(String fullName)             { this.fullName = fullName; }
    public void setPassportNumber(String passportNumber) { this.passportNumber = passportNumber; }
    public void setNationality(String nationality)       { this.nationality = nationality; }
    public void setPhoneNumber(String phoneNumber)       { this.phoneNumber = phoneNumber; }

    @Override
    public String toString() {
        return "Passenger{" +
               "passengerId='" + passengerId + '\'' +
               ", fullName='" + fullName + '\'' +
               ", passportNumber='" + passportNumber + '\'' +
               ", nationality='" + nationality + '\'' +
               ", phoneNumber='" + phoneNumber + '\'' +
               '}';
    }
}
