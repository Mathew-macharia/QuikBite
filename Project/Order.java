import java.util.*;
class Order {
    private String orderId;
    private Student student;
    private Cafeteria cafeteria;
    private List<MenuItem> items;
    private boolean isTakeaway;
    private double totalPrice;
    private static final double takeOut = 5;

    public Order(String orderId, Student student, Cafeteria cafeteria, List<MenuItem> items, boolean isTakeaway) {
        this.orderId = orderId;
        this.student = student;
        this.cafeteria = cafeteria;
        this.items = new ArrayList<>(items);
        this.isTakeaway = isTakeaway;
        this.totalPrice = calculateTotal();
    }

    public String getOrderId() {
        return orderId;
    }
    public Student getStudent() {
        return student;
    }

    public Cafeteria getCafeteria(){
        return cafeteria;

    }

    public List<MenuItem> getItems() {
        return items;
    }

    
    public double calculateTotal() {
        double itemTotal = items.stream().mapToDouble(MenuItem::getPrice).sum();
        return isTakeaway ? itemTotal + takeOut : itemTotal;

    }
    

    public void addItem(MenuItem item) {
        items.add(item);
        totalPrice = calculateTotal();
    }

    public void removeItem(MenuItem item) {
        items.remove(item);
        totalPrice = calculateTotal();
    }

    
}
