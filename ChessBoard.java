import Chesspieces.chessInterface.Enums;
import Chesspieces.InvalidCoordinateException;
public class ChessBoard implements IntChessBoard{
        // leave the constants as static so they can be referenced inside of the method
        private static final int MAX_ROW = 8;
        private static final int MIN_ROW = 1;

        public ChessBoard(){

        }


        // Returns true if a given position is valid. False otherwise.
        public boolean verifyCoordinate(char x, int y) {
            try {
                // 1. Validate the row bounds (1 to 8)
                if (y < MIN_ROW || y > MAX_ROW) {
                    throw new InvalidCoordinateException("Invalid row (" + y + "): must be between 1 and 8.");
                }

                // 2. Convert character to uppercase string
                String colStr = String.valueOf(x).trim().toUpperCase();

                // 3. Validate column using Enums.LocationX values
                boolean isColValid = false;
                for (Enums.LocationX col : Enums.LocationX.values()) {
                    if (col.name().equals(colStr)) {
                        isColValid = true;
                        break;
                    }
                }

                if (!isColValid) {
                    throw new InvalidCoordinateException("Invalid column (" + x + "): must be between A and H.");
                }

                // If everything is valid
                return true;

            } catch (InvalidCoordinateException e) {
                // Handle the exception inside the method
                System.out.println(e.getMessage());
                return false;
            }
        }
}