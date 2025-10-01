package retail;

public abstract class TransactionItem {
    protected Product product;
    protected int quantity;
    protected double unitPrice;

    public TransactionItem(Product product, int quantity, double unitPrice) {
        this.product = product;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public double getUnitPrice() { return unitPrice; }

    public double getSubtotal() {
        return unitPrice * quantity;
    }

    public double getTaxAmount() {
        return getSubtotal() * product.getTaxCategory().rate();
    }
}
