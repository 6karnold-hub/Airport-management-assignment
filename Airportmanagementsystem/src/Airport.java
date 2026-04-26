/**
 * Represents an airport.
 */
public class Airport {

    private String airportId;
    private String name;
    private String location;
    private int numberOfTerminals;

    public Airport() {
        this.airportId         = "UNKNOWN";
        this.name              = "UNKNOWN";
        this.location          = "UNKNOWN";
        this.numberOfTerminals = 0;
    }

    public Airport(String airportId, String name, String location, int numberOfTerminals) {
        this.airportId         = airportId;
        this.name              = name;
        this.location          = location;
        this.numberOfTerminals = numberOfTerminals;
    }

    public String getAirportId()         { return airportId; }
    public String getName()              { return name; }
    public String getLocation()          { return location; }
    public int getNumberOfTerminals()    { return numberOfTerminals; }

    public void setAirportId(String id)          { this.airportId = id; }
    public void setName(String name)             { this.name = name; }
    public void setLocation(String location)     { this.location = location; }
    public void setNumberOfTerminals(int n)      { this.numberOfTerminals = n; }

    @Override
    public String toString() {
        return "Airport{airportId='" + airportId + "', name='" + name
               + "', location='" + location + "', terminals=" + numberOfTerminals + "}";
    }
}
