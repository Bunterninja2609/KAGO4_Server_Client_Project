package clientside.control;

import general.model.Attack;
import general.model.Player;
import general.model.Sector;

public class GameManager {
    private ProgramController programController;
    private Player playerAtTurn;
    private Sector[][] battleGrid;

    public GameManager(ProgramController programController, Sector[][] grid) {
        this.programController = programController;
        battleGrid = grid;

    }
    public void startRound() {

    }
    public void hit(int x, int y) {
        battleGrid[x][y].setHit(true);
        makeVisible(x, y);
    }
    public void makeVisible(int x, int y) {
        battleGrid[x][y].setVisible(true);
    }
    public void attack(int x, int y, Attack attack) {
        for (int ix = 0; ix < attack.getPattern().length; ix++) {
            for (int iy = 0; iy < attack.getPattern()[0].length; iy++) {
                int cx = x + ix - attack.getPattern().length/2;
                int cy = y + iy - attack.getPattern().length/2;
                switch(attack.getPattern()[ix][iy]){
                    case 1:
                        makeVisible(cx, cy);
                        break;
                    case 2:
                        hit(cx, cy);
                        break;
                }
            }
        }
    }
    public void takeTurn(int fromX, int fromY, int toX, int toY, Attack attack) {
        //TODO send turn to server
    }

}
