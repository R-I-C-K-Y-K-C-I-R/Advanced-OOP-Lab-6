package Chesspieces;

import Chesspieces.chessInterface.IntFigure;
import Chesspieces.chessInterface.Enums;

/**
 * Abstract class with some implementation to inherit to all chess pieces.
 * Holds the color and position fields, moveTo is left for each piece to implement.
 * Lab 6 adds getters and a position setter so a piece remembers where it moved.
 *
 * @author Ismael Renova and Ricardo Carranza
 * @version 1.1.0
 * @since 2026-10-30
 *
 * Change Log:
 * 2026-12-01 - Added getX, getY, getColor and setPosition for the Lab 6 GUI
 */
public abstract class Figure implements IntFigure{
    /** Color of the piece (WHITE or BLACK). */
    protected Enums.ColorType color;
    /** Row position of the piece (1-8). */
    protected int y;
    /** Column position of the piece (A-H). */
    protected Enums.LocationX x;

    /**
     * Constructor of Figure that fills out the fields shared by all pieces.
     * @param color color of piece
     * @param x column
     * @param y row
     */
    public Figure(Enums.ColorType color, Enums.LocationX x, int y) {
        this.color = color;
        this.y = y;
        this.x = x;
    }

    /**
     * Returns the column the piece is currently on.
     * @return column (A-H)
     */
    public Enums.LocationX getX() {
        return x;
    }

    /**
     * Returns the row the piece is currently on.
     * @return row (1-8)
     */
    public int getY() {
        return y;
    }

    /**
     * Returns the color of the piece.
     * @return WHITE or BLACK
     */
    public Enums.ColorType getColor() {
        return color;
    }

    /**
     * Updates the piece's position after a valid move, so the next move
     * is checked from the new position (Lab 2 style movement).
     * @param x new column
     * @param y new row
     */
    public void setPosition(Enums.LocationX x, int y) {
        this.x = x;
        this.y = y;
    }

}
