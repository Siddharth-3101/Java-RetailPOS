package retail;
import java.util.*;

public class RetailPOS {
    private Scanner sc = new Scanner(System.in);
    private List<Product> products = new ArrayList<>();
    private List<Supplier> suppliers = new ArrayList<>();
    private List<PurchaseOrder> purchaseOrders = new ArrayList<>();
    private List<Sale> sales = new ArrayList<>();

    public static void main(String[] args) {
        new RetailPOS().run();
    }

    private void run() {
        int choice;
        do {
            printMenu();
            choice = readInt("Enter choice: ");
            switch (choice) {
                case 1 -> addProduct();
                case 2 -> addSupplier();
                case 3 -> createPurchaseOrder();
                case 4 -> receivePurchase();
                case 5 -> makeSale();
                case 6 -> displayInventory();
                case 7 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice");
            }
        } while (choice != 7);
    }

    private void printMenu() {
        System.out.println("\n--- Retail POS Menu ---");
        System.out.println("1. Add Product");
        System.out.println("2. Add Supplier");
        System.out.println("3. Create Purchase Order");
        System.out.println("4. Receive Purchase");
        System.out.println("5. Make Sale");
        System.out.println("6. Display Inventory");
        System.out.println("7. Exit");
    }

    private void addProduct() {
        System.out.print("Enter product name: ");
        String name = sc.nextLine();
        double price = readDouble("Enter price: ");
        int stock = readInt("Enter initial stock: ");
        System.out.println("Select tax category: 1.NONE 2.LOW 3.STANDARD 4.HIGH");
        int tc = readInt("Choice: ");
        TaxCategory tax = switch (tc) {
            case 2 -> TaxCategory.LOW;
            case 3 -> TaxCategory.STANDARD;
            case 4 -> TaxCategory.HIGH;
            default -> TaxCategory.NONE;
        };
        products.add(new Product(name, price, stock, tax));
        System.out.println("Product added.");
    }

    private void addSupplier() {
        System.out.print("Enter supplier name: ");
        String name = sc.nextLine();
        suppliers.add(new Supplier(name));
        System.out.println("Supplier added.");
    }

    private void createPurchaseOrder() {
        if (suppliers.isEmpty() || products.isEmpty()) {
            System.out.println("Need suppliers and products first.");
            return;
        }
        listSuppliers();
        int sid = readInt("Enter supplier ID: ");
        Supplier supplier = suppliers.stream()
                .filter(s -> s.getId() == sid).findFirst().orElse(null);
        if (supplier == null) {
            System.out.println("Invalid supplier.");
            return;
        }
        PurchaseOrder po = new PurchaseOrder(supplier);
        while (true) {
            listProducts();
            int pid = readInt("Enter product ID (0 to finish): ");
            if (pid == 0) break;
            Product p = products.stream()
                    .filter(pr -> pr.getId() == pid).findFirst().orElse(null);
            if (p == null) { System.out.println("Invalid product."); continue; }
            int qty = readInt("Enter quantity: ");
            double cost = readDouble("Enter unit cost: ");
            po.addItem(new PurchaseOrderItem(p, qty, cost));
        }
        purchaseOrders.add(po);
        System.out.println("Purchase Order created:\n" + po);
    }

    private void receivePurchase() {
        listPurchaseOrders();
        int id = readInt("Enter PO ID to receive: ");
        PurchaseOrder po = purchaseOrders.stream()
                .filter(p -> p.getId() == id).findFirst().orElse(null);
        if (po != null) {
            po.receive();
            System.out.println("PO received:\n" + po);
        } else System.out.println("Invalid PO ID.");
    }

    private void makeSale() {
        if (products.isEmpty()) { System.out.println("No products available."); return; }
        Sale sale = new Sale();
        while (true) {
            listProducts();
            int pid = readInt("Enter product ID (0 to finish): ");
            if (pid == 0) break;
            Product p = products.stream()
                    .filter(pr -> pr.getId() == pid).findFirst().orElse(null);
            if (p == null) { System.out.println("Invalid product."); continue; }
            int qty = readInt("Enter quantity: ");
            if (qty > p.getStock()) {
                System.out.println("Insufficient stock.");
                continue;
            }
            double disc = readDouble("Enter discount percent (0 if none): ") / 100.0;
            SaleItem si = new SaleItem(p, qty, p.getPrice(), disc);
            sale.addItem(si);
            p.adjustStock(-qty);
        }
        sales.add(sale);
        System.out.println("Sale completed:\n" + sale);
    }

    private void displayInventory() {
        System.out.println("\n--- Inventory ---");
        for (Product p : products) {
            System.out.println(p);
        }
    }

    private void listProducts() {
        System.out.println("\nProducts:");
        for (Product p : products) System.out.println(p);
    }

    private void listSuppliers() {
        System.out.println("\nSuppliers:");
        for (Supplier s : suppliers) System.out.println(s);
    }

    private void listPurchaseOrders() {
        System.out.println("\nPurchase Orders:");
        for (PurchaseOrder po : purchaseOrders) {
            System.out.println("#" + po.getId() + " - " + po.getSupplier() +
                    " (" + (po.isReceived() ? "RECEIVED" : "PENDING") + ")");
        }
    }

    private int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid number.");
            }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid number.");
            }
        }
    }
}
