/**
* Piece.java
*
* @author Deep Patel
*
* REMARKS: This is an abstract class to store the different types of chess pieces
* and the information needed by all the pieces
*/

public abstract class Piece {
    //Instance variable
    private boolean myPiece = false;

    //Constructor
    public Piece(boolean piece){
        myPiece = piece;
    }

    //Return which team the piece belongs to (AI or player)
    public boolean getWhosePiece(){
        return myPiece;
    }

    //Set who a piece belongs to 
    public void setWhosePiece(boolean piece){
        piece = myPiece;
    }

    //Method to check if a pieces move is valid
    public abstract boolean isValidMove(Board board, Move move);
}
