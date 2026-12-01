package Chesspieces;

import Chesspieces.chessInterface.Enums;
public class Pawn extends Figure{
	public Pawn(Enums.ColorType color, Enums.LocationX x, int y) {
        super(color,x,y);
    }

	@Override
	public boolean moveTo(Enums.LocationX x, int y) {
	    try {
	        boolean isValid;
	        
	        if (this.color == Enums.ColorType.WHITE) {
	            // white pieces keep the x position and move up one row
	            isValid = (this.x.ordinal() == x.ordinal() && (this.y + 1) == y);
	        } else {
	            // black pieces keep the x position the same and move DOWN one row
	            isValid = (this.x.ordinal() == x.ordinal() && (this.y - 1) == y);
	        }

	        // If the move fails the check, throw the custom exception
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
        return "The "+this.color+ " Pawn is at "+ this.x + this.y;
    }
}