package hexlet.code.games;

import java.util.Random;

public class Even implements Game {
    private static final String DESCRIPTION =
            "Answer 'yes' if the number is even, otherwise answer 'no'.";
    private static final int MAX_NUMBER = 20;
    private static final Random RANDOM = new Random();

    @Override
    public String getDescription() {
        return DESCRIPTION;
    }

    @Override
    public Round generateRound() {
        int number = RANDOM.nextInt(MAX_NUMBER) + 1;
        String correctAnswer = isEven(number) ? "yes" : "no";
        return new Round(String.valueOf(number), correctAnswer);
    }

    private static boolean isEven(int number) {
        return number % 2 == 0;
    }
}
