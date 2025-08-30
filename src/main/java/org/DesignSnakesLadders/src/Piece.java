public class Piece {

    public String pieceId;
    public int currentPosition = 0;

    public Piece(String pieceId) {
        this.pieceId = pieceId;
    }
    public void setPosition(int position)
    {
        this.currentPosition = position;
    }

    @Override
    public String toString() {
        return "Piece{" +
                "pieceId='" + pieceId + '\'' +
                ", currentPosition=" + currentPosition +
                '}';
    }
}
