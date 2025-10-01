package retail;

public class SaleItem extends TransactionItem {
    private double discount; // 0–1 fraction

    public SaleItem(Product product, int quantity, double unitPrice, double discount) {
        super(product, quantity, unitPrice);
        this.discount = discount;
    }

    public double getDiscountAmount() {
        return unitPrice * quantity * discount;
    }

    @Override
    public double getSubtotal() {
        return super.getSubtotal() - getDiscountAmount();
    }

    @Override
    public double getTaxAmount() {
        return getSubtotal() * product.getTaxCategory().rate();
    }

    @Override
    public String toString() {
        return String.format("%s | Qty: %d | Price: %.2f | Disc: %.2f | Tax: %.2f",
                product.getName(), quantity, unitPrice, getDiscountAmount(), getTaxAmount());
    }
}
