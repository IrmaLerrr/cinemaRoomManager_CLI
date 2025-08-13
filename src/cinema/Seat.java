package cinema;

public class Seat {
    private final int cost;
    private boolean isBooked = false;

    public int getCost() {
        return cost;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public Seat(int cost) {
        this.cost = cost;
    }

    public void setBooked(boolean booked) {
        isBooked = booked;
    }
}
