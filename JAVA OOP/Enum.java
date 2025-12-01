enum Enum {
    SMALL(8, 2.50),
    MEDIUM(12, 3.00),
    LARGE(16, 3.50),
    EXTRA_LARGE(20, 4.00);

    private final int ounces;
    private final double price;

    Enum(int ounces, double price) {
        this.ounces = ounces;
        this.price = price;
    }

    public int getOunces() {
        return ounces;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return name() + " (" + ounces + "oz) - $" + price;
    }
}