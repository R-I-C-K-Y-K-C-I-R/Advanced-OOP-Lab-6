package Chesspieces;

import Chesspieces.chessInterface.Enums;

public class Queen extends Rook{

    // Constructor
    public Queen(Enums.ColorType color, Enums.LocationX x, int y) {
        super(color,x,y);
    }

    // 1. Provide the implementation for the Bishop's movement
    private boolean moveToBishop(Enums.LocationX x, int y){
        int x_diff = Math.abs(this.x.ordinal() - x.ordinal());
        int y_diff = Math.abs(this.y - y);
        // bishop logic checks if the piece moved the same distance along the x and y positons, or a diagonal
        // x_diff > 0 makes sure the piece actually moves (can't "move" to its own square)
        return (x_diff == y_diff) && (x_diff > 0);
    }

    // 2. Override moveTo by using Rook's logic or Bishop's logic
    @Override
    public boolean moveTo(Enums.LocationX x, int y) {
        try {
            // 1. Check if it's a valid Rook move (straight) OR a valid Bishop move (diagonal)
            boolean isValid = super.moveTo(x, y) || moveToBishop(x, y);

            // 2. If it's invalid, throw the custom exception
            if (!isValid) {
                throw new InvalidMoveException();
            }

            return true; // Move is valid

        } catch (InvalidMoveException e) {
            return false;
        }
    } 
    @Override
    public String toString(){
        return "The "+this.color+ " Queen is at "+ this.x + this.y;
    }
}