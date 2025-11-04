import java.io.*;
import java.util.*;

public class Cafeteria implements OrderProcessor {
    private Map<String, MenuItem> menu = new HashMap<>();
    private List<Order> orders = new ArrayList<>();
    private String cafeteriaName;

    public Cafeteria(String cafeteriaName) {
        this.cafeteriaName = cafeteriaName;
    }

    public String getCafeteriaName() {
        return cafeteriaName;
    }

    public Map<String, MenuItem> getMenu() {
        return menu;
    }

    public void addMenuItem(MenuItem item) {
        menu.put(item.getName(), item);
    }

    public boolean removeMenuItem(String name) {
        if (menu.containsKey(name)) {
            menu.remove(name);
            return true;
        }
        return false;
    }

    public void loadMenuFromCSV(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            br.readLine(); // Skip header
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                String itemId = parts[0];
                String name = parts[1];
                double price = Double.parseDouble(parts[2]);
                boolean isDrinkAvailable = Boolean.parseBoolean(parts[3]);
                boolean isTakeawayAvailable = Boolean.parseBoolean(parts[4]);

                MenuItem menuItem = new MenuItem(itemId, name, price, isDrinkAvailable, isTakeawayAvailable);
                addMenuItem(menuItem);
            }
            System.out.println("Menu loaded for " + cafeteriaName + " from " + filePath);
        } catch (IOException e) {
            System.err.println("Error reading CSV file: " + e.getMessage());
        }
    }

    public void saveMenuToCSV() {
        String filePath = cafeteriaName.toLowerCase().replace(" ", "-") + "-menu.txt";
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            bw.write("ItemID,Name,Price,IsDrinkAvailable,IsTakeawayAvailable");
            bw.newLine();

            for (MenuItem item : menu.values()) {
                bw.write(String.format("%s,%s,%.2f,%b,%b", 
                        item.getItemId(), 
                        item.getName(), 
                        item.getPrice(), 
                        item.getDrink(), 
                        item.isTakeawayAvailable()));
                bw.newLine();
            }
            System.out.println("Menu saved successfully for " + cafeteriaName + " to " + filePath);
        } catch (IOException e) {
            System.err.println("Error saving menu: " + e.getMessage());
        }
    }

    @Override
    public void processOrder(Order order) {
        orders.add(order);
        System.out.println("Order processed for: " + order.getStudent().getUsername());
    }

    @Override
    public void printReceipt(Order order) {
        System.out.println("Receipt for Order ID: " + order.getOrderId());
        order.getItems().forEach(item -> System.out.println(item.getName() + " - cedis" + item.getPrice()));
    }
}
