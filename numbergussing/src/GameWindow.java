
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GameWindow extends JFrame {

    private Game game;
    private ScoreManager scoreManager;

    private JLabel messageLabel;
    private JLabel attemptsLabel;
    private JLabel winsLabel;
    private JLabel lossesLabel;
    private JLabel bestLabel;
    private JLabel rangeLabel;

    private JTextField guessField;
    private JButton guessButton;
    private JButton newGameButton;

    private JComboBox<Difficulty> difficultyBox;

    private final Color BACKGROUND = new Color(18, 18, 32);
    private final Color PANEL = new Color(32, 32, 52);
    private final Color PURPLE = new Color(142, 92, 246);
    private final Color WHITE = Color.WHITE;
    private final Color MUTED = new Color(175, 175, 195);

    public GameWindow() {

        game = new Game(Difficulty.EASY);
        scoreManager = new ScoreManager();

       setTitle("Number Guessing Game");
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

// Full-screen window
setExtendedState(JFrame.MAXIMIZED_BOTH);
setUndecorated(false);

setLocationRelativeTo(null);

        getContentPane().setBackground(BACKGROUND);

        createInterface();

        setVisible(true);
    }

    private void createInterface() {

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(BACKGROUND);
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(25, 35, 25, 35));

        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        // Title
        JLabel title = new JLabel("NUMBER GUESSING GAME");
        title.setFont(new Font("SansSerif", Font.BOLD, 25));
        title.setForeground(WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "Test your intuition and guess the number!");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(MUTED);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Difficulty selection
        JLabel difficultyTitle = new JLabel("SELECT DIFFICULTY");
        styleLabel(difficultyTitle, MUTED, 12);

        difficultyBox = new JComboBox<>(Difficulty.values());
        difficultyBox.setFont(new Font("SansSerif", Font.BOLD, 14));
        difficultyBox.setMaximumSize(new Dimension(250, 38));
        difficultyBox.setBackground(PANEL);
        difficultyBox.setForeground(WHITE);

        // Game panel
        JPanel gamePanel = new JPanel();
        gamePanel.setBackground(PANEL);
        gamePanel.setLayout(new BoxLayout(gamePanel, BoxLayout.Y_AXIS));

        gamePanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(65, 65, 90), 1),
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
        ));

        JLabel instruction = new JLabel(
                "Enter a number and make your guess");
        styleLabel(instruction, WHITE, 16);

        rangeLabel = new JLabel("Range: 1 - 50");
        styleLabel(rangeLabel, MUTED, 13);

        guessField = new JTextField();
        guessField.setFont(new Font("SansSerif", Font.BOLD, 22));
        guessField.setHorizontalAlignment(JTextField.CENTER);
        guessField.setMaximumSize(new Dimension(250, 48));
        guessField.setBackground(new Color(45, 45, 68));
        guessField.setForeground(WHITE);
        guessField.setCaretColor(WHITE);
        guessField.setBorder(BorderFactory.createLineBorder(PURPLE, 2));

        guessButton = new JButton("GUESS");
        styleButton(guessButton, PURPLE);

        newGameButton = new JButton("NEW GAME");
        styleButton(newGameButton, new Color(65, 65, 95));
        JButton answerButton = new JButton("SHOW ANSWER");
styleButton(answerButton, new Color(220, 140, 50));

