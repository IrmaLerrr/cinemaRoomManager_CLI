package cinema;

public class Statistics {
    private final int totalTickets;
    private final int totalIncome;
    private int purchasedTickets;
    private int currentIncome;
    private double percentage;

    public Statistics(int totalTickets, int totalIncome) {
        this.totalTickets = totalTickets;
        this.totalIncome = totalIncome;
    }

    public void update(int income) {
        purchasedTickets++;
        currentIncome += income;
        percentage = (double) purchasedTickets / (double) totalTickets;
    }

    @Override
    public String toString() {
        return String.format("""
                        Number of purchased tickets: %d
                        Percentage: %.2f%%
                        Current income: $%d
                        Total income: $%d""",
                purchasedTickets, percentage * 100, currentIncome, totalIncome);

    }
}
