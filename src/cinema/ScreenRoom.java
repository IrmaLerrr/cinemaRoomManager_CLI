package cinema;

public class ScreenRoom {
    private static final int MIN_COST = 8;
    private static final int MAX_COST = 10;
    private final int rows;
    private final int seats;
    private final Seat[][] room;
    private final Statistics statistics;

    public ScreenRoom(int rows, int seats) {
        this.rows = rows;
        this.seats = seats;
        this.room = new Seat[rows][seats];
        if (rows * seats <= 60) {
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < room[i].length; j++) {
                    room[i][j] = new Seat(MAX_COST);
                }
            }
        } else {
            for (int i = 0; i < rows / 2; i++) {
                for (int j = 0; j < room[i].length; j++) {
                    room[i][j] = new Seat(MAX_COST);
                }
            }
            for (int i = rows / 2; i < rows; i++) {
                for (int j = 0; j < room[i].length; j++) {
                    room[i][j] = new Seat(MIN_COST);
                }
            }
        }
        this.statistics = new Statistics(rows * seats, getTotalCost());
    }

    public void printScreenRoom() {
        System.out.println("Cinema:");
        System.out.print(" ");
        for (int j = 0; j < room[0].length; j++) {
            System.out.print(" " + (j + 1));
        }
        System.out.println();
        for (int i = 0; i < room.length; i++) {
            System.out.print(i + 1);
            for (int j = 0; j < room[i].length; j++) {
                System.out.print(j > 8 ? "  " : " ");
                System.out.print(room[i][j].isBooked() ? "B" : "S");
            }
            System.out.println();
        }
        System.out.println();
    }

    public Seat getSeat(int row, int seat) {
        return room[row][seat];
    }

    public int getTotalCost() {
        int totalCost;
        if (rows * seats <= 60) {
            totalCost = rows * seats * MAX_COST;
        } else {
            totalCost = (rows / 2 + rows % 2) * seats * MIN_COST +
                    rows / 2 * seats * MAX_COST;
        }
        return totalCost;
    }

    public void bookSeat(InputHandler handler) {
        while (true) {
            int row = handler.userInput("Enter a row number:", 1, rows);
            int seat = handler.userInput("Enter a seat number in that row:", 1, seats);
            Seat place = getSeat(row - 1, seat - 1);
            if (place.isBooked()) System.out.println("That ticket has already been purchased!");
            else {
                place.setBooked(true);
                statistics.update(place.getCost());
                System.out.println("Ticket price: $" + place.getCost());
                System.out.println();
                break;
            }
            System.out.println();
        }
    }

    public void getStatistic() {
        System.out.println(statistics);
        System.out.println();
    }
}
