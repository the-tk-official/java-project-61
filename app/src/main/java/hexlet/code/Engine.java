package hexlet.code;

import hexlet.code.games.Game;
import hexlet.code.games.Round;
import java.util.Scanner;

public class Engine {
    private static final int ROUNDS_COUNT = 3;

    private Engine() {}

    public static void run(Scanner scanner, Game game) {
        System.out.println("Welcome to the Brain Games!");
        System.out.print("May I have your name? ");
        String name = scanner.nextLine();
        System.out.println("Hello, " + name + "!");
        System.out.println(game.getDescription());

        for (int i = 0; i < ROUNDS_COUNT; i++) {
            Round round = game.generateRound();
            System.out.println("Question: " + round.question());
            System.out.print("Your answer: ");
            String answer = scanner.nextLine();

            String correctAnswer = round.correctAnswer();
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
}
