import java.util.Scanner;

public class QuizGame {
    public static void main(String[] args) {
        Question[] sport = {
                new Question(Category.SPORT, "Vilket land vann VM 2026?",
                        new String[] { "Argentina", "Spanien", "Brasilien" }, 1),

                new Question(Category.SPORT, "Vilket landslag spelar Messi?",
                        new String[] { "Sverige", "Italien", "Argnetina" }, 2),

                new Question(Category.SPORT, "I vilken sport använder man en puck?",
                        new String[] { "Handboll", "Tennis", "Ishockey" }, 2)
        };

        Question[] geography = {
                new Question(Category.GEOGRAPHY, "Vilket är världens största land till ytan?",
                        new String[] { "Ryssland", "Kina", "USA" }, 0),

                new Question(Category.GEOGRAPHY, "Vad heter huvudstaden i Australien?",
                        new String[] { "Sydney", "Canberra", "Perth" }, 1),

                new Question(Category.GEOGRAPHY,
                        "Vilken flod är längst i världen enligt det vanligaste geografiska mättningen?",
                        new String[] { "Nilen", "Amazonas", "Mississipippi" }, 0)
        };

        Scanner scanner = new Scanner(System.in);

        welcomeAndInstruction();

        System.out.println("Enter your name to get started!");

        player player = new player(scanner.nextLine());

        int chosenCategory;

        do {
            categoryChioce(player);
            chosenCategory = scanner.nextInt();

            if (chosenCategory != 1 && chosenCategory != 2 && chosenCategory != 3) {
                System.out.println("Invalid choice. Please type 1, 2 or 3.");
            }
        } while (chosenCategory != 1 && chosenCategory != 2 && chosenCategory != 3);

        switch (chosenCategory) {
            case 1:
                for (Question sportQuestion : sport) {
                    System.out.println(sportQuestion.getQuestionText());
                    for (int i = 0; i < sportQuestion.getAnswers().length; i++) {
                        System.out.println((i + 1) + " " + sportQuestion.getAnswers()[i]);
                    }
                    int playersAnswer = scanner.nextInt();
                    if (sportQuestion.isCorrect(playersAnswer - 1)) {
                        player.addCorrectAnswer();
                    }
                }
                break;
            case 2:
                for (Question geogrQuestion : geography) {
                    System.out.println(geogrQuestion.getQuestionText());
                    for (int i = 0; i < geogrQuestion.getAnswers().length; i++) {
                        System.out.println((i + 1) + " " + geogrQuestion.getAnswers()[i]);
                    }
                    int playersAnswer = scanner.nextInt();
                    if (geogrQuestion.isCorrect(playersAnswer - 1)) {
                        player.addCorrectAnswer();
                    }
                }
                break;
            case 3:
                // Both categories
                Question[] both = new Question[sport.length + geography.length];
                int idx = 0;
                for (Question spQuestion : sport)
                    both[idx++] = spQuestion;
                for (Question gQuestion : geography)
                    both[idx++] = gQuestion;

                for (Question bQuestion : both) {
                    System.out.println(bQuestion.getQuestionText());
                    for (int i = 0; i < bQuestion.getAnswers().length; i++) {
                        System.out.println((i + 1) + " " + bQuestion.getAnswers()[i]);
                    }
                    int playersAnswer = scanner.nextInt();
                    if (bQuestion.isCorrect(playersAnswer - 1)) {
                        player.addCorrectAnswer();
                    }
                }

                break;
        }

        // När spelet är slut visa resultat
        System.out.println("|-------------|Game finished|-------------|");
        System.out.println("name: " + player.getName() + " has total of: " + player.getPoints() + " points!");
        System.out.println("Correct answers: " + player.getPoints());

        scanner.close();

    }

    static void categoryChioce(player player) {
        System.out.println("Welcome " + player.getName() + " Choose a category or play all categories.");

        System.out.println("1. Sport");
        System.out.println("2. Geography");
        System.out.println("3. Both categories");
    }

    static void welcomeAndInstruction() {
        System.out.println("Welcome to the Quiz game!");
        System.out.println("Each question has 3 alternatives, only 1 is correct.");
        System.out.println("Answer by typing a, b or c. A correct answer gives 1 point.");
        System.out.println("You will see which answers were correct when the game is finished.\n");
    }

}
