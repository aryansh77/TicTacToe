import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicTacToe extends JFrame implements ActionListener {

    JButton[] buttons = new JButton[9];
    boolean playerX = true; // true = X, false = O
    int movesCount = 0;

    public TicTacToe() {
        setTitle("Tic-Tac-Toe");
        setSize(400, 400);
        setLayout(new GridLayout(3, 3));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Initialize buttons
        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 60));
            buttons[i].addActionListener(this);
            add(buttons[i]);
        }

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton clicked = (JButton) e.getSource();

        if (!clicked.getText().equals("")) {
            return; // already marked
        }

        clicked.setText(playerX ? "X" : "O");
        movesCount++;

        if (checkWin()) {
            JOptionPane.showMessageDialog(this, (playerX ? "X" : "O") + " Wins!");
            resetBoard();
        } else if (movesCount == 9) {
            JOptionPane.showMessageDialog(this, "It's a Draw!");
            resetBoard();
        } else {
            playerX = !playerX; // switch player
        }
    }

    private boolean checkWin() {
        String symbol = playerX ? "X" : "O";

        // Winning combinations
        int[][] winCombos = {
                {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // rows
                {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // columns
                {0, 4, 8}, {2, 4, 6}             // diagonals
        };

        for (int[] combo : winCombos) {
            if (buttons[combo[0]].getText().equals(symbol) &&
                    buttons[combo[1]].getText().equals(symbol) &&
                    buttons[combo[2]].getText().equals(symbol)) {
                return true;
            }
        }

        return false;
    }

    private void resetBoard() {
        for (JButton button : buttons) {
            button.setText("");
        }
        playerX = true;
        movesCount = 0;
    }

    public static void main(String[] args) {
        new TicTacToe();
    }
}
