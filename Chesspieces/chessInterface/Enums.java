/**
 * Enums class to hold the chesspiece types and char conversions
 * 
 * 
 * @author Ian Bautista
 * @version 1.0.0
 * @since 22026-09-22
 */
package Chesspieces.chessInterface;
public class Enums {
    public enum PieceType{
        KING,
        QUEEN,
        ROOK,
        BISHOP,
        KNIGHT,
        PAWN
    }
    
    public enum LocationX{
        A,B,C,D,E,F,G,H
    }

    public enum ColorType{
        WHITE,
        BLACK
    }
}
