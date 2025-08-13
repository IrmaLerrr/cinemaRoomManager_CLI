package cinema;

import java.util.InputMismatchException;
import java.util.Scanner;

public class InputHandler {
    final Scanner scanner;

    public InputHandler(Scanner scanner) {
        this.scanner = scanner;
    }

    public int userInput(String message, int min, int max){
        System.out.println(message);
        int num;
        while (true) {
            try {
                num = scanner.nextInt();
                if (max < num || num < min) throw new InputMismatchException();
                return num;
            } catch (InputMismatchException ex) {
                scanner.nextLine();
                System.out.println("Error: Incorrect input. Enter a number from " + min + " to " + max);
            }
        }
    }
}
