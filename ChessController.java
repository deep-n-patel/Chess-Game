/**
* ChessController.java
*
* @author Deep Patel
*
* REMARKS: This interface manages the game logic and
* controls how the game is played
*/

public interface ChessController {
    public boolean movePiece(Move move);
    public void reset();
    public void playGame();
    }