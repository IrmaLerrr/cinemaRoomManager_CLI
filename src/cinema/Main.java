package cinema;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InputHandler handler = new InputHandler(new Scanner(System.in));
        int rows = handler.userInput("Enter the number of rows:", 1, Integer.MAX_VALUE);
        int seats = handler.userInput("Enter the number of seats in each row:", 1, Integer.MAX_VALUE);
        System.out.println();
        ScreenRoom screenRoom = new ScreenRoom(rows, seats);
        cinemaMenu(screenRoom, handler);
    }


    public static void cinemaMenu(ScreenRoom screenRoom, InputHandler handler) {
        String menu = """
                1. Show the seats
                2. Buy a ticket
                3. Statistics
                0. Exit""";
        int answer = Integer.MAX_VALUE;
        while (answer != 0) {
            answer = handler.userInput(menu, 0, 3);
            System.out.println();
            switch (answer) {
                case 1 -> screenRoom.printScreenRoom();
                case 2 -> screenRoom.bookSeat(handler);
                case 3 -> screenRoom.getStatistic();
            }
        }
    }

}




