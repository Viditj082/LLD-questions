import java.util.List;

public class GameStrategy {

    public static int getNextPosition(Piece piece, List<Square> squares, int diceRoll) {

        int currentPosition = piece.currentPosition;
        int nextPosition = currentPosition + diceRoll;

        // Check if the next position exceeds the board size
        if (nextPosition >= Board.size) {
            return currentPosition; // Stay in the same position
        }

        // Get the square at the next position
        Square nextSquare = squares.get(nextPosition - 1);

        // If it's a snake or ladder, adjust the position accordingly
        if (nextSquare.squareType!=null) {
            nextPosition = nextSquare.offset - 1;
        }
        return nextPosition;
    }

    public static void movePiece(Piece piece, Square square)
    {
        piece.currentPosition = square.number - 1;
        square.addPiece(piece);
    }

}
