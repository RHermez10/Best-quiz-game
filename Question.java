import java.util.Arrays;
import java.util.Collections;

public class Question {

    private Category category;
    private String questionText;
    private String[] answers;
    private String correctAnswer;

    // Constructor to initialize the question with category, text, answers, and correct answer
    public Question(Category category, String questionText, String[] answers, String correctAnswer) {

        this.category = category; // Sport eller Geografi
        this.questionText = questionText;
        this.answers = answers;
        this.correctAnswer = correctAnswer;
    }

    public String getQuestionText() {

        return questionText;

    }

    public String[] getAnswers() {
        return answers;
    }

    public Category getCategory() {
        return category;
    }

    // shuffle the answer alternatives
    public void shuffleAnswers() {
        Collections.shuffle(Arrays.asList(answers));
    }

    // check the selected answer
    public boolean isCorrect(String selectedAnswer) {
        return correctAnswer.equals(selectedAnswer);
    }
    


    public String getCorrectAnswer() {

        return correctAnswer;

    }



}
