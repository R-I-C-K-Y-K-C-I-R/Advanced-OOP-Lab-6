package Chesspieces;

import Chesspieces.chessInterface.Enums;
public class King extends Queen{
	public King(Enums.ColorType color, Enums.LocationX x, int y) {
        super(color,x,y);
    }

    @Override
    public boolean moveTo(Enums.LocationX x, int y) {
        try {
		    // 1. Check if it's a valid queen move AND strictly within 1 square
		    boolean isValid = super.moveTo(x, y) 
		                      && Math.abs(this.x.ordinal() - x.ordinal()) <= 1 
		                      && Math.abs(this.y - y) <= 1;

		    // 2. If the move fails the check, throw the custom exception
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
        return "The "+this.color+ " King is at "+ this.x + this.y;
    }
}