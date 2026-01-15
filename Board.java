/**
* Board.java
*
* @author Deep Patel
*
* REMARKS: This class stores and initializes the board on which the
* game is played and which piece is located at which spot
*/

public class Board {
    //Instance variables
    private Spot[][] boxes;

    //Constructor
    public Board() {
        this.boxes = new Spot[8][8];
        this.resetBoard();
    }

    //Returns the position of a box and what piece is in the spot
    public Spot getBox(int x, int y) {
        if (x < 0 || x > boxes.length-1 || y < 0 || y > boxes.length-1) {
            System.out.println("Error");
        }
        return boxes[x][y];
    }

     /**
   * This method is used to get the letter of the piece at a specific location
   * Parameters:
   * int row and col give the position of the piece
   * Returns a char of the symbol of the piece
   */
    public char getSymbol(int row, int col){
        char symbol = ' '; //Empty if no piece on square
        Piece piece = boxes[row][col].getPiece();
        if(piece instanceof Pawn){
            symbol = 'p';
            if(piece.getWhosePiece()){
                symbol = 'P';
            }
        }else if(piece instanceof Rook){
            symbol = 'r';
            if(piece.getWhosePiece()){
                symbol = 'R';
            }
        }else if(piece instanceof Bishop){
            symbol = 'b';
            if(piece.getWhosePiece()){
                symbol = 'B';
            }
        }else if(piece instanceof Knight){
            symbol = 'n';
            if(piece.getWhosePiece()){
                symbol = 'N';
            }  
        }else if(piece instanceof King){
            symbol = 'k';
            if(piece.getWhosePiece()){
                symbol = 'K';
            }
        }else if(piece instanceof Queen){
            symbol = 'q';
            if(piece.getWhosePiece()){
                symbol = 'Q';
            }
        }
        return symbol;
    }

    //Reset the board back to the original position
    public void resetBoard() {
        boxes[0][0] = new Spot(0, 0, new Rook(false));
        boxes[0][1] = new Spot(0, 1, new Knight(false));
        boxes[0][2] = new Spot(0, 2, new Bishop(false));
        boxes[0][3] = new Spot(0, 3, new King(false));
        boxes[0][4] = new Spot(0, 4, new Queen(false));
        boxes[0][5] = new Spot(0, 5, new Bishop(false));
        boxes[0][6] = new Spot(0, 6, new Knight(false));
        boxes[0][7] = new Spot(0, 7, new Rook(false));
        for(int i = 0; i < boxes.length; i++){
            boxes[1][i] = new Spot(1, i, new Pawn(false));
            boxes[6][i] = new Spot(6, i, new Pawn(true));
        }
        boxes[7][0] = new Spot(7, 0, new Rook(true));
        boxes[7][1] = new Spot(7, 1, new Knight(true));
        boxes[7][2] = new Spot(7, 2, new Bishop(true));
        boxes[7][3] = new Spot(7, 3, new King(true));
        boxes[7][4] = new Spot(7, 4, new Queen(true));
        boxes[7][5] = new Spot(7, 5, new Bishop(true));
        boxes[7][6] = new Spot(7, 6, new Knight(true));
        boxes[7][7] = new Spot(7, 7, new Rook(true));
        

        // initialize remaining boxes without any piece
        for (int i = 2; i < 6; i++) {
            for (int j = 0; j < boxes.length; j++) {
                boxes[i][j] = new Spot(i, j, null);
            }
        }
    }
}
