public class Called {
    private int number;
    private String description;

    public Called(int number, String description) {
        this.number = number;
        this.description = description;
    }

    @Override
    public String toString() {
        return "Ticket: " + number + " - Description: " + description;
    }
}