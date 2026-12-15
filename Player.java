public class Player extends Person {
    private Position position;
    private int jerseyNumber;
    private int goalsScored;

    public Player(String id, String name, int age, Position position, int jerseyNumber) {
        super(id, name, age);
        this.position = position;
        this.jerseyNumber = jerseyNumber;
        this.goalsScored = 0;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public int getJerseyNumber() {
        return jerseyNumber;
    }

    public void setJerseyNumber(int jerseyNumber) {
        this.jerseyNumber = jerseyNumber;
    }

    public int getGoalsScored() {
        return goalsScored;
    }

    public void addGoals(int goals) {
        if (goals > 0) {
            this.goalsScored += goals;
        }
    }

    @Override
    public String toString() {
        return "#" + jerseyNumber + " " + getName() + " [" + position + ", Age: " + getAge() + ", Goals: " + goalsScored + "]";
    }
}
