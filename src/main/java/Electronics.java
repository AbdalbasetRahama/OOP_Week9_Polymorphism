public class Electronics extends Product{
    private int warranyMonths;

    public Electronics(String name, double price, int warranyMonths) {
        super(name, price);
        this.warranyMonths = warranyMonths;
    }

    public int getWarranyMonths() {
        return warranyMonths;
    }

    @Override
    public String toString() {
        return super.toString() + " Warranty months: " + warranyMonths;
    }

    @Override
    public double calculatePrice() {
        return super.getPrice() * 0.95;
    }
}
