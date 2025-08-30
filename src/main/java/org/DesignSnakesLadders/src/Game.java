import java.util.*;

public class Game {

    public static void main(String[] args) {

        // Initializing Board

        Board board = Board.getBoardInstance();

        List<Square> squares = new ArrayList<>();

        for(int i=0; i<100;i++)
        {
            Square square = new Square(i-1);
            square.squareType = SquareType.NORMAL_SQUARE;
            squares.add(square);
        }
        // Adding Snakes and Ladders

        Snake s1 = new Snake(15, 5);
        Snake s2 = new Snake(17,2);
        Ladder l1 = new Ladder(3, 14);
        Ladder l2 = new Ladder(16, 35);

        squares.set(15, s1);
        squares.set(17, s2);
        squares.set(3, l1);
        squares.set(16, l2);

        // Adding Players

        Piece p1 = new Piece("Player1");
        Piece p2 = new Piece("Player2");
        board.addPlayer(p1);
        board.addPlayer(p2);

        board.assignSquares(squares);

        System.out.println(board.toString());
        // Game Loop

        Dice dice = Dice.getDiceInstance();
        int currentPieceTurn = 0; // Start with the first player

        while(true)
        {
             int diceRoll = dice.roll();
             System.out.println(Board.pieces.get(currentPieceTurn).pieceId + " rolled: " + diceRoll);
             board.executeTurn(diceRoll, currentPieceTurn);
             if(board.isGameFinished()) break;
             currentPieceTurn = (currentPieceTurn + 1)% (Board.pieces.size());

             try{
                 // Simulate a delay for the next turn
                 Thread.sleep(1000);
             } catch (InterruptedException e) {
                 e.printStackTrace();
             }
        }

    }
}
