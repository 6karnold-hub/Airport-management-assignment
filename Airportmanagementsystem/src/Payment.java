/**
 * Represents a payment transaction.
 */
public class Payment {

    private String paymentId;
    private double amount;
    private String paymentMethod; // CASH / CARD / ONLINE
    private String paymentStatus; // PENDING / COMPLETED / FAILED / REFUNDED

    public Payment() {
        this.paymentId     = "UNKNOWN";
        this.amount        = 0.0;
        this.paymentMethod = "CASH";
        this.paymentStatus = "PENDING";
    }

    public Payment(String paymentId, double amount, String paymentMethod) {
        this.paymentId     = paymentId;
        this.amount        = amount;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = "PENDING";
    }

    public String getPaymentId()     { return paymentId; }
    public double getAmount()        { return amount; }
    public String getPaymentMethod() { return paymentMethod; }
    public String getPaymentStatus() { return paymentStatus; }

    public void setPaymentId(String paymentId)         { this.paymentId = paymentId; }
    public void setAmount(double amount)               { this.amount = amount; }
    public void setPaymentMethod(String method)        { this.paymentMethod = method; }
    public void setPaymentStatus(String status)        { this.paymentStatus = status; }

    @Override
    public String toString() {
        return "Payment{paymentId='" + paymentId + "', amount=$" + amount
               + ", method='" + paymentMethod + "', status='" + paymentStatus + "'}";
    }
}
