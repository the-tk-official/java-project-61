package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;
import java.util.Scanner;

public class Gcd {
    private static final String DESCRIPTION = "Find the greatest common divisor of given numbers.";
    private static final int MAX_NUMBER = 100;
    private static final Random RANDOM = new Random();

    private Gcd() {}

    public static void play(Scanner scanner) {
        String[][] rounds = new String[Engine.ROUNDS_COUNT][Engine.PAIR_SIZE];

        for (int i = 0; i < Engine.ROUNDS_COUNT; i++) {
            int firstNumber = RANDOM.nextInt(MAX_NUMBER) + 1;
            int secondNumber = RANDOM.nextInt(MAX_NUMBER) + 1;
            String question = firstNumber + " " + secondNumber;
            int correctAnswer = findGcd(firstNumber, secondNumber);
            rounds[i][Engine.QUESTION_INDEX] = question;
            rounds[i][Engine.ANSWER_INDEX] = String.valueOf(correctAnswer);
        }

        Engine.run(scanner, DESCRIPTION, rounds);
    }

    private static int findGcd(int a, int b) {
        return a % b == 0 ? b : findGcd(b, a % b);
    }
}
