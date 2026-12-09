package hexlet.code;

import java.util.Random;
import java.util.Scanner;

public class Even {
    private static final int ROUNDS_COUNT = 3;
    private static final int MAX_NUMBER = 20;
    private static final Random RANDOM = new Random();

    private Even() {}

    public static void play(Scanner scanner) {
        System.out.println("Welcome to the Brain Games!");
        System.out.print("May I have your name? ");
        String name = scanner.nextLine();
        System.out.println("Hello, " + name + "!");
        System.out.println("Answer 'yes' if the number is even, otherwise answer 'no'.");

        for (int round = 0; round < ROUNDS_COUNT; round++) {
            int number = RANDOM.nextInt(MAX_NUMBER) + 1;
            System.out.println("Question: " + number);
            System.out.print("Your answer: ");
            String answer = scanner.nextLine();

            String correctAnswer = isEven(number) ? "yes" : "no";
            if (!answer.equals(correctAnswer)) {
                System.out.println(
                        "'"
                                + answer
                                + "' is the wrong answer ;(."
                                + " The correct answer was '"
                                + correctAnswer
                                + "'.");
                System.out.println("Let's try again, " + name + "!");
                return;
            }
            System.out.println("Correct!");
        }
        System.out.println("Congratulations, " + name + "!");
    }

    private static boolean isEven(int number) {
        return number % 2 == 0;
    }
}
