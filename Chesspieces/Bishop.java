package Chesspieces;

import Chesspieces.chessInterface.Enums;

public class Bishop extends Figure{
   //Constructor
    public Bishop(Enums.ColorType color, Enums.LocationX x, int y) {
        super(color,x,y);
    }

	@Override
	public boolean moveTo(Enums.LocationX x, int y) {
	    try {
	        int x_diff = Math.abs(this.x.ordinal() - x.ordinal());
	        int y_diff = Math.abs(this.y - y);
	        
	        // Must be a diagonal move (x_diff == y_diff), AND it must actually move (x_diff > 0)
	        boolean isValid = (x_diff == y_diff) && (x_diff > 0);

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
        return "The "+this.color+ " Bishop is at "+ this.x + this.y;
    }
}