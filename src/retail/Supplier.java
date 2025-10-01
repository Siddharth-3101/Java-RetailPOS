package retail;

public class Supplier {
    private static int counter = 1;
    private final int id;
    private String name;

    public Supplier(String name) {
        this.id = counter++;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return String.format("[%d] %s", id, name);
    }
}

