package Chesspieces;

public class InvalidCoordinateException extends Exception {
    
    // Default constructor
    public InvalidCoordinateException() {
        super("Invalid coordinate entered.");
    }

    // Constructor that accepts a custom error message
    public InvalidCoordinateException(String message) {
        super(message);
    }
}