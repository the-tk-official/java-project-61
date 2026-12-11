package hexlet.code.games;

import java.util.Random;

public class Gcd implements Game {
    private static final String DESCRIPTION = "Find the greatest common divisor of given numbers.";
    private static final int MAX_NUMBER = 100;
    private static final Random RANDOM = new Random();

    @Override
    public String getDescription() {
        return DESCRIPTION;
    }

    @Override
    public Round generateRound() {
        int firstNumber = RANDOM.nextInt(MAX_NUMBER) + 1;
        int secondNumber = RANDOM.nextInt(MAX_NUMBER) + 1;
        String question = firstNumber + " " + secondNumber;
        int correctAnswer = findGcd(firstNumber, secondNumber);
        return new Round(question, String.valueOf(correctAnswer));
    }

    private static int findGcd(int a, int b) {
        return a % b == 0 ? b : findGcd(b, a % b);
    }
}
