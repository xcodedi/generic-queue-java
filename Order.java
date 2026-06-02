public class Order {
    private int number;
    private double value;

    public Order(int number, double value) {
        this.number = number;
        this.value = value;
    }

    @Override
    public String toString() {
        return "Order: " + number + " - Value: $" + value;
    }
}