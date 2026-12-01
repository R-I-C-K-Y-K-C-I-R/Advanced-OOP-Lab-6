package Chesspieces;

import Chesspieces.chessInterface.Enums;
public class Knight extends Figure{
    public Knight(Enums.ColorType color, Enums.LocationX x, int y) {
        super(color,x,y);
    }

	@Override
	public boolean moveTo(Enums.LocationX x, int y) {
        try {
            int x_diff = Math.abs(this.x.ordinal() - x.ordinal());
            int y_diff = Math.abs(this.y - y);

            // Knight moves in an L-shape (2 by 1 or 1 by 2)
            boolean isValid = (x_diff == 2 && y_diff == 1) || (x_diff == 1 && y_diff == 2);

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
        return "The "+this.color+ " Knight is at "+ this.x + this.y;
    }
}