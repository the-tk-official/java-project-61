package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;
import java.util.Scanner;

public class Prime {
    private static final String DESCRIPTION =
            "Answer 'yes' if given number is prime. Otherwise answer 'no'.";
    private static final int MAX_NUMBER = 20;
    private static final Random RANDOM = new Random();

    private Prime() {}

    public static void play(Scanner scanner) {
        String[][] rounds = new String[Engine.ROUNDS_COUNT][Engine.PAIR_SIZE];

        for (int i = 0; i < Engine.ROUNDS_COUNT; i++) {
            int number = RANDOM.nextInt(MAX_NUMBER) + 1;
            String question = String.valueOf(number);
            String correctAnswer = isPrime(number) ? "yes" : "no";
            rounds[i][Engine.QUESTION_INDEX] = question;
            rounds[i][Engine.ANSWER_INDEX] = correctAnswer;
        }

        Engine.run(scanner, DESCRIPTION, rounds);
    }

    private static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }

        for (int i = 2; i <= number / 2; i++) {
            if (number % i == 0) {
                return false;
            }
        }

        return true;
    }
}
