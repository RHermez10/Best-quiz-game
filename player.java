// The class stores the player's name and result, so the score is kept in one place
public class player {

    private String name;
    private int points;

    // Constructor
    public player(String name) {
        this.name = name;
        this.points = 0;
    }

    // Get player's name
    public String getName() {
        return name;
    }

    // Get player's points
    public int getPoints() {
        return points;
    }

    // each time the player answers correctly.It adds 1 point.
    public void addCorrectAnswer() {
        points++;
    }
}
