package Chesspieces;

import Chesspieces.chessInterface.Enums;
public class Rook extends Figure{
	public Rook(Enums.ColorType color, Enums.LocationX x, int y) {
        super(color,x,y);
    }

	@Override
	public boolean moveTo(Enums.LocationX x, int y) {
	    try {
	        boolean sameColumn = (this.x.ordinal() == x.ordinal());
	        boolean sameRow = (this.y == y);
	        
	        // Must be on the same row or column, AND cannot be the exact same spot
	        boolean isValid = (sameColumn || sameRow) && !(sameColumn && sameRow);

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
        return "The "+this.color+ " Rook is at "+ this.x + this.y;
    }
}