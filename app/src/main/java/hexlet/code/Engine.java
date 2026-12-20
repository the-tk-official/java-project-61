package hexlet.code;

import java.util.Scanner;

public class Engine {
    public static final int ROUNDS_COUNT = 3;
    public static final int PAIR_SIZE = 2;
    public static final int QUESTION_INDEX = 0;
    public static final int ANSWER_INDEX = 1;

    private Engine() {}

    public static void run(String description, String[][] rounds) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Welcome to the Brain Games!");
            System.out.print("May I have your name? ");
            String name = scanner.nextLine();
            System.out.println("Hello, " + name + "!");
            System.out.println(description);

            for (String[] round : rounds) {
                String question = round[QUESTION_INDEX];
                String correctAnswer = round[ANSWER_INDEX];

                System.out.println("Question: " + question);
                System.out.print("Your answer: ");
                String answer = scanner.nextLine();

                if (!answer.equals(correctAnswer)) {
                    System.out.println(
                            "'"
                                    + answer
                                    + "' is the wrong answer ;(. The correct answer was '"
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
}
