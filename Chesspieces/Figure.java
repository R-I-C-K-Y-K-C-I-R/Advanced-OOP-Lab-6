package Chesspieces;

import Chesspieces.chessInterface.IntFigure;
import Chesspieces.chessInterface.Enums;

public abstract class Figure implements IntFigure{
	//Fields
    protected Enums.ColorType color;
    protected int y;
    protected Enums.LocationX x;

   //Constructor
    public Figure(Enums.ColorType color, Enums.LocationX x, int y) {
        this.color = color;
        this.y = y;
        this.x = x;
    }

}