class MenuItem {
    private String itemId;
    private String name;
    private double price;
    private boolean isDrinkAvailable;
    private boolean isTakeawayAvailable;

    public MenuItem(String itemId, String name, double price, boolean isDrinkAvailable, boolean isTakeawayAvailable) {
        this.itemId = itemId;
        this.name = name;
        this.price = price;
        this.isDrinkAvailable = isDrinkAvailable;
        this.isTakeawayAvailable = isTakeawayAvailable;
    }
    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
    public String getItemId() {
        return itemId;
    }
    public boolean getDrink() {
       return isDrinkAvailable ;
    }



    public boolean isTakeawayAvailable() {
        return isTakeawayAvailable;
    }

    public void displayItemDetails() {
        System.out.println("Item: " + name);
        System.out.println("Price: cides" + price);
        System.out.println("Available for takeaway: " + (isTakeawayAvailable ? "Yes" : "No"));
    }
}

