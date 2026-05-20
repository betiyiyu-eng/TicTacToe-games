import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class TicTacToe extends JFrame implements ActionListener {

    
    JButton[] buttons = new JButton[9];
    
    
    boolean xTurn = true; 
    
    JLabel titleLabel; 
    JPanel buttonPanel; 
    JButton restartButton; 

    public TicTacToe() {
        
        this.setTitle("ኤክስ እና ኦ - Tic Tac Toe");
        this.setSize(450, 550);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());
        this.setResizable(false);

    
        titleLabel = new JLabel("የ 'X' s", JLabel.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 25));
        titleLabel.setBackground(new Color(24, 28, 36));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setOpaque(true);
        titleLabel.setPreferredSize(new Dimension(450, 60));
        this.add(titleLabel, BorderLayout.NORTH);

        
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(3, 3, 5, 5)); 
        buttonPanel.setBackground(new Color(40, 44, 52));

    
        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("SansSerif", Font.BOLD, 50));
            buttons[i].setFocusable(false);
            buttons[i].setBackground(new Color(240, 240, 240));
            buttons[i].addActionListener(this);
            buttonPanel.add(buttons[i]);
        }
        this.add(buttonPanel, BorderLayout.CENTER);

        
        restartButton = new JButton("Restart Game");
        restartButton.setFont(new Font("SansSerif", Font.BOLD, 18));
        restartButton.addActionListener(e -> resetGame());
        this.add(restartButton, BorderLayout.SOUTH);

        this.setLocationRelativeTo(null); 
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        for (int i = 0; i < 9; i++) {
            if (e.getSource() == buttons[i]) {
            
                if (buttons[i].getText().equals("")) {
                    if (xTurn) {
                        buttons[i].setText("X");
                        buttons[i].setForeground(new Color(239, 71, 111));
                        titleLabel.setText("የ 'O' s");
                        xTurn = false;
                    } else {
                        buttons[i].setText("O");
                        buttons[i].setForeground(new Color(6, 214, 160)); 
                        titleLabel.setText("የ 'X' s");
                        xTurn = true;
                    }
                    checkWinner();
                }
            }
        }
    }

    
    public void checkWinner() {
        
        int[][] winPositions = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, 
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, 
            {0, 4, 8}, {2, 4, 6}             
        };

        for (int[] pos : winPositions) {
            if (!buttons[pos[0]].getText().equals("") &&
                buttons[pos[0]].getText().equals(buttons[pos[1]].getText()) &&
                buttons[pos[0]].getText().equals(buttons[pos[2]].getText())) {
                
            
                announceWinner(buttons[pos[0]].getText());
                return;
            }
        }
        
        boolean isDraw = true;
        for (int i = 0; i < 9; i++) {
            if (buttons[i].getText().equals("")) {
                isDraw = false;
                break;
            }
        }
        if (isDraw) {
            titleLabel.setText("It's a Draw!");
        }
    }


    public void announceWinner(String winner) {
        titleLabel.setText("Congratulations! '" + winner + "' Wins!");
    
        for (int i = 0; i < 9; i++) {
            buttons[i].setEnabled(false);
        }
    }

    
    public void resetGame() {
        for (int i = 0; i < 9; i++) {
            buttons[i].setText("");
            buttons[i].setEnabled(true);
            buttons[i].setBackground(new Color(240, 240, 240));
        }
        xTurn = true;
        titleLabel.setText("የ 'X' s Turn");
        
    }
    public static void main(String[] args){
        new TicTacToe();
    }
}