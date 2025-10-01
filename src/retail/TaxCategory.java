package retail;

public enum TaxCategory {
    NONE(0.0),
    LOW(0.05),
    STANDARD(0.18),
    HIGH(0.28);

    private final double rate;

    TaxCategory(double rate) {
        this.rate = rate;
    }

    public double rate() {
        return rate;
    }
}
