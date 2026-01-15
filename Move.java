/**
* Move.java
*
* @author Deep Patel
*
* REMARKS: This class is used to store the move taking place, which includes
* where the piece is moving from to where its moving to, as well as if the move is
* valid and if the user wants to forfeit
*/
public class Move {
    //Instance variables
    private int fromRow;
    private int fromCol;
    private int toRow;
    private int toCol;
    private boolean isValid;
    private boolean isForfeit;
    private Piece piece;
    private Piece prevPiece;

    //Constructor
    Move(int fromRow, int fromCol, int toRow, int toCol, boolean isValid, boolean isForfeit) {
        this.fromRow = fromRow;
        this.fromCol = fromCol;
        this.toRow = toRow;
        this.toCol = toCol;
        this.isValid = isValid;
        this.isForfeit = isForfeit;
        this.piece = null;
        this.prevPiece = null;
    }

    //Get the row piece is moved from
    public int getFromRow(){
        return fromRow;
    }

    //Get col piece is moved from
    public int getFromCol(){
        return fromCol;
    }

    //get row piece is moved to
    public int getToRow(){
        return toRow;
    }

    //get column piece is moved to
    public int getToCol(){
        return toCol;
    }

    //set isValid
    public void setValid(boolean valid){
        isValid = valid;
    }

    //set piece
    public void setPiece(Piece p){
        piece = p;
    }

    //get isValid
    public boolean getValid(){
        return isValid;
    }

    //get isForfeit
    public boolean getForfeit(){
        return isForfeit;
    }

    //get piece
    public Piece getPiece(){
        return piece;
    }

    //set previous piece moved
    public void setPrevPiece(Piece p){
        prevPiece = p;
    }

    //get previous piece
    public Piece getPrevPiece(){
        return prevPiece;
    }

}
