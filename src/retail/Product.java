package retail;

public class Product {
    private static int counter = 1;
    private final int id;
    private String name;
    private double price;
    private int stock;
    private TaxCategory taxCategory;

    public Product(String name, double price, int stock, TaxCategory taxCategory) {
        this.id = counter++;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.taxCategory = taxCategory;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }
    public TaxCategory getTaxCategory() { return taxCategory; }

    public void setName(String name) { this.name = name; }
    public void setPrice(double price) { this.price = price; }
    public void setStock(int stock) { this.stock = stock; }
    public void adjustStock(int change) { this.stock += change; }

    @Override
    public String toString() {
        return String.format("[%d] %s | Price: %.2f | Stock: %d | Tax: %s",
                id, name, price, stock, taxCategory);
    }
}