answerButton.addActionListener(e -> showAnswer());

        messageLabel = new JLabel("Good luck! Start guessing.");
        styleLabel(messageLabel, PURPLE, 15);

        attemptsLabel = new JLabel();
        styleLabel(attemptsLabel, WHITE, 13);

        // Statistics panel
        JPanel statsPanel = new JPanel(new GridLayout(1, 3, 12, 0));
        statsPanel.setBackground(BACKGROUND);

        winsLabel = createStatLabel("WINS", "0");
        lossesLabel = createStatLabel("LOSSES", "0");
        bestLabel = createStatLabel("BEST", "--");

        statsPanel.add(winsLabel);
        statsPanel.add(lossesLabel);
        statsPanel.add(bestLabel);

        // Add components
        mainPanel.add(title);
        mainPanel.add(Box.createVerticalStrut(5));
        mainPanel.add(subtitle);
        mainPanel.add(Box.createVerticalStrut(25));

        mainPanel.add(difficultyTitle);
        mainPanel.add(Box.createVerticalStrut(8));
        mainPanel.add(difficultyBox);
        mainPanel.add(Box.createVerticalStrut(20));

        mainPanel.add(gamePanel);

        gamePanel.add(instruction);
        gamePanel.add(Box.createVerticalStrut(10));
        gamePanel.add(rangeLabel);
        gamePanel.add(Box.createVerticalStrut(20));
        gamePanel.add(guessField);
        gamePanel.add(Box.createVerticalStrut(15));
        gamePanel.add(guessButton);
        gamePanel.add(Box.createVerticalStrut(15));
        gamePanel.add(messageLabel);
        gamePanel.add(Box.createVerticalStrut(8));
        gamePanel.add(attemptsLabel);
        gamePanel.add(Box.createVerticalStrut(15));
        gamePanel.add(newGameButton);

        mainPanel.add(Box.createVerticalStrut(25));
        mainPanel.add(statsPanel);

        add(mainPanel);

        // Button events
        guessButton.addActionListener(e -> checkGuess());

        guessField.addActionListener(e -> checkGuess());

        newGameButton.addActionListener(e -> restartGame());

        difficultyBox.addActionListener(e -> changeDifficulty());

        updateDisplay();
    }

    private void styleLabel(JLabel label, Color color, int size) {

        label.setForeground(color);
        label.setFont(new Font("SansSerif", Font.BOLD, size));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
    }

    private void styleButton(JButton button, Color color) {

        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setForeground(WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(250, 42));
    }

    private JLabel createStatLabel(String title, String value) {

        JLabel label = new JLabel(
                "<html><center><font color='#AAAAAA'>"
                        + title
                        + "</font><br><font size='6' color='white'>"
                        + value
                        + "</font></center></html>");

        label.setOpaque(true);
        label.setBackground(PANEL);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setBorder(
                BorderFactory.createEmptyBorder(15, 5, 15, 5));

        return label;
    }
    private void showAnswer() {
    JOptionPane.showMessageDialog(
        this,
        "The correct number is: "
        + game.getSecretNumber(),
        "Correct Answer",
        JOptionPane.INFORMATION_MESSAGE
    );
}

    private void checkGuess() {

        String input = guessField.getText().trim();

        if (input.isEmpty()) {
            messageLabel.setText("Please enter a number!");
            return;
        }

        int guess;

        try {
            guess = Integer.parseInt(input);
        } catch (NumberFormatException ex) {
            messageLabel.setText("Enter a valid whole number!");
            return;
        }

        Game.GuessResult result = game.checkGuess(guess);

        switch (result) {

            case INVALID:
                messageLabel.setText(
                        "Enter between 1 and " + game.getMaxNumber());
                break;

            case TOO_LOW:
                messageLabel.setText("Too Low! Try a higher number.");
                break;

            case TOO_HIGH:
                messageLabel.setText("Too High! Try a lower number.");
                break;

            case CORRECT:
                messageLabel.setText(
                        "Correct! You won in " + game.getAttempts()
                                + " attempts!");
                scoreManager.recordWin(game.getAttempts());
                break;

            case LOST:
                messageLabel.setText(
                        "Game Over! Number was "
                                + game.getSecretNumber());
                scoreManager.recordLoss();
                break;

            case GAME_OVER:
                messageLabel.setText(
                        "Game finished! Start a new game.");
                break;
        }

        guessField.setText("");

        if (game.isGameOver()) {
            guessButton.setEnabled(false);
        }

        updateDisplay();
    }

    private void restartGame() {

        game.startNewGame();

        guessField.setText("");
        messageLabel.setText("New game started! Good luck.");

        guessButton.setEnabled(true);

        updateDisplay();
    }

    private void changeDifficulty() {

        Difficulty selected =
                (Difficulty) difficultyBox.getSelectedItem();

        if (selected != null) {

            game.setDifficulty(selected);

            guessField.setText("");
            guessButton.setEnabled(true);

            messageLabel.setText(
                    "Difficulty changed! Start guessing.");

            updateDisplay();
        }
    }

    private void updateDisplay() {

        attemptsLabel.setText(
                "Attempts: " + game.getAttempts()
                        + " / " + game.getMaxAttempts());

        rangeLabel.setText(
                "Range: 1 - " + game.getMaxNumber());

        winsLabel.setText(
                "<html><center><font color='#AAAAAA'>WINS</font>"
                        + "<br><font size='6' color='white'>"
                        + scoreManager.getWins()
                        + "</font></center></html>");

        lossesLabel.setText(
                "<html><center><font color='#AAAAAA'>LOSSES</font>"
                        + "<br><font size='6' color='white'>"
                        + scoreManager.getLosses()
                        + "</font></center></html>");

        bestLabel.setText(
                "<html><center><font color='#AAAAAA'>BEST</font>"
                        + "<br><font size='6' color='white'>"
                        + scoreManager.getBestAttempts()
                        + "</font></center></html>");
    }
}
