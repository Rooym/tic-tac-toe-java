import javax.swing.*;
import java.awt.*;

public class TicTacToeGUI {
    private static final int SIZE = 3;

    private final JFrame frame = new JFrame("Tre i rad");
    private final JButton[][] buttons = new JButton[SIZE][SIZE];
    private final JLabel statusLabel = new JLabel("Spelare X:s tur");
    private final JButton resetButton = new JButton("Starta om");

    private char currentPlayer = 'X';
    private boolean gameOver = false;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TicTacToeGUI::new);
    }

    public TicTacToeGUI() {
        setupUI();
    }

    private void setupUI() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        // Top: status
        statusLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        statusLabel.setFont(statusLabel.getFont().deriveFont(Font.BOLD, 16f));
        frame.add(statusLabel, BorderLayout.NORTH);

        // Center: grid of buttons
        JPanel grid = new JPanel(new GridLayout(SIZE, SIZE, 5, 5));
        grid.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        Font btnFont = new Font(Font.SANS_SERIF, Font.BOLD, 48);

        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                JButton btn = new JButton("");
                btn.setFont(btnFont);
                btn.setFocusPainted(false);

                int row = r;
                int col = c;
                btn.addActionListener(e -> handleMove(row, col));

                buttons[r][c] = btn;
                grid.add(btn);
            }
        }

        frame.add(grid, BorderLayout.CENTER);

        // Bottom: reset button
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER));
        resetButton.addActionListener(e -> resetGame());
        bottom.add(resetButton);
        frame.add(bottom, BorderLayout.SOUTH);

        frame.setSize(420, 480);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void handleMove(int r, int c) {
        if (gameOver) return;
        JButton btn = buttons[r][c];
        if (!btn.getText().isEmpty()) return;

        btn.setText(String.valueOf(currentPlayer));

        if (isWinner(currentPlayer)) {
            gameOver = true;
            statusLabel.setText("Spelare " + currentPlayer + " vann!");
            JOptionPane.showMessageDialog(frame, "Spelare " + currentPlayer + " vann!");
            disableAllButtons();
            return;
        }

        if (isDraw()) {
            gameOver = true;
            statusLabel.setText("Oavgjort!");
            JOptionPane.showMessageDialog(frame, "Oavgjort!");
            return;
        }

        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        statusLabel.setText("Spelare " + currentPlayer + ":s tur");
    }

    private boolean isWinner(char p) {
        // rows
        for (int r = 0; r < SIZE; r++) {
            if (cell(r,0)==p && cell(r,1)==p && cell(r,2)==p) return true;
        }
        // cols
        for (int c = 0; c < SIZE; c++) {
            if (cell(0,c)==p && cell(1,c)==p && cell(2,c)==p) return true;
        }
        // diagonals
        if (cell(0,0)==p && cell(1,1)==p && cell(2,2)==p) return true;
        if (cell(0,2)==p && cell(1,1)==p && cell(2,0)==p) return true;

        return false;
    }

    private boolean isDraw() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (buttons[r][c].getText().isEmpty()) return false;
            }
        }
        return true;
    }

    private char cell(int r, int c) {
        String t = buttons[r][c].getText();
        return t.isEmpty() ? '\0' : t.charAt(0);
    }

    private void disableAllButtons() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                buttons[r][c].setEnabled(false);
            }
        }
    }

    private void resetGame() {
        currentPlayer = 'X';
        gameOver = false;
        statusLabel.setText("Spelare X:s tur");

        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                buttons[r][c].setText("");
                buttons[r][c].setEnabled(true);
            }
        }
    }
}