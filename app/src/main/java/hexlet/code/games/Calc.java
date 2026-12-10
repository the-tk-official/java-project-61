package hexlet.code.games;

import java.util.Random;

public class Calc implements Game {
    private static final String DESCRIPTION = "What is the result of the expression?";
    private static final int MAX_NUMBER = 20;
    private static final String[] OPERATORS = {"+", "-", "*"};
    private static final Random RANDOM = new Random();

    @Override
    public String getDescription() {
        return DESCRIPTION;
    }

    @Override
    public Round generateRound() {
        int firstOperand = RANDOM.nextInt(MAX_NUMBER) + 1;
        int secondOperand = RANDOM.nextInt(MAX_NUMBER) + 1;
        String operator = OPERATORS[RANDOM.nextInt(OPERATORS.length)];
        String question = firstOperand + " " + operator + " " + secondOperand;
        int correctAnswer = calculate(firstOperand, secondOperand, operator);
        return new Round(question, String.valueOf(correctAnswer));
    }

    private static int calculate(int firstOperand, int secondOperand, String operator) {
        return switch (operator) {
            case "+" -> firstOperand + secondOperand;
            case "-" -> firstOperand - secondOperand;
            case "*" -> firstOperand * secondOperand;
            default -> throw new IllegalArgumentException("Unknown operator: " + operator);
        };
    }
}
