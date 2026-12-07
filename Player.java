import java.util.ArrayList;

public class Player {

    private final String name;
    private int points;
    private int gainedPoints;
    private boolean isExpert;
    private int numberOfCorrectAnswers;
    private long totalTime;
    private ArrayList<Long> answeringTime;

    // Constructor to initialize the player with a name and default values 
    public Player(String name) {
        this.name = name;
        this.points = 0;
        this.isExpert = false;
        this.answeringTime = new ArrayList<>();
        this.numberOfCorrectAnswers = 0;
    }


    public String getName() {
        return name;
    }

    public int getPoints() {
        return points;
    }

    public void addCorrectAnswer() {
        points++;
    }

    public void setNumberofCorrectAnswers() {
        numberOfCorrectAnswers++;
    }
    
    public int getNumberOfCorrectAnswers() {
        return numberOfCorrectAnswers;
    }

    public void setIsExpert(boolean isExpert) {
        this.isExpert = isExpert;
        
    }

    public boolean getIsExpert(){

        return isExpert;
    }

    // Add points to the player
    public void addPoints(int points) {
        if (points > 0) {
            
            this.points += points;
            
            
        }
    }
    // Method to calculate the score based on elapsed time
     public int scoreCalculator (long elapsedTime){
        
        if (elapsedTime <= 3) {
                gainedPoints = 5;
        } else if (elapsedTime <= 10) {
                gainedPoints = 2;
        } else if (elapsedTime <= 15) {
                gainedPoints = 1;
        } else { 
                gainedPoints = 0;   
        }

        return gainedPoints;
    }


    public void addTotalTime(long elapsedTime) {
        totalTime += elapsedTime;
    }

    public long getTotalTime() {
        return totalTime;
    }

    public void setAnsweringTime(int eventIndex, long elapsedTime) {
        // Ensure the list is large enough to hold the elapsed time at the specified index
        while (answeringTime.size() <= eventIndex) {
            answeringTime.add(0L); // Add default value (0L) for uninitialized indices
        }
        answeringTime.set(eventIndex-1, elapsedTime);
    }

    public ArrayList<Long> getAnsweringTime() {
        return answeringTime;
    }

}
