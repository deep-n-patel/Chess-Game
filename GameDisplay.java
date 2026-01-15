/**
* GameDisplay.java
*
* @author Deep Patel
*
* REMARKS: This interface is used to implement and create the game display for
* playing the chess game
*/

public interface GameDisplay {
    public int promptForOpponentDifficulty(int maxDifficulty);
    public Move promptForMove();
    public void displayBoard(Board board);
    public void summarizeMove(Move move, Board board);
    public void gameOver(int winner);
    public boolean promptPlayAgain();
    }
    