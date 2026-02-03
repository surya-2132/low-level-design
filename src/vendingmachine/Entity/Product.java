package vendingmachine.Entity;

public class Product {
    private final int id;
    private final double price;

    public Product(int id, double price) {
        this.id = id;
        this.price = price;
    }

    public int getId() { return id; }
    public double getPrice() { return price; }
}
