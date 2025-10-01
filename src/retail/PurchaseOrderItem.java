package retail;

public class PurchaseOrderItem extends TransactionItem {
    public PurchaseOrderItem(Product product, int quantity, double unitCost) {
        super(product, quantity, unitCost);
    }

    @Override
    public String toString() {
        return String.format("%s | Qty: %d | Cost: %.2f | Tax: %.2f",
                product.getName(), quantity, unitPrice, getTaxAmount());
    }
}

