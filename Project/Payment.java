public class Payment implements PaymentProcessor {
    @Override
    public boolean processPayment(Order order, double amount) {
        if (amount >= order.calculateTotal()) {
            System.out.println("Payment successful for Order ID: " + order.getOrderId());
            return true;
        }
        System.out.println("Payment failed for Order ID: " + order.getOrderId());
        return false;
    }

    @Override
    public void refundPayment(Order order) {
        System.out.println("Payment refunded for Order ID: " + order.getOrderId());
    }
}
