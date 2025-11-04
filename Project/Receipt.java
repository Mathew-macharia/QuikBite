public class Receipt {
    private String receiptId;
    private Order order;
    private boolean isPickedUp;

    public Receipt(String receiptId, Order order) {
        this.receiptId = receiptId;
        this.order = order;
        this.isPickedUp = false;
    }

    public void markPickedUp() {
        isPickedUp = true;
    }

    public void printReceiptDetails() {
        System.out.println("Your Ordered From: " + order.getCafeteria().getCafeteriaName());
        System.out.println("Receipt ID: " + receiptId);
        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Items: ");
        order.getItems().forEach(item -> System.out.println(item.getName() + " - GHC " + item.getPrice()));
        System.out.println("Total Price: GHC " + order.calculateTotal());
        System.out.println("Picked Up: " + (isPickedUp ? "Yes" : "No"));
    }
}
