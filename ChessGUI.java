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
        
        JTextField rowSelector = new JTextField(2);
        JTextField colSelector = new JTextField(2);
        JTextField colorSelector = new JTextField(4);

        // Create buttons
        JButton placePieceButton = new JButton("Place Piece");
        JButton movePieceButton = new JButton("Move Piece");
        JButton exitButton = new JButton("Exit");

        // Add components to control panels
        JPanel controlPanel = new JPanel();
        controlPanel.add(new JLabel("Piece Type"));
        controlPanel.add(pieceSelector);
        controlPanel.add(new JLabel("Color"));
        controlPanel.add(colorSelector);
        controlPanel.add(new JLabel("Row"));
        controlPanel.add(rowSelector);
        controlPanel.add(new JLabel("Column"));
        controlPanel.add(colSelector);
        controlPanel.add(new JLabel("Color"));
        controlPanel.add(colorSelector);

        controlPanel.add(placePieceButton);
        controlPanel.add(movePieceButton);
        controlPanel.add(exitButton);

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
        /*
        placePieceButton.addActionListener(e -> {
            String row_input = rowSelector.getText(); 
            String col_input = colSelector.getText();
            String color_input = colorSelector.getText();
            String selectedPiece = (String) pieceSelector.getSelectedItem();

            // We can treat the input from the edit boxes as strings, but we need to convert them to the appropriate types for our chess pieces
            // We can reuse some of the logic from Runner.java to validate the input and convert it to the appropriate types

            //Checks if the board is empty. If it is not, it means user wants to add a new piece, so it clears the board first.
            if (boardCellArray[row][col].getComponentCount()>0){
                JOptionPane.showMessageDialog(frame, "Selecting New Piece");
                for(int row=0; row<8;row++){
                    for(int col=0; col<8;col++){
                        boardCellArray[row][col].removeAll();
                        boardCellArray[row][col].revalidate();
                        boardCellArray[row][col].repaint();
                    }
                }
            }

            //How we can add pieces once we have correct input
            if (selectedPiece.equals("rook")){
                placeImage(boardCellArray, row, col, "images/rook.jpeg");
            }else if (selectedPiece.equals("queen")){
                placeImage(boardCellArray, row, col, "images/queen.png");
            }
    
        });
        movePieceButton.addActionListener(e -> {
            // Implement move piece logic here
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
