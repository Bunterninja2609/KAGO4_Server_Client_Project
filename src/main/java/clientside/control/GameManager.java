package clientside.control;

import general.model.Attack;
import general.model.Player;
import general.model.Sector;

public class GameManager {
    private ProgramController programController;
    private Player playerAtTurn;

    private Sector launchSector;
    private Sector targetSector;

    private Sector[][] battleGrid;

    private boolean isAtTurn;

    private int bufferedAttackX;
    private int bufferedAttackY;
    private Attack bufferedAttack;

    public GameManager(ProgramController programController, Sector[][] grid) {
        this.programController = programController;
        battleGrid = grid;

    }
    public void startRound() {
        if(playerAtTurn == ProgramController.Instance.getPlayer()){

            isAtTurn = true;
        }else{
            isAtTurn = false;
        }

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
    public void takeTurn(Attack attack) {
        System.out.println("Player " + ProgramController.Instance.getPlayer().getName() + " took turn");
        //TODO send turn to server (start point, end point, attackType, payloadType);
        launchSector = null;
        targetSector = null;
    }
    public void chooseLaunchSector(Sector sector) {
        launchSector = sector;
    }
    public void chooseTargetSector(Sector targetSector) {
        this.targetSector = targetSector;
    }

    public Sector getLaunchSector() {
        return launchSector;
    }

    public Sector getTargetSector() {
        return targetSector;
    }

    public boolean isAtTurn() {
        return isAtTurn;
    }

    public void executeAttack() {
        attack(bufferedAttackX, bufferedAttackY, bufferedAttack);
    }
    public void bufferAttack(int x, int y, Attack attack) {
        this.bufferedAttack = attack;
        this.bufferedAttackX = x;
        this.bufferedAttackY = y;
    }
}
