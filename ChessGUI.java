import javax.swing.*;
import java.awt.*;

public class ChessGUI {
    public static void main(String[] args) {
        // Executes runnable on AWT dispatch thread
        SwingUtilities.invokeLater(() -> createAndShowGUI());
    }

    private static void createAndShowGUI() {
        // Initialize frame
        JFrame frame = new JFrame("Chessboard");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 800);

        // ===== LIVE: Board panel (slide 14) =====
        // TODO: create boardContainerPanel with a 8x8 GridLayout
        JPanel boardContainerPanel = new JPanel(new GridLayout(8,8)); // Contains 8 x 8 grid

        // Build the 81 cells (each cell is a panel -> panels within panels)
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
        

        // ===== PROVIDED: Components (slides 15-16) =====
        String[] indices = {"0", "1", "2"};
        JComboBox<String> rowSelector = new JComboBox<>(indices);
        JComboBox<String> colSelector = new JComboBox<>(indices);

        String[] options = {"X","O"};
        JComboBox<String> pieceSelector = new JComboBox<>(options);

        // Class Exercise: add pieces string[] array and pieceSelector as comboBox.

        JButton placePieceButton = new JButton("Place Piece");
        JButton clearButton = new JButton("Clear Board");
        JButton checkWin = new JButton("Check Win");

        // Class Exercise: add compenets to controlPanel
        JPanel controlPanel = new JPanel();
        controlPanel.add(new JLabel("Row"));
        controlPanel.add(rowSelector);
        controlPanel.add(new JLabel("Column"));
        controlPanel.add(colSelector);
        controlPanel.add(new JLabel("Piece Type"));
        controlPanel.add(pieceSelector);

        controlPanel.add(placePieceButton);
        controlPanel.add(clearButton);
        controlPanel.add(checkWin);

        frame.add(controlPanel, BorderLayout.SOUTH);

       

        String[][] gameBoard = new String[8][8];

        // Listeners
/*
        placePieceButton.addActionListener(e -> {
            int row = Integer.parseInt((String) rowSelector.getSelectedItem());
            int col = Integer.parseInt((String) colSelector.getSelectedItem());
            String selectedPiece = (String) pieceSelector.getSelectedItem();

            if (boardCellArray[row][col].getComponentCount()>0){
                JOptionPane.showMessageDialog(frame, "Place is not empty");
                return;
            }

            if (selectedPiece.equals("X")){
                placeImage(boardCellArray, row, col, "images/x.png");
            }else if (selectedPiece.equals("O")){
                placeImage(boardCellArray, row, col, "images/o.png");
            }

            //Dialog box confirming placing a piece (now with choices)
            String [] options2 = {"Continue", "Undo"}; // Custom labels
            int choice = JOptionPane.showOptionDialog(
                frame, // parent component
                "Placed " + selectedPiece + " at " + row + ", " + col, // Message
                "Confirm Move", // title of box
                JOptionPane.YES_NO_OPTION, // type of option set
                JOptionPane.QUESTION_MESSAGE, // Type of message (info, warning, etc.)
                null, // custom icon
                options2, // array of button labels
                options2[0] // default selected option.
            );

            switch (choice) {
                case 0:
                    gameBoard[row][col]=selectedPiece;
                    return;
                case 1:
                    boardCellArray[row][col].removeAll();
                    boardCellArray[row][col].revalidate();
                    boardCellArray[row][col].repaint();
            }
        });

        clearButton.addActionListener(e -> {
            for(int row=0; row<3;row++){
                for(int col=0; col<3;col++){
                    boardCellArray[row][col].removeAll();
                    boardCellArray[row][col].revalidate();
                    boardCellArray[row][col].repaint();
                    gameBoard[row][col]=null;
                }
            }
            JOptionPane.showMessageDialog(frame, "I have emptied your board");
        });
        // Check win listener
        checkWin.addActionListener(e -> {
             WinChecker winCheckerObject = new WinChecker(gameBoard);
             if (winCheckerObject.checkWin("X")) {
                 JOptionPane.showMessageDialog(frame, "X Wins!");
             } else if (winCheckerObject.checkWin("O")) {
                 JOptionPane.showMessageDialog(frame, "O Wins!");
             } else {
                 JOptionPane.showMessageDialog(frame, "No win.");
             }
        });
    */    
        frame.setVisible(true);
    }

    // Image helper
    private static void placeImage(JPanel[][] boardCellArray, int row, int col, String imagePath) {
        boardCellArray[row][col].removeAll(); // Clear previous content

        // resize image to fit the cell
        ImageIcon icon = new ImageIcon(imagePath);
        Image scaledImage = icon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImage);

        JLabel pieceLabel = new JLabel(scaledIcon);
        boardCellArray[row][col].add(pieceLabel);
        boardCellArray[row][col].revalidate();
        boardCellArray[row][col].repaint();
    }
}




