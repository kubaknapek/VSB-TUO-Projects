package lab.Entity;

public class Score {
    private final String playerName;
    private final int scoreValue;

    public Score(String playerName, int scoreValue) {
        this.playerName = playerName;
        this.scoreValue = scoreValue;
    }

    public String getName() {
        return playerName;
    }

    public int getScore() {
        return scoreValue;
    }
}
