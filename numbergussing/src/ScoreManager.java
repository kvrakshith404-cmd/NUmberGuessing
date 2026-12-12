
public class ScoreManager {

    private int wins;
    private int losses;
    private int bestAttempts;

    public ScoreManager() {
        wins = 0;
        losses = 0;
        bestAttempts = Integer.MAX_VALUE;
    }

    public void recordWin(int attempts) {

        wins++;

        if (attempts < bestAttempts) {
            bestAttempts = attempts;
        }
    }

    public void recordLoss() {
        losses++;
    }

    public int getWins() {
        return wins;
    }

    public int getLosses() {
        return losses;
    }

    public String getBestAttempts() {

        if (bestAttempts == Integer.MAX_VALUE) {
            return "--";
        }

        return String.valueOf(bestAttempts);
    }
}

