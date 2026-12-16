package hexlet.code;

import hexlet.code.games.Calc;
import hexlet.code.games.Even;
import hexlet.code.games.Gcd;
import hexlet.code.games.Prime;
import hexlet.code.games.Progression;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Please enter the game number and press Enter.");
            System.out.println("1 - Greet");
            System.out.println("2 - Even");
            System.out.println("3 - Calc");
            System.out.println("4 - GCD");
            System.out.println("5 - Progression");
            System.out.println("6 - Prime");
            System.out.println("0 - Exit");
            System.out.print("Your choice: ");
            String choice = scanner.nextLine();
            System.out.println();

            switch (choice) {
                case "0" -> {
                    // 0 will exit the program
                }
                case "1" -> Cli.greet(scanner);
                case "2" -> Even.play(scanner);
                case "3" -> Calc.play(scanner);
                case "4" -> Gcd.play(scanner);
                case "5" -> Progression.play(scanner);
                case "6" -> Prime.play(scanner);
                default ->
                        throw new IllegalArgumentException("Unknown user choice: '" + choice + "'");
            }
        }
    }
}
