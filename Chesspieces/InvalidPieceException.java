package Chesspieces;

public class InvalidPieceException extends Exception {
    
    // Default constructor
    public InvalidPieceException() {
        super("Invalid piece name entered.");
    }

    // Constructor that accepts a custom error message
    public InvalidPieceException(String message) {
        super(message);
    }
}