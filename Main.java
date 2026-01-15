/**
* Main.java
*
* @author Deep Patel
*
* REMARKS: This program is a simplified version of chess where
* the user plays against an AI with different difficulties on
* an 8 x 8 board created in the terminal
*/
public class Main {
    public static void main(String[] args){
        GameDisplay display = new TextGameDisplay();
        ChessGameLogic logic = new ChessGameLogic(display);
        logic.playGame();

        System.out.println();
        System.out.println("End of Processing");
    }
}
