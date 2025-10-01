package retail;

public class PurchaseOrder extends Transaction {
    private Supplier supplier;
    private boolean received;

    public PurchaseOrder(Supplier supplier) {
        super();
        this.supplier = supplier;
        this.received = false;
    }

    public Supplier getSupplier() { return supplier; }
    public boolean isReceived() { return received; }

    public void addItem(PurchaseOrderItem item) {
        items.add(item);
    }

    public void receive() {
        if (!received) {
            for (TransactionItem i : items) {
                i.getProduct().adjustStock(i.getQuantity());
            }
            received = true;
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Purchase Order #" + id + " from " + supplier + "\n");
        for (TransactionItem i : items) {
            sb.append("  ").append(i).append("\n");
        }
        sb.append(String.format("Subtotal: %.2f | Tax: %.2f | Total: %.2f\n",
                getSubtotal(), getTax(), getTotal()));
        sb.append(received ? "Status: RECEIVED" : "Status: PENDING");
        return sb.toString();
    }
}
