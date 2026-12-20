package hexlet.code;

import java.util.Scanner;

public class Cli {

    private Cli() {}

    public static void greet() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Welcome to the Brain Games!");
            System.out.print("May I have your name? ");
            String name = scanner.nextLine();
            System.out.println("Hello, " + name + "!");
        }
    }
}
