public interface PaymentProcessor{
    boolean processPayment(Order order, double amount);
    void refundPayment(Order order);
}