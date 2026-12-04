
public class Player {

    private final String name;
    private int points;
    private int gainedPoints;
    private boolean isExpert;
    private int numberOfCorrectAnswers;
    private long totalTime;

    public Player(String name) {
        this.name = name;
        this.points = 0;
        this.isExpert = false;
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

     public int scoreCalculator (long elapsedTime){
        
        if (elapsedTime <= 3) {
                gainedPoints = 5;
        } else if (elapsedTime <= 10) {
                gainedPoints = 2;
        } else if (elapsedTime <= 15) {
                gainedPoints = 1;
        }

        return gainedPoints;
    }

    public void addTotalTime(long elapsedTime) {
        totalTime += elapsedTime;
    }

    public long getTotalTime() {
        return totalTime;
    }


}
