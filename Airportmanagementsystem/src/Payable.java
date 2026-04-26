/**
 * Interface for entities that handle payments.
 */
public interface Payable {
    boolean processPayment(Payment payment);
    double calculateAmount(String serviceType, int quantity);
    String generateReceipt(Payment payment);
}
