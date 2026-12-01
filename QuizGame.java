import java.util.Scanner;
import java.util.InputMismatchException;

public class QuizGame {
    public static void main(String[] args) {

        Question[] sport = {
                new Question(Category.SPORT, "Vilket land vann VM 2026?",
                        new String[] { "Argentina", "Spanien", "Brasilien" }, "Spanien"),

                new Question(Category.SPORT, "Vilket landslag spelar Messi?",
                        new String[] { "Sverige", "Italien", "Argentina" }, "Argentina"),

                new Question(Category.SPORT, "I vilken sport använder man en puck?",
                        new String[] { "Handboll", "Tennis", "Ishockey" }, "Ishockey"),
        };
        Question[] geography = {
                new Question(Category.GEOGRAPHY, "Vilket är världens största land till ytan?",
                        new String[] { "Ryssland", "Kina", "USA" }, "Ryssland"),

                new Question(Category.GEOGRAPHY, "Vad heter huvudstaden i Australien?",
                        new String[] { "Sydney", "Canberra", "Perth" }, "Canberra"),

                new Question(Category.GEOGRAPHY, "Vilken flod är längst i världen?",
                        new String[] { "Nilen", "Amazonas", "Mississippi" }, "Nilen")
        };

        Scanner scanner = new Scanner(System.in);

        welcomeAndInstructions();
        System.out.println("Enter your name to get started!");

        Player player = new Player(scanner.nextLine());

        System.out.println("Welcome " + player.getName() + " Choose a category or play all categories.");
        System.out.println("1. Sport");
        System.out.println("2. Geography");
        System.out.println("3. Both categories");

        int chosenCategory = getValidAnswer(scanner);
        int totalQuestions = 0;

        switch (chosenCategory) {

            case 1:

                totalQuestions = sport.length;
                playQuestions(sport, player, scanner);
                break;

            case 2:

                totalQuestions = geography.length;
                playQuestions(geography, player, scanner);

                break;

            case 3:
                totalQuestions = sport.length + geography.length;
                playQuestions(sport, player, scanner);
                playQuestions(geography, player, scanner);

                break;

        }

        // När spelet är slut visa resultat
        System.out.println("|-------------|Game finished|-------------|");
        System.out.println(player.getName() + ", you answered "
                + player.getPoints() + " out of " + totalQuestions
                + " questions correctly!");
        scanner.close();
    }

    static void welcomeAndInstructions() {
        System.out.println("Welcome to the Quiz game!\n");
        System.out.println("Choose one or both categories.");
        System.out.println("Each category contains 3 questions.");
        System.out.println("Each question has 3 alternatives.");
        System.out.println("Answer by typing 1, 2 or 3.");
        System.out.println("Each correct answer gives 1 point.");
        System.out.println("Collect as many points as possible!\n");
    }

    static int getValidAnswer(Scanner scanner) {

        int playerAnswer = 0;

        do {
            try {
                playerAnswer = scanner.nextInt();

                if (playerAnswer < 1 || playerAnswer > 3) {
                    System.out.println("Invalid answer. Please type 1, 2 or 3.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            }
        } while (playerAnswer < 1 || playerAnswer > 3);

        return playerAnswer;
    }

    static void playQuestions(Question[] questions, Player player,
            Scanner scanner) {

        for (Question question : questions) {
            question.shuffleAnswers();

            System.out.println(question.getQuestionText());

            for (int i = 0; i < question.getAnswers().length; i++) {
                System.out.println((i + 1) + " " + question.getAnswers()[i]);
            }

            int playerAnswer = getValidAnswer(scanner);

            String selectedAnswer = question.getAnswers()[playerAnswer - 1];

            if (question.isCorrect(selectedAnswer)) {
                player.addCorrectAnswer();
            }
        }

    }
}