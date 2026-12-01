package Chesspieces;

public class InvalidMoveException extends Exception {
    
    // Default constructor
    public InvalidMoveException() {
        super("Piece can't move to target position.");
    }

    // Constructor that accepts a custom error message
    public InvalidMoveException(String message) {
        super(message);
    }
}