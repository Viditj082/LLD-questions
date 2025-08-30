import java.util.ArrayList;
import java.util.List;

public class Board {

    public static final int size = 100;
    private static Board board;
    public static List<Square> squares = new ArrayList<>();
    public static List<Piece>pieces = new ArrayList<>();
    public static Board setupBoard(List<Square> s, List<Piece> p){

        squares = s;
        pieces = p;
        return board;
    }

    public static Board getBoardInstance() {
        if(board == null) {
            board = new Board();
            pieces = new ArrayList<>();
            squares = new ArrayList<>();
        }
        return board;
    }

    public Boolean isGameFinished()
    {
        return pieces.stream().anyMatch(piece -> piece.currentPosition == size);
    }

    public Piece getWinnerPiece()
    {
        return pieces.stream().filter(piece -> piece.currentPosition == size)
                     .findFirst()
                     .orElse(null);
    }

    public void addPlayer(Piece piece){
        pieces.add(piece);
    }

    public void assignSquares(List<Square> squares)
    {
        Board.squares = squares;
    }

    public void setSquare(int position, Square square)
    {
         squares.set(position - 1, square);
    }

    public void executeTurn(int diceRoll, int currentPieceTurn)
    {
        System.out.println(pieces.get(currentPieceTurn - 1).toString());
        int nextPosition = GameStrategy.getNextPosition(pieces.get(currentPieceTurn - 1), squares, diceRoll);
        GameStrategy.movePiece(pieces.get(currentPieceTurn), squares.get(nextPosition));
        if(isGameFinished())
        {
            Piece winner = getWinnerPiece();
            System.out.println("Game Finished! Winner is: " + winner.pieceId);
        } else {
            System.out.println("Current Piece: " + pieces.get(currentPieceTurn - 1).pieceId +
                               " moved to position: " + (nextPosition + 1));
        }
    }

}
