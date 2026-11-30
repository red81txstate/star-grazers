
package gui;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import board.Board;

public class ChessGUI extends JFrame {
    public static void main(String[] args) {
    javax.swing.SwingUtilities.invokeLater(() -> {
        new ChessGUI().setVisible(true);
    });
    }
    /**
     * Constructs the main Chess GUI window.
     */
    public ChessGUI() {
    setTitle("Chess Game");
    setSize(900, 800);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);
    setLayout(new BorderLayout());

    Board board = new Board();
    board.initialize();

    ChessBoardPanel boardPanel = new ChessBoardPanel(board);

    JLabel statusLabel = new JLabel("White to move", SwingConstants.CENTER);
    statusLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
    boardPanel.setStatusLabel(statusLabel);

    HistoryPanel historyPanel = new HistoryPanel(boardPanel.getGame(), boardPanel);
    boardPanel.setHistoryPanel(historyPanel);

    JButton settingsButton = new JButton("Settings");
    settingsButton.addActionListener(e -> new SettingsWindow(this, boardPanel));

    // Bottom panel holds both status and settings
    JPanel southPanel = new JPanel(new BorderLayout());
    southPanel.add(statusLabel, BorderLayout.CENTER);
    southPanel.add(settingsButton, BorderLayout.EAST);

    add(boardPanel, BorderLayout.CENTER);
    add(historyPanel, BorderLayout.EAST);
    add(southPanel, BorderLayout.SOUTH);

    setVisible(true);
    }
    
}
