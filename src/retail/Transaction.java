package retail;
import java.util.ArrayList;
import java.util.List;

public abstract class Transaction {
    protected static int counter = 1;
    protected final int id;
    protected List<TransactionItem> items;

    public Transaction() {
        this.id = counter++;
        this.items = new ArrayList<>();
    }

    public int getId() { return id; }
    public List<TransactionItem> getItems() { return items; }

    public double getSubtotal() {
        return items.stream().mapToDouble(TransactionItem::getSubtotal).sum();
    }

    public double getTax() {
        return items.stream().mapToDouble(TransactionItem::getTaxAmount).sum();
    }

    public double getTotal() {
        return getSubtotal() + getTax();
    }
}
