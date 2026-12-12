
import java.util.Random;

public class Game {

    private int secretNumber;
    private int attempts;
    private Difficulty difficulty;
    private boolean gameOver;
    private boolean won;

    private final Random random = new Random();

    public Game(Difficulty difficulty) {
        this.difficulty = difficulty;
        startNewGame();
    }

    public void startNewGame() {

        secretNumber = random.nextInt(
                difficulty.getMaxNumber()) + 1;

        attempts = 0;
        gameOver = false;
        won = false;
    }

    public GuessResult checkGuess(int guess) {

        if (gameOver) {
            return GuessResult.GAME_OVER;
        }

        if (guess < 1 ||
                guess > difficulty.getMaxNumber()) {
            return GuessResult.INVALID;
        }

        attempts++;

        if (guess == secretNumber) {
            won = true;
            gameOver = true;
            return GuessResult.CORRECT;
        }

        if (attempts >= difficulty.getMaxAttempts()) {
            gameOver = true;
            return GuessResult.LOST;
        }

        if (guess < secretNumber) {
            return GuessResult.TOO_LOW;
        }

        return GuessResult.TOO_HIGH;
    }

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
        startNewGame();
    }

    public int getAttempts() {
        return attempts;
    }

    public int getMaxAttempts() {
        return difficulty.getMaxAttempts();
    }

    public int getMaxNumber() {
        return difficulty.getMaxNumber();
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean isWon() {
        return won;
    }

    public int getSecretNumber() {
        return secretNumber;
    }

    public enum GuessResult {
        TOO_LOW,
        TOO_HIGH,
        CORRECT,
        INVALID,
        LOST,
        GAME_OVER
    }
}
