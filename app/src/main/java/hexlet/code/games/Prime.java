package hexlet.code.games;

import java.util.Random;

public class Prime implements Game {
    private static final String DESCRIPTION =
            "Answer 'yes' if given number is prime. Otherwise answer 'no'.";
    private static final int MAX_NUMBER = 20;
    private static final Random RANDOM = new Random();

    @Override
    public String getDescription() {
        return DESCRIPTION;
    }

    @Override
    public Round generateRound() {
        int number = RANDOM.nextInt(MAX_NUMBER) + 1;
        String correctAnswer = isPrime(number) ? "yes" : "no";
        return new Round(String.valueOf(number), correctAnswer);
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
