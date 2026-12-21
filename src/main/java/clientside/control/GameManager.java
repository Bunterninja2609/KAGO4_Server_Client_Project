package clientside.control;

import clientside.view.BattleGridRepresentation;
import clientside.view.ClientUI;
import general.model.Attack;
import general.model.Player;
import general.model.Sector;
import general.model.network.UserData;
import general.network.NetworkCode;

public class GameManager {
    private Player playerAtTurn;

    private Sector launchSector;
    private Sector targetSector;

    private Sector[][] battleGrid;

    private boolean isAtTurn;
    private Attack selectedAttackType;

    private int bufferedAttackX;
    private int bufferedAttackY;
    private Attack bufferedAttack;

    private int launchX, launchY;
    private int targetX, targetY;
    private boolean won;
    private boolean lost;

    public GameManager(Sector[][] grid) {

        battleGrid = grid;

    }
    public void startRound() {
        if(UserData.of(playerAtTurn) == ProgramController.Instance.getClient().getSelf()){
            isAtTurn = true;
        }else{
            isAtTurn = false;
        }

    }
    public void hit(int x, int y) {
        x = Math.clamp(x, 0, battleGrid.length - 1);
        y = Math.clamp(y, 0, battleGrid[0].length - 1);
        battleGrid[x][y].setHit(true);
        makeVisible(x, y);
    }
    public void makeVisible(int x, int y) {
         x = Math.clamp(x, 0, battleGrid.length-1);
         y = Math.clamp(y, 0, battleGrid[0].length-1);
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
        System.out.println("Player " + ProgramController.Instance.getClient().getSelf().username() + " took turn");
        //TODO send turn to server (start point, end point, attackType, payloadType);
        byte payloadType = 0;
        System.out.println("Attack sent on clientside");
        if(launchSector.canLaunchHelicopter() && attack.isUsesHelicopter()){
            payloadType = 0;
        } else if (launchSector.canLaunchMissiles() && attack.isUsesMissile()) {
            payloadType = 1;
        }else {
            payloadType = 2;
        }
        ProgramController.Instance.getClient().send(NetworkCode.CLIENT_TAKE_TURN, launchX, launchY, targetX, targetY, attack, payloadType);
        launchSector = null;
        targetSector = null;
    }
    public void chooseLaunchSector(Sector sector) {
        launchSector = sector;
    }
    public void chooseTargetSector(Sector targetSector) {
        this.targetSector = targetSector;
    }
    public void chooseLaunchCoords(int x, int y) {
        launchX = x;
        launchY = y;
    }
    public void chooseTargetCoords(int x, int y) {
        targetX = x;
        targetY = y;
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
        System.out.println("[Client] recieved and buffered attack");
        this.bufferedAttack = attack;
        this.bufferedAttackX = x;
        this.bufferedAttackY = y;
    }
    public void setPlayerAtTurn(Player player) {
        System.out.println("[Client] Player " + player.getName() + " at turn");
        this.playerAtTurn = player;
        if(UserData.of(playerAtTurn).id() == ProgramController.Instance.getClient().getSelf().id()){
            isAtTurn = true;
        }else {
            isAtTurn = false;
        }
    }
    public Player getPlayerAtTurn() {
        return playerAtTurn;
    }

    public Attack getSelectedAttackType() {
        if(selectedAttackType == null) return Attack.PRECISION_STRIKE;
        return selectedAttackType;
    }

    public void setSelectedAttackType(Attack selectedAttackType) {
        this.selectedAttackType = selectedAttackType;
    }
    public void lose(){
        lost = true;
    }
    public void win(){
        won = true;
    }
    public boolean isWon() {
        return won;
    }
    public boolean isLost() {
        return lost;
    }

}
