public class Product {
    private String name;
    private String description;
    private double price;
    private Store store;

    public Product(String name, String description, double price, Store store) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.store = store;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public Store getStore() { return store; }

    @Override
    public String toString() {
        return name + " (" + description + ") - $" + price + " [" + store.getName() + "]";
    }
}
