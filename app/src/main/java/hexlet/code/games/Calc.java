package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;
import java.util.Scanner;

public class Calc {
    private static final String DESCRIPTION = "What is the result of the expression?";
    private static final int MAX_NUMBER = 20;
    private static final char[] OPERATORS = {'+', '-', '*'};
    private static final Random RANDOM = new Random();

    private Calc() {}

    public static void play(Scanner scanner) {
        String[][] rounds = new String[Engine.ROUNDS_COUNT][Engine.PAIR_SIZE];

        for (int i = 0; i < Engine.ROUNDS_COUNT; i++) {
            int firstOperand = RANDOM.nextInt(MAX_NUMBER) + 1;
            int secondOperand = RANDOM.nextInt(MAX_NUMBER) + 1;
            char operator = OPERATORS[RANDOM.nextInt(OPERATORS.length)];
            String question = firstOperand + " " + operator + " " + secondOperand;
            int correctAnswer = calculate(firstOperand, operator, secondOperand);
            rounds[i][Engine.QUESTION_INDEX] = question;
            rounds[i][Engine.ANSWER_INDEX] = String.valueOf(correctAnswer);
        }

        Engine.run(scanner, DESCRIPTION, rounds);
    }

    private static int calculate(int firstOperand, char operator, int secondOperand) {
        return switch (operator) {
            case '+' -> firstOperand + secondOperand;
            case '-' -> firstOperand - secondOperand;
            case '*' -> firstOperand * secondOperand;
            default -> throw new IllegalArgumentException("Unknown operator: " + operator);
        };
    }
}
