/**
* Spot.java
*
* @author Deep Patel
*
* REMARKS: This class is used to store information about each tile on the
* board like which piece is on it and the number it is
*/
public class Spot { 
    //Instance variables
    private Piece piece; 
    private int x; 
    private int y; 
  
    //Constructor
    public Spot(int x, int y, Piece piece) 
    { 
        this.setPiece(piece); 
        this.setX(x); 
        this.setY(y); 
    } 
  
    //Get piece
    public Piece getPiece() 
    { 
        return this.piece; 
    } 
  
    //Set piece
    public void setPiece(Piece p) 
    { 
        this.piece = p; 
    } 
  
    //Get row
    public int getX() 
    { 
        return this.x; 
    } 
  
    //Set row
    public void setX(int x) 
    { 
        this.x = x; 
    } 
    
    //Get col
    public int getY() 
    { 
        return this.y; 
    } 
  
    //Set col
    public void setY(int y) 
    { 
        this.y = y; 
    } 
} 