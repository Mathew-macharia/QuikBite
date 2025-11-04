import java.util.*;
public class CafeteriaSystem {
    public static void main(String[] args) {
        // Initialize cafeterias and load menus
        Cafeteria munchies = new Cafeteria("Munchies");
        Cafeteria bigBen = new Cafeteria("Big Ben");
        Cafeteria akorno = new Cafeteria("Akorno");

        munchies.loadMenuFromCSV("munchies-menu.txt");
        bigBen.loadMenuFromCSV("bigben-menu.txt");
        akorno.loadMenuFromCSV("akorno-menu.txt");

        // Simulated list of users (students and admins)
        List<User> users = Arrays.asList(
                new Student("16552027", "Ibrahim", "pass234", 100000.00),
                new Student("32232027", "Mathieu", "secure31", 5000000.00),
                new Student("32642027", "Ajack", "securepass11", 300000.00),
                new Student("32342027", "Deborah", "pass2231", 200000.00),
                new Admin("2553g", "Mahamadou", "adminpass21", "permit"),
                new Admin("25523g", "Bigshow", "adminpass22", "permit"),
                new Admin("1553g", "KobeOne", "adminpass23", "permit")

        );

        // Start the system
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Cafeteria System!");

        // User login
        User loggedInUser = authenticateUser(scanner, users);
        if (loggedInUser == null) {
            System.out.println("Invalid login credentials! Exiting...");
            return;
        }

        if (loggedInUser instanceof Student) {
            // Handle student actions
            handleStudentActions(scanner, munchies, bigBen, akorno, (Student) loggedInUser);
        } else if (loggedInUser instanceof Admin) {
            // Handle admin actions
            handleAdminActions(scanner, munchies, bigBen, akorno, (Admin) loggedInUser);
        }
    }

    // Handle student actions
    private static void handleStudentActions(Scanner scanner, Cafeteria munchies, Cafeteria bigBen, Cafeteria akorno, Student loggedInStudent) {
        System.out.println("Welcome, " + loggedInStudent.getUsername() + "!");
        System.out.println("Your current balance is: GHC " + loggedInStudent.getMealPlanBalance());

        List<Cafeteria> cafeterias = Arrays.asList(munchies, bigBen, akorno);
        Cafeteria selectedCafeteria = selectCafeteriaByName(cafeterias, scanner);
        if (selectedCafeteria == null) {
            System.out.println("Cafeteria not found! Exiting...");
            return;
        }

        // Display menu and take order
        Order order = createOrder(selectedCafeteria, scanner);

        if (order != null) {
            // Process payment
            double total = order.calculateTotal();

            if (loggedInStudent.getMealPlanBalance() >= total) {
                loggedInStudent.deductBalance(total);

                // Print receipt
                Receipt receipt = new Receipt(generateReceiptId(), order);
                receipt.printReceiptDetails();

                System.out.println("Order completed successfully!");
                System.out.println("Remaining balance: GHC " + loggedInStudent.getMealPlanBalance());
            } else {
                System.out.println("Insufficient balance. Please top up and try again.");
            }
        } else {
            System.out.println("No order placed.");
        }
    }

    // Handle admin actions
    private static void handleAdminActions(Scanner scanner, Cafeteria munchies, Cafeteria bigBen, Cafeteria akorno, Admin loggedInAdmin) {
        System.out.println("Welcome, Admin " + loggedInAdmin.getUsername() + "!");

        // Admin selects which cafeteria to manage
        List<Cafeteria> cafeterias = Arrays.asList(munchies, bigBen, akorno);
        Cafeteria selectedCafeteria = selectCafeteriaByName(cafeterias, scanner);

        if (selectedCafeteria == null) {
            System.out.println("Cafeteria not found! Exiting...");
            return;
        }

        // Admin menu options
        while (true) {
            System.out.println("\nAdmin Options for " + selectedCafeteria.getCafeteriaName() + ":");
            System.out.println("1. View Cafeteria Menu");
            System.out.println("2. Update Menu Items");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    // View selected cafeteria menu
                    System.out.println("\nMenu for " + selectedCafeteria.getCafeteriaName() + ":");
                    selectedCafeteria.getMenu().values().forEach(MenuItem::displayItemDetails);
                    break;

                case 2:
                    // Update menu
                    updateMenu(selectedCafeteria, scanner);
                    break;

                case 3:
                    // Exit admin menu
                    System.out.println("Exiting admin menu.");
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public static String generateReceiptId() {
        return String.format("%04d", new Random().nextInt(9000) + 1000);
    }

    private static Order createOrder(Cafeteria cafeteria, Scanner scanner) {
        List<MenuItem> orderItems = new ArrayList<>();
        System.out.println("Menu for " + cafeteria.getCafeteriaName() + ":");
        cafeteria.getMenu().values().forEach(MenuItem::displayItemDetails);

        while (true) {
            System.out.print("Enter the name of the item to add (or type 'done' to finish): ");
            String itemName = scanner.nextLine();

            if ("done".equalsIgnoreCase(itemName)) {
                break;
            }

            MenuItem item = cafeteria.getMenu().get(itemName);
            if (item != null) {
                orderItems.add(item);
                System.out.println(itemName + " added to order.");
            } else {
                System.out.println("Item not found on the menu.");
            }
        }

        if (orderItems.isEmpty()) {
            System.out.println("No items selected. Order canceled.");
            return null;
        }

        System.out.print("Is this order for takeaway? (yes/no): ");
        boolean isTakeaway = scanner.nextLine().equalsIgnoreCase("yes");

        System.out.println("*****************************************************");
        return new Order(UUID.randomUUID().toString().split("-")[0], null, cafeteria, orderItems, isTakeaway);
    }

    // Method to update the menu for the selected cafeteria
    public static void updateMenu(Cafeteria cafeteria, Scanner scanner) {
        System.out.println("Updating menu for " + cafeteria.getCafeteriaName());

        // Ask if the admin wants to add or remove items
        System.out.println("Do you want to add a new item or remove an existing one?");
        System.out.println("Enter 'add' to add an item or 'remove' to remove an item.");
        String action = scanner.nextLine();

        if ("add".equalsIgnoreCase(action)) {
            // Adding a new menu item
            System.out.print("Enter the item name: ");
            String name = scanner.nextLine();
            System.out.print("Enter the item price: ");
            double price = Double.parseDouble(scanner.nextLine());
            System.out.print("Is the item a drink? (true/false): ");
            boolean isDrink = Boolean.parseBoolean(scanner.nextLine());
            System.out.print("Is the item available for takeaway? (true/false): ");
            boolean isTakeaway = Boolean.parseBoolean(scanner.nextLine());

            // Generate the next available item ID based on the last item ID
            int nextItemId = cafeteria.getMenu().size() + 1; // Assuming ID is just the next number
            String itemId = String.valueOf(nextItemId);

            // Create a new MenuItem and add it to the cafeteria's menu
            MenuItem newItem = new MenuItem(itemId, name, price, isDrink, isTakeaway);
            cafeteria.addMenuItem(newItem);
            System.out.println("Item added: " + newItem.getName());

        } else if ("remove".equalsIgnoreCase(action)) {
            // Removing an existing menu item
            System.out.println("Current menu items:");
            cafeteria.getMenu().forEach((key, item) -> System.out.println(key + ": " + item.getName()));
            System.out.print("Enter the name of the item to remove: ");
            String itemName = scanner.nextLine();

            MenuItem itemToRemove = cafeteria.getMenu().get(itemName);
            if (itemToRemove != null) {
                cafeteria.getMenu().remove(itemName);
                System.out.println("Item removed: " + itemToRemove.getName());
            } else {
                System.out.println("Item not found.");
            }
        } else {
            System.out.println("Invalid choice.");
        }
    }

    // Method to select cafeteria by name
    private static Cafeteria selectCafeteriaByName(List<Cafeteria> cafeterias, Scanner scanner) {
        System.out.println("\nAvailable Cafeterias:");
        cafeterias.forEach(c -> System.out.println(c.getCafeteriaName()));

        System.out.print("Enter the name of the cafeteria: ");
        String name = scanner.nextLine();

        return cafeterias.stream()
                .filter(c -> c.getCafeteriaName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    // User authentication logic
    private static User authenticateUser(Scanner scanner, List<User> users) {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        return users.stream()
                .filter(u -> u.getUsername().equals(username) && u.getPassword().equals(password))
                .findFirst()
                .orElse(null);
    }
}
