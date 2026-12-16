package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;
import java.util.Scanner;

public class Progression {
    private static final String DESCRIPTION = "What number is missing in the progression?";
    private static final String HIDDEN = "..";
    private static final int MIN_LENGTH = 5;
    private static final int MAX_LENGTH = 10;
    private static final int MAX_START = 20;
    private static final int MAX_STEP = 10;
    private static final Random RANDOM = new Random();

    private Progression() {}

    public static void play(Scanner scanner) {
        String[][] rounds = new String[Engine.ROUNDS_COUNT][Engine.PAIR_SIZE];

        for (int i = 0; i < Engine.ROUNDS_COUNT; i++) {
            int length = MIN_LENGTH + RANDOM.nextInt(MAX_LENGTH - MIN_LENGTH + 1);
            int start = RANDOM.nextInt(MAX_START) + 1;
            int step = RANDOM.nextInt(MAX_STEP) + 1;
            int hiddenIndex = RANDOM.nextInt(1, length);

            String[] progression = generateProgression(length, start, step);
            String correctAnswer = progression[hiddenIndex];
            progression[hiddenIndex] = HIDDEN;
            String question = String.join(" ", progression);
            rounds[i][Engine.QUESTION_INDEX] = question;
            rounds[i][Engine.ANSWER_INDEX] = correctAnswer;
        }

        Engine.run(scanner, DESCRIPTION, rounds);
    }

    private static String[] generateProgression(int length, int start, int step) {
        String[] progression = new String[length];
        for (int i = 0; i < length; i++) {
            progression[i] = String.valueOf(start + i * step);
        }
        return progression;
    }
}
