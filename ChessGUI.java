import javax.swing.*;
import java.awt.*;
import java.util.HashSet;
import java.util.Set;
import Chesspieces.*;
import Chesspieces.chessInterface.Enums;

/**
 * Swing GUI for Lab 6. Displays a labeled 8x8 chess board and lets the user
 * select a chess piece, enter its color and initial position, place it on the board,
 * and then try target positions. Valid moves move the piece in the GUI, invalid moves
 * show an error dialog and the piece keeps its position.
 * A Set is used so the same piece cannot be selected twice.
 *
 * @author Ian Bautista Ambriz and Ricardo Carranza
 * @version 1.0.0
 * @since 2026-11-24
 *
 * Change Log:
 * 2026-11-24 - Built the board, labels, combo box and control panel based on the TicTacToe GUI
 * 2026-12-01 - Added target position fields, Place Piece and Move Piece listeners,
 *              input validation with dialog boxes and the Set of used pieces
 */
public class ChessGUI {
    /** Collection that remembers which pieces were already used, a Set never holds duplicates. */
    private static Set<String> usedPieces = new HashSet<>();

    /** The piece currently on the board (null until the user places one). Static because lambdas can't change local variables. */
    private static Figure currentPiece = null;

    /** Image of the current piece, so the Move button can redraw it in the new square. */
    private static String currentImagePath = null;

    /** Reused from Lab 4 to check that a coordinate is on the board. */
    private static ChessBoard board = new ChessBoard();

    /**
     * Starts the GUI on the Swing event dispatch thread.
     * @param args command line arguments (unused)
     */
    public static void main(String[] args) {
        // Executes runnable on AWT dispatch thread
        SwingUtilities.invokeLater(() -> createAndShowGUI());
    }

    /**
     * Builds the frame: the board with row/column labels, the control panel
     * (piece, color, initial and target positions) and the button listeners.
     */
    private static void createAndShowGUI() {
        // Initialize frame
        JFrame frame = new JFrame("Chessboard");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 800);

        //boardContainerPanel with a 8x8 GridLayout
        JPanel boardContainerPanel = new JPanel(new GridLayout(8,8)); // Contains 8 x 8 grid

