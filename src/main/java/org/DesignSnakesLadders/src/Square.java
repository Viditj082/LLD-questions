import java.util.ArrayList;
import java.util.List;

public class Square {

    public int number;
    public Integer offset = number ;
    public SquareType squareType;
    public List<Piece> pieces = new ArrayList<>();

    public Square(int number) {
        this.number = number;
    }

    public Square(int number, Integer offset) {
        this.number = number;
        this.offset = offset;
    }

    public void addPiece(Piece piece) {
        pieces.add(piece);
    }
    public void removePiece(Piece piece)
    {
        for(Piece p: pieces)
        {
            if(p.equals(piece)) {
                pieces.remove(p);
                break;
            }
        }
    }
}
