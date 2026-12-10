package hexlet.code;

import hexlet.code.games.Even;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Please enter the game number and press Enter.");
            System.out.println("1 - Greet");
            System.out.println("2 - Even");
            System.out.println("0 - Exit");
            System.out.print("Your choice: ");
            String choice = scanner.nextLine();
            System.out.println();

            switch (choice) {
                case "1" -> Cli.greet(scanner);
                case "2" -> Engine.run(scanner, new Even());
                default -> {
                    // 0 or any other input will exit the program
                }
            }
        }
    }
}
