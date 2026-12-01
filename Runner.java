import java.util.Scanner;
import Chesspieces.chessInterface.Enums;
import Chesspieces.InvalidPieceException;
import Chesspieces.InvalidColorException;
import Chesspieces.Pawn;
import Chesspieces.Rook;
import Chesspieces.Knight;
import Chesspieces.Queen;
import Chesspieces.King;
import Chesspieces.Bishop;
import Chesspieces.Figure;

/**
 * Holds the chess piece object, constructor, attributes, setters and getters, valid check
 * 
 * @author Ian Bautista Ambriz & Ricardo Carranza
 * @version 1.0.0
 * @since 2026-09-19
 * 
 * Change Log:
 * 2026-09-19 - Set up class and did skeleton
 * 2026-09-22 - Worked on simple implementations without error handling
 * 2026-09-28 - Finished error handling and looping
 * 2026-09-29 - Refactor Runner.java for improved input handling. Added functionality for enumerated column positions and prohibiting user from repeating chesspiece types..
 */
public class Runner{
    //We necessarily don't need this method for Lab 6 since piece is selected with dropdown.
    public static Enums.PieceType checkPieceName(Scanner scan) {
        Enums.PieceType piece = null;

        while (piece == null) {
            try {
                System.out.print("Enter piece name (e.g., PAWN, ROOK, KNIGHT): ");
                String input = scan.nextLine().trim().toUpperCase();

                // Check if input matches any constant in the enum
                boolean isValid = false;
                for (Enums.PieceType type : Enums.PieceType.values()) {
                    if (type.name().equals(input)) {
                        isValid = true;
                        break;
                    }
                }

                // If not valid, throw custom exception
                if (!isValid) {
                    throw new InvalidPieceException("Not a valid chess piece: " + input);
                }

                // If valid, assign it
                piece = Enums.PieceType.valueOf(input);

            } catch (InvalidPieceException e) {
                System.out.println(e.getMessage() + ", try again.");
            }
        }

        return piece;
    }
    public static Enums.ColorType checkPieceColor(Scanner scan) {
        Enums.ColorType color = null;

        while (color == null) {
            try {
                System.out.print("Enter piece color (e.g., WHITE, BLACK): ");
                String input = scan.nextLine().trim().toUpperCase();

                // 1. Check if the input matches any constant in ColorType
                boolean isValid = false;
                for (Enums.ColorType type : Enums.ColorType.values()) {
                    if (type.name().equals(input)) {
                        isValid = true;
                        break;
                    }
                }

                // 2. If it's not valid, throw your custom exception
                if (!isValid) {
                    throw new InvalidColorException("Not a valid color: " + input);
                }

                // 3. Convert and assign once verified
                color = Enums.ColorType.valueOf(input);

            } catch (InvalidColorException e) {
                System.out.println(e.getMessage() + ", try again.");
            }
        }

        return color;
    }

    // Main runner method just calls user input
    public static void main(String[] args){
        ChessBoard board = new ChessBoard();
        Scanner scan = new Scanner(System.in);
        // per lab specifications, the user must input 6 chesspieces
        Figure[] array = new Figure[6];
        // read user input and fill chesspiece array

        // run six times to fill array
        for (int i = 0; i < 6; i++){
            Enums.PieceType piece = null;
            piece = checkPieceName(scan);

            // ask for a color, keep looping until the user types WHITE or BLACK
            Enums.ColorType color = null;
            color = checkPieceColor(scan);

            // ask for a starting position, keep looping until it is actually on the board
            int startRow = 0;
            char startCol ='a';
            boolean validStart = false;
            while (!validStart){
                System.out.println("Enter starting column (a-h):");
                startCol = scan.nextLine().trim().toUpperCase().charAt(0);
                System.out.println("Enter starting row (1-8):");
                try {
                    startRow = Integer.parseInt(scan.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Row must be a number, try again");
                    continue; // will allow it to remain in the while loop but break out of this iteration
                }

                // calls within board for increased usability
                validStart = board.verifyCoordinate(startCol, startRow);
                if (!validStart){
                    System.out.println("That position is off the board, try again");
                }
            }
            Enums.LocationX startColEnum = Enums.LocationX.valueOf(String.valueOf(startCol).toUpperCase());
            // at this point the input is cleaned so we can create the chesspiece
            // add to array, inheritance will take care of calling the correct method
            switch (piece){
                case PAWN:
                    array[i] = new Pawn(color, startColEnum, startRow);
                    break;
                case ROOK:
                    array[i] = new Rook(color, startColEnum, startRow);
                    break;
                case QUEEN:
                    array[i] = new Queen(color, startColEnum, startRow);
                    break;
                case KING:
                    array[i] = new King(color, startColEnum, startRow);
                    break;
                case KNIGHT:
                    array[i] = new Knight(color, startColEnum, startRow);
                    break;
            }

            System.out.println("Sucessfully created piece " + (i + 1));
        }

        // now that all 6 pieces exist, ask for a target position and validate move for each piece
        char targetCol = 'a';
        int targetRow = 0;
        boolean validTarget = false;
        while (!validTarget){
            System.out.println("Enter target column (a-h):");
            targetCol = scan.nextLine().trim().toUpperCase().charAt(0);
            System.out.println("Enter target row (1-8):");
            try {
                targetRow = Integer.parseInt(scan.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Row must be a number, try again");
                continue; // will allow it to remain in the while loop but break out of this iteration
            }

            // calls within board for increased usability
            validTarget = board.verifyCoordinate(targetCol, targetRow);
            if (!validTarget){
                System.out.println("That position is off the board, try again");
            }
        }
        Enums.LocationX targetColEnum = Enums.LocationX.valueOf(String.valueOf(targetCol).toUpperCase());

        for (int i = 0; i < array.length; i++){
            Figure current = array[i];

            // late binding, java calls the isValid method on the chesspieces and figures out which version to use
            boolean result = current.moveTo(targetColEnum, targetRow);
            if (result){
                System.out.println(current.toString()+". It can move to target position.");
            }else{
                System.out.println(current.toString()+". It cannot move to target position.");
            }
        }

        scan.close();
    }
}