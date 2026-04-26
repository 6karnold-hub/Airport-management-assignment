/**
 * Represents a gate within a terminal.
 */
public class Gate {

    private String gateId;
    private Terminal terminal;
    private String status; // OPEN / CLOSED / BOARDING

    public Gate() {
        this.gateId   = "UNKNOWN";
        this.status   = "CLOSED";
    }

    public Gate(String gateId, Terminal terminal, String status) {
        this.gateId   = gateId;
        this.terminal = terminal;
        this.status   = status;
    }

    public String getGateId()       { return gateId; }
    public Terminal getTerminal()   { return terminal; }
    public String getStatus()       { return status; }

    public void setGateId(String gateId)       { this.gateId = gateId; }
    public void setTerminal(Terminal terminal) { this.terminal = terminal; }
    public void setStatus(String status)       { this.status = status; }

    @Override
    public String toString() {
        return "Gate{gateId='" + gateId + "', terminal="
               + (terminal != null ? terminal.getName() : "N/A")
               + ", status='" + status + "'}";
    }
}
