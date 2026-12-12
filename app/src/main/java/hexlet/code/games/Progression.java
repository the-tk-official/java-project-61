package hexlet.code.games;

import java.util.Random;
import java.util.StringJoiner;

public class Progression implements Game {
    private static final String DESCRIPTION = "What number is missing in the progression?";
    private static final int MIN_LENGTH = 5;
    private static final int MAX_LENGTH = 10;
    private static final int MAX_START = 20;
    private static final int MAX_STEP = 10;
    private static final Random RANDOM = new Random();

    @Override
    public String getDescription() {
        return DESCRIPTION;
    }

    @Override
    public Round generateRound() {
        int length = MIN_LENGTH + RANDOM.nextInt(MAX_LENGTH - MIN_LENGTH + 1);
        int start = RANDOM.nextInt(MAX_START) + 1;
        int step = RANDOM.nextInt(MAX_STEP) + 1;
        int hiddenIndex = RANDOM.nextInt(1, length);

        int[] progression = generateProgression(length, start, step);
        String correctAnswer = String.valueOf(progression[hiddenIndex]);

        StringJoiner question = new StringJoiner(" ");
        for (int i = 0; i < length; i++) {
            question.add(i == hiddenIndex ? ".." : String.valueOf(progression[i]));
        }

        return new Round(question.toString(), correctAnswer);
    }

    private static int[] generateProgression(int length, int start, int step) {
        int[] progression = new int[length];
        progression[0] = start;
        for (int i = 1; i < length; i++) {
            progression[i] = start + i * step;
        }
        return progression;
    }
}
