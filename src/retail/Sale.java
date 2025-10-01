package retail;

public class Sale extends Transaction {
    public void addItem(SaleItem item) {
        items.add(item);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Sale Bill #" + id + "\n");
        for (TransactionItem i : items) {
            sb.append("  ").append(i).append("\n");
        }
        sb.append(String.format("Subtotal: %.2f | Tax: %.2f | Total: %.2f\n",
                getSubtotal(), getTax(), getTotal()));
        return sb.toString();
    }
}
