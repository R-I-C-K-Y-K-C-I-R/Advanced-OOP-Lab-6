package Chesspieces;

public class InvalidColorException extends Exception {
    
    // Default constructor
    public InvalidColorException() {
        super("Invalid piece color entered.");
    }

    // Constructor that accepts a custom error message
    public InvalidColorException(String message) {
        super(message);
    }
}