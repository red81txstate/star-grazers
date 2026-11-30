package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import board.Board;
import pieces.Piece;
import utils.Position;

public class ChessBoardPanel extends JPanel {
    private final JLabel[][] labels = new JLabel[8][8];
    private Board currentBoard;
    private Position selected = null;

    private Board board;
    private JLabel[][] squares = new JLabel[8][8];
    private int selectedRow = -1;
    private int selectedCol = -1;
    private Color light = new Color(240, 217, 181);
    private Color dark = new Color(181, 136, 99);
    private Color highlight = new Color(255, 255, 100);
    private boolean gameOver = false;
    private Color whitePieceColor = Color.WHITE;
    private Color blackPieceColor = Color.BLACK;
    private String boardStyle = "Classic Brown";
    private String pieceStyle = "Default";
    private String boardSize = "Medium";
    private Game game = new Game();
    private HistoryPanel historyPanel;

    public ChessBoardPanel(Board board) {
        this.board = board;

        setLayout(new GridLayout(8, 8));
        Color light = new Color(240, 217, 181);
        Color dark = new Color(181, 136, 99);

        for (int displayRow = 7; displayRow >= 0; displayRow--) {
            for (int col = 0; col < 8; col++) {
                JPanel square = new JPanel(new BorderLayout());
                square.setBackground((displayRow + col) % 2 == 0 ? light : dark);

                JLabel label = new JLabel("", SwingConstants.CENTER);
                label.setFont(new Font("SansSerif", Font.PLAIN, 36));
                square.add(label);
                labels[displayRow][col] = label;

                final int r = displayRow;
                final int c = col;
                square.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        handleClick(new Position(r, c));
                    }
                });

    private void selectSquare(int row, int col) {
        if (gameOver) {
            return;
        }

        // First click: select a piece
        if (selectedRow == -1) {

            Position position = new Position(7 - row, col);

            if (board.getPiece(position) != null) {
                selectedRow = row;
                selectedCol = col;
            }

        } else {

            Position from = new Position(7 - selectedRow, selectedCol);
            Position to = new Position(7 - row, col);

            Piece capturedPiece = board.getPiece(to);

            Piece movedPiece = board.getPiece(from);

            Move move = new Move(
                    movedPiece,
                    capturedPiece,
                    from,
                    to);

            game.addMove(move);

            // Check whether a King is being captured
            if (capturedPiece != null &&
                    capturedPiece.getSymbol().endsWith("K")) {

                Piece movingPiece = board.getPiece(from);
                String winner = movingPiece.getColor().toString();
                JOptionPane.showMessageDialog(
                        this,
                        winner + " wins!",
                        "Game Over",
                        JOptionPane.INFORMATION_MESSAGE);

                board.movePiece(from, to);

                selectedRow = -1;
                selectedCol = -1;
                gameOver = true;
                refreshBoard();

                return;
            }

            board.movePiece(from, to);

            selectedRow = -1;
            selectedCol = -1;
        }

        refreshBoard();

        if (historyPanel != null) {
            historyPanel.refreshHistory();
        }
    }

    /**
     * Sets the style of the chess board.
     * @param style the style to set.
     */
    public void setBoardStyle(String style) {
        boardStyle = style;

        switch (style) {
            case "Classic Brown":
                light = new Color(240, 217, 181);
                dark = new Color(181, 136, 99);
                break;

            case "Modern Gray":
                light = new Color(220, 220, 220);
                dark = new Color(100, 100, 100);
                break;

            case "Green":
                light = new Color(235, 235, 208);
                dark = new Color(119, 149, 86);
                break;
        }

        refreshBoard();
    }

    /**
     * Sets the style of the chess pieces.
     * @param style the style to set.
     */
    public void setPieceStyle(String style) {
        pieceStyle = style;

        switch (style) {
            case "Default":
                whitePieceColor = Color.WHITE;
                blackPieceColor = Color.BLACK;
                break;

            case "Red and Blue":
                whitePieceColor = Color.RED;
                blackPieceColor = Color.BLUE;
                break;

            case "Black and White":
                whitePieceColor = Color.BLACK;
                blackPieceColor = Color.GRAY;
                break;
        }

        refreshBoard();
    }

    private String getUnicodePiece(String symbol) {
        switch (symbol) {
            case "wK":
                return "♔";
            case "wQ":
                return "♕";
            case "wR":
                return "♖";
            case "wB":
                return "♗";
            case "wN":
                return "♘";
            case "wp":
                return "♙";

            case "bK":
                return "♚";
            case "bQ":
                return "♛";
            case "bR":
                return "♜";
            case "bB":
                return "♝";
            case "bN":
                return "♞";
            case "bp":
                return "♟";

            default:
                return "";
        }
    }
    /**
     * Undoes the last move made in the game.
     */
    public void undoMove() {

        Move move = game.undoLastMove();

        if (move == null) {
            return;
        }

        // Move the piece back
        board.movePiece(move.getTo(), move.getFrom());

        // Restore captured piece, if there was one
        if (move.getCapturedPiece() != null) {
            board.restorePiece(move.getTo(), move.getCapturedPiece());
        }

        // Clear selection
        selectedRow = -1;
        selectedCol = -1;

        // Refresh board and history
        refreshBoard();

        if (historyPanel != null) {
            historyPanel.refreshHistory();
        }
    }

    /**
     * Retrieves the style of the chess board.
     * @return the board style.
     */
    public String getBoardStyle() {
        return boardStyle;
    }

    public void refresh(Board board) {
        this.currentBoard = board;
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Piece p = board.getPiece(new Position(row, col));
                labels[row][col].setText(p != null ? p.getSymbol() : "");
            }
        }
    }

        private void handleClick(Position clicked) {
        if (selected == null) {
            Piece p = currentBoard.getPiece(clicked);
            if (p != null) {
                selected = clicked;
                System.out.println("Selected: " + clicked.toAlgebraic());
            }
        } else {
            Piece target = currentBoard.getPiece(clicked);
            Piece moving = currentBoard.getPiece(selected);

            // Do the move (overwrites = capture)
            currentBoard.movePiece(selected, clicked);

            // Check if we captured a King
            if (target != null && target.getSymbol().toLowerCase().contains("k")) {
                String winner = moving.getColor().toString();
                javax.swing.JOptionPane.showMessageDialog(this,
                    winner + " wins by capturing the King!",
                    "Game Over",
                    javax.swing.JOptionPane.INFORMATION_MESSAGE);
                System.exit(0);
            }

            selected = null;
            refresh(currentBoard);
            System.out.println("Moved to: " + clicked.toAlgebraic());
        }
    }
