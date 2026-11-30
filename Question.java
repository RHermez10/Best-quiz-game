public class Question {

    private Category category;
    private String questionText;
    private String[] answers;
    private int correctAnswer;

    // Constructor: runs when we write "new Question(...)".
    // It saves all the information about the question in the object.
    public Question(Category category, String questionText, String[] answers, int correctAnswer) {

        this.category = category; // Sport eller Geografi
        this.questionText = questionText;
        this.answers = answers;
        this.correctAnswer = correctAnswer;
    }

    // Returns the category. Used when we filter questions by the player's choice.
    public Category getCategory() {
        return category;
    }

    // Returns the question text so it can be printed
    public String getQuestionText() {
        return questionText;
    }

    // Returns the three answer options
    public String[] getAnswers() {
        return answers;
    }

    // #Checks the player's answer (0, 1 or 2).
    // Returns true if it is the same as the correct answer, otherwise false.
    public boolean isCorrect(int selectedAnswer) {
        return selectedAnswer == correctAnswer;
    }

    // Returns the text of the correct answer.
    // Used to tell the player the right answer in the review at the end.
    public int getCorrectAnswer() {
        return correctAnswer;
    }
}