        // Build the 81 cells
        JPanel[][] boardCellArray = new JPanel[8][8]; // references to each board cell for later GUI updates
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                JPanel boardCell = new JPanel(new GridBagLayout()); // GridBag ensures centering
                boolean isWhite = (row + col) % 2 == 0;
                boardCell.setBackground(isWhite ? Color.WHITE : Color.GRAY);
                boardCellArray[row][col] = boardCell; // Store reference
                boardContainerPanel.add(boardCell);
            }
        }
        frame.add(boardContainerPanel, BorderLayout.CENTER);
        
        // Create Dropdown selector for piece type
        String[] pieces = {"Pawn", "Rook", "Bishop", "Knight", "Queen", "King"};
        JComboBox<String> pieceSelector = new JComboBox<>(pieces);
        
        // Edit boxes for the initial position and color (2b)
        JTextField colorSelector = new JTextField(5);
        JTextField colSelector = new JTextField(2);   // initial X (A-H)
        JTextField rowSelector = new JTextField(2);   // initial Y (1-8)

        // Edit boxes for the target position (2c)
        JTextField targetColSelector = new JTextField(2); // final X (A-H)
        JTextField targetRowSelector = new JTextField(2); // final Y (1-8)

        // Create buttons
        JButton placePieceButton = new JButton("Place Piece");
        JButton movePieceButton = new JButton("Move Piece");
        JButton exitButton = new JButton("Exit");

        // Top row of controls: select piece, color, and initial position (2a + 2b)
        JPanel placePanel = new JPanel();
        placePanel.add(new JLabel("Piece Type:"));
        placePanel.add(pieceSelector);
        placePanel.add(new JLabel("Color (WHITE/BLACK):"));
        placePanel.add(colorSelector);
        placePanel.add(new JLabel("Initial X (A-H):"));
        placePanel.add(colSelector);
        placePanel.add(new JLabel("Initial Y (1-8):"));
        placePanel.add(rowSelector);
        placePanel.add(placePieceButton);

        // Second row of controls: target position, move and exit (2c)
        JPanel movePanel = new JPanel();
        movePanel.add(new JLabel("Target X (A-H):"));
        movePanel.add(targetColSelector);
        movePanel.add(new JLabel("Target Y (1-8):"));
        movePanel.add(targetRowSelector);
        movePanel.add(movePieceButton);
        movePanel.add(exitButton);

        // Stack both rows on top of each other so a, b and c are in the same interface
        JPanel controlPanel = new JPanel(new GridLayout(2, 1));
        controlPanel.add(placePanel);
        controlPanel.add(movePanel);

        frame.add(controlPanel, BorderLayout.NORTH);

        JPanel westLabels = new JPanel(new GridLayout(8, 1));
        for (int row = 0; row < 8; row++) {
            // 8 down to 1 from top to bottom
            JLabel rowLabel = new JLabel("  "+String.valueOf(8 - row)+"  ", JLabel.CENTER);
            westLabels.add(rowLabel);
        }

        frame.add(westLabels, BorderLayout.WEST);
        
        JPanel southLabels = new JPanel(new GridLayout(1, 8));
        JLabel colLabel = new JLabel("           A", JLabel.CENTER);
        JLabel colLabel2 = new JLabel("          B", JLabel.CENTER);
        JLabel colLabel3 = new JLabel("         C", JLabel.CENTER);
        JLabel colLabel4 = new JLabel("        D", JLabel.CENTER);
        JLabel colLabel5 = new JLabel("      E", JLabel.CENTER);
        JLabel colLabel6 = new JLabel("    F", JLabel.CENTER);
        JLabel colLabel7 = new JLabel("  G", JLabel.CENTER);
        JLabel colLabel8 = new JLabel("H", JLabel.CENTER);
        southLabels.add(colLabel);
        southLabels.add(colLabel2);
        southLabels.add(colLabel3);
        southLabels.add(colLabel4);
        southLabels.add(colLabel5);
        southLabels.add(colLabel6);
        southLabels.add(colLabel7);
        southLabels.add(colLabel8);
           
        frame.add(southLabels, BorderLayout.SOUTH);

        // Listeners
        exitButton.addActionListener(e -> {
            frame.dispose();
            System.exit(0);
        });
        // Place Piece: read selectors -> error check -> clear board -> create piece -> placeImage
        placePieceButton.addActionListener(e -> {
            String selectedPiece = (String) pieceSelector.getSelectedItem();
            String colorInput = colorSelector.getText().trim().toUpperCase();
            String colInput = colSelector.getText().trim().toUpperCase();
            String rowInput = rowSelector.getText().trim();

            // 1. Check the piece has not been used before (Set from Section 1)
            if (usedPieces.contains(selectedPiece)) {
                JOptionPane.showMessageDialog(frame, selectedPiece + " has already been used. Select another piece.",
                        "Piece Already Used", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // 2. Check the color is WHITE or BLACK
            Enums.ColorType color;
            try {
                color = Enums.ColorType.valueOf(colorInput);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid color: \"" + colorInput + "\". Enter WHITE or BLACK.",
                        "Invalid Color", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // 3. Check the initial position is on the board
            int startY;
            try {
                startY = Integer.parseInt(rowInput);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Initial Y must be a number from 1 to 8.",
                        "Invalid Coordinate", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (colInput.length() != 1 || !board.verifyCoordinate(colInput.charAt(0), startY)) {
                JOptionPane.showMessageDialog(frame, "Initial position must be X from A to H and Y from 1 to 8.",
                        "Invalid Coordinate", JOptionPane.ERROR_MESSAGE);
                return;
            }
            Enums.LocationX startX = Enums.LocationX.valueOf(colInput);

            // 4. Input is valid, clear the board before placing the new piece
            clearBoard(boardCellArray);

            // 5. Create the piece, late binding will call the right moveTo later
            switch (selectedPiece) {
                case "Pawn":   currentPiece = new Pawn(color, startX, startY);   break;
                case "Rook":   currentPiece = new Rook(color, startX, startY);   break;
                case "Bishop": currentPiece = new Bishop(color, startX, startY); break;
                case "Knight": currentPiece = new Knight(color, startX, startY); break;
                case "Queen":  currentPiece = new Queen(color, startX, startY);  break;
                case "King":   currentPiece = new King(color, startX, startY);   break;
            }

            // 6. Remember the piece is now used so it can't be selected again
            usedPieces.add(selectedPiece);

            // 7. Draw the piece on the board
            currentImagePath = getImagePath(selectedPiece, color);
            placeImage(boardCellArray, toGridRow(startY), toGridCol(startX), currentImagePath);

            JOptionPane.showMessageDialog(frame, currentPiece.toString() + ".");
        });

        // Move Piece: verify target input -> check move with moveTo -> move image or show error (2c)
        movePieceButton.addActionListener(e -> {
            // 1. A piece must be on the board first
            if (currentPiece == null) {
                JOptionPane.showMessageDialog(frame, "Place a piece on the board first.",
                        "No Piece", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String targetColInput = targetColSelector.getText().trim().toUpperCase();
            String targetRowInput = targetRowSelector.getText().trim();

            // 2. Check the target position is on the board
            int targetY;
            try {
                targetY = Integer.parseInt(targetRowInput);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Target Y must be a number from 1 to 8.",
                        "Invalid Coordinate", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (targetColInput.length() != 1 || !board.verifyCoordinate(targetColInput.charAt(0), targetY)) {
                JOptionPane.showMessageDialog(frame, "Target position must be X from A to H and Y from 1 to 8.",
                        "Invalid Coordinate", JOptionPane.ERROR_MESSAGE);
                return;
            }
            Enums.LocationX targetX = Enums.LocationX.valueOf(targetColInput);

            // 3. Late binding: Java calls the moveTo of the actual piece (Rook, Queen, ...)
            if (currentPiece.moveTo(targetX, targetY)) {
                // Valid move: remove image from the old square and draw it on the new one
                int oldRow = toGridRow(currentPiece.getY());
                int oldCol = toGridCol(currentPiece.getX());
                boardCellArray[oldRow][oldCol].removeAll();
                boardCellArray[oldRow][oldCol].revalidate();
                boardCellArray[oldRow][oldCol].repaint();

                // Update the piece so the next move is checked from its new position
                currentPiece.setPosition(targetX, targetY);
                placeImage(boardCellArray, toGridRow(targetY), toGridCol(targetX), currentImagePath);

                JOptionPane.showMessageDialog(frame, "Valid move. " + currentPiece.toString() + ".");
            } else {
                // Invalid move: the piece keeps its position
                JOptionPane.showMessageDialog(frame, "Invalid move. " + currentPiece.toString()
                        + " and cannot move to " + targetX + targetY + ".",
                        "Invalid Move", JOptionPane.ERROR_MESSAGE);
            }
        });

        frame.setVisible(true);
    }

    /**
     * Removes every piece image from the board.
     * @param boardCellArray the 8x8 board cells
     */
    private static void clearBoard(JPanel[][] boardCellArray) {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                boardCellArray[row][col].removeAll();
                boardCellArray[row][col].revalidate();
                boardCellArray[row][col].repaint();
            }
        }
    }

    /**
     * Converts a chess row to a grid row. Chess row 8 is at the top of the grid (grid row 0),
     * row 1 is at the bottom (grid row 7).
     * @param y chess row (1-8)
     * @return grid row (0-7)
     */
    private static int toGridRow(int y) {
        return 8 - y;
    }

    /**
     * Converts a chess column to a grid column. Column A is grid column 0, H is grid column 7.
     * @param x chess column (A-H)
     * @return grid column (0-7)
     */
    private static int toGridCol(Enums.LocationX x) {
        return x.ordinal();
    }

    /**
     * Picks the right image file for the piece and color (black images start with "b_").
     * @param pieceName name from the combo box (e.g. "Rook")
     * @param color color of the piece
     * @return relative path to the image
     */
    private static String getImagePath(String pieceName, Enums.ColorType color) {
        String name = pieceName.toLowerCase();
        if (color == Enums.ColorType.BLACK) {
            return "images/b_" + name + ".jpeg";
        }
        if (name.equals("king")) {
            return "images/king.png"; // white king is the only .png
        }
        return "images/" + name + ".jpeg";
    }

    /**
     * Draws a scaled piece image in one board cell (helper from the TicTacToe GUI).
     * @param boardCellArray the 8x8 board cells
     * @param row grid row (0-7)
     * @param col grid column (0-7)
     * @param imagePath relative path to the image
     */
    private static void placeImage(JPanel[][] boardCellArray, int row, int col, String imagePath) {
        boardCellArray[row][col].removeAll(); // Clear previous content

        // resize image to fit the cell
        ImageIcon icon = new ImageIcon(imagePath);
        Image scaledImage = icon.getImage().getScaledInstance(70, 70, Image.SCALE_SMOOTH); // cells are ~90px, so keep the image smaller
        ImageIcon scaledIcon = new ImageIcon(scaledImage);

        JLabel pieceLabel = new JLabel(scaledIcon);
        boardCellArray[row][col].add(pieceLabel);
        boardCellArray[row][col].revalidate();
        boardCellArray[row][col].repaint();
    }
}
