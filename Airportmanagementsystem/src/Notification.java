import java.time.LocalDateTime;

/**
 * Represents a system notification sent to a recipient.
 */
public class Notification {

    private String notificationId;
    private String message;
    private String recipient;
    private LocalDateTime date;

    public Notification() {
        this.notificationId = "UNKNOWN";
        this.message        = "";
        this.recipient      = "UNKNOWN";
        this.date           = LocalDateTime.now();
    }

    public Notification(String notificationId, String message, String recipient) {
        this.notificationId = notificationId;
        this.message        = message;
        this.recipient      = recipient;
        this.date           = LocalDateTime.now();
    }

    public String getNotificationId() { return notificationId; }
    public String getMessage()        { return message; }
    public String getRecipient()      { return recipient; }
    public LocalDateTime getDate()    { return date; }

    public void setNotificationId(String id)   { this.notificationId = id; }
    public void setMessage(String message)     { this.message = message; }
    public void setRecipient(String recipient) { this.recipient = recipient; }
    public void setDate(LocalDateTime date)    { this.date = date; }

    public void send() {
        System.out.println("[NOTIFICATION → " + recipient + "] " + message + " (" + date + ")");
    }

    @Override
    public String toString() {
        return "Notification{id='" + notificationId + "', recipient='" + recipient
               + "', message='" + message + "', date=" + date + "}";
    }
}
