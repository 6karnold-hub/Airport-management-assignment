/**
 * Represents an airport terminal.
 */
public class Terminal {

    private String terminalId;
    private String name;
    private int capacity;

    public Terminal() {
        this.terminalId = "UNKNOWN";
        this.name       = "UNKNOWN";
        this.capacity   = 0;
    }

    public Terminal(String terminalId, String name, int capacity) {
        this.terminalId = terminalId;
        this.name       = name;
        this.capacity   = capacity;
    }

    public String getTerminalId()  { return terminalId; }
    public String getName()        { return name; }
    public int getCapacity()       { return capacity; }

    public void setTerminalId(String terminalId) { this.terminalId = terminalId; }
    public void setName(String name)             { this.name = name; }
    public void setCapacity(int capacity)        { this.capacity = capacity; }

    @Override
    public String toString() {
        return "Terminal{terminalId='" + terminalId + "', name='" + name
               + "', capacity=" + capacity + "}";
    }
}
