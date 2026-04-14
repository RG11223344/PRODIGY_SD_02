import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class GuessingGame extends JFrame implements ActionListener {

    JTextField inputField;
    JLabel messageLabel, attemptsLabel, scoreLabel;
    JButton guessButton, resetButton;
    JComboBox<String> levelBox;

    int number, attempts, maxRange, score;

    public GuessingGame() {
        setTitle(" Guessing Game 🎮");
        setSize(420, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // center window

        // 🌟 Main vertical panel
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        add(panel);

        // 🎯 Level selection
        String[] levels = {"Easy (1-50)", "Medium (1-100)", "Hard (1-500)"};
        levelBox = new JComboBox<>(levels);
        levelBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        levelBox.setAlignmentX(Component.CENTER_ALIGNMENT);
        levelBox.addActionListener(e -> setLevel());

        messageLabel = new JLabel("Select level & start guessing!");
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        inputField = new JTextField();
        inputField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        inputField.setAlignmentX(Component.CENTER_ALIGNMENT);

        guessButton = new JButton("Guess 🎯");
        resetButton = new JButton("Reset 🔄");

        attemptsLabel = new JLabel("Attempts: 0");
        scoreLabel = new JLabel("Score: 0");

        attemptsLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // 🎯 Button panel (side-by-side)
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        buttonPanel.add(guessButton);
        buttonPanel.add(resetButton);

        // 🎯 Actions
        guessButton.addActionListener(this);
        resetButton.addActionListener(e -> resetGame());

        // 📦 Add components vertically with spacing
        panel.add(levelBox);
        panel.add(Box.createVerticalStrut(15));

        panel.add(messageLabel);
        panel.add(Box.createVerticalStrut(15));

        panel.add(inputField);
        panel.add(Box.createVerticalStrut(15));

        panel.add(buttonPanel);
        panel.add(Box.createVerticalStrut(15));

        panel.add(attemptsLabel);
        panel.add(Box.createVerticalStrut(5));
        panel.add(scoreLabel);

        setLevel(); // initialize
        setVisible(true);
    }

    void setLevel() {
        String level = (String) levelBox.getSelectedItem();

        if (level.contains("Easy")) {
            maxRange = 50;
        } else if (level.contains("Medium")) {
            maxRange = 100;
        } else {
            maxRange = 500;
        }

        resetGame();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            int guess = Integer.parseInt(inputField.getText());
            attempts++;

            if (guess > number) {
                messageLabel.setText("Too High 📉");
            } else if (guess < number) {
                messageLabel.setText("Too Low 📈");
            } else {
                messageLabel.setText("🎉 Correct!");

                int roundScore = Math.max(0, 100 - (attempts * 10));
                score += roundScore;

                JOptionPane.showMessageDialog(this,
                        "You guessed it!\nAttempts: " + attempts +
                        "\nScore this round: " + roundScore);

                resetGame();
            }

            attemptsLabel.setText("Attempts: " + attempts);
            scoreLabel.setText("Score: " + score);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid number!");
        }
    }

    void resetGame() {
        number = new Random().nextInt(maxRange) + 1;
        attempts = 0;
        inputField.setText("");
        messageLabel.setText("Guess a number (1-" + maxRange + ")");
        attemptsLabel.setText("Attempts: 0");
    }

    public static void main(String[] args) {
        new GuessingGame();
    }
}