public interface OrderProcessor {
    void processOrder(Order order);
    void printReceipt(Order order);
}
