package serverside.control;

import KAGO_framework.model.abitur.datenstrukturen.List;
import clientside.control.ProgramController;
import general.model.Attack;
import general.model.Player;
import general.model.Sector;
import general.model.network.UserData;
import general.network.NetworkCode;

import java.util.Arrays;

public class GameManager {
    private double attackTimer;
    private double attackTime;
    private Sector[][] battleGrid;
    private Player playerAtTurn;
    private List<Player> players;
    public GameManager(Sector[][] battleGrid) {
        attackTimer = -1;
        attackTime = 4;
        players = ServerController.Instance.getPlayers();
        players.toFirst();
        this.battleGrid = battleGrid;
        ServerController.Instance.getServer().sendToPlayers(NetworkCode.SERVER_START_GAME, (Object) battleGrid);
        startRound(players.getContent());
    }
    private void startRound(Player pPlayer) {
        checkWinCondition();
        playerAtTurn = pPlayer;
        ServerController.Instance.getServer().sendToPlayers(NetworkCode.SERVER_SET_TURN, pPlayer);
        System.out.println("[Server] Player " + pPlayer.getName() + " at turn");


    }
    public void hit(int x, int y) {
        x = Math.clamp(x, 0, battleGrid.length - 1);
        y = Math.clamp(y, 0, battleGrid[0].length - 1);
        battleGrid[x][y].setHit(true);
        //TODO notify owner of hit field

    }

    public void update(double dt) {
        if(attackTimer != -1){
            attackTimer += dt;
        }
        if(attackTimer > attackTime){
            players.toFirst();
            while (players.hasAccess()){
                if(playerAtTurn == players.getContent()){
                    break;
                }
                players.next();
            }
            players.next();
            if(!players.hasAccess()){
                players.toFirst();
            }
            startRound(players.getContent());
            attackTimer = -1;
        }
    }

    public void makeVisible(int x, int y) {
        x = Math.clamp(x, 0, battleGrid.length - 1);
        y = Math.clamp(y, 0, battleGrid[0].length - 1);
        battleGrid[x][y].setVisible(true);
    }
    public void attack(int x, int y, Attack attack) {
        System.out.println("[Server] sending attack data to players");
        ServerController.Instance.getServer().sendToPlayers(NetworkCode.SERVER_ATTACK, x, y, attack);
        System.out.println("[Server] calculating attack locally");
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
    private void animateAttack(int sx, int sy, int tx, int ty, byte payloadType) {
        System.out.println("[Server] Starting attack animation");
        ServerController.Instance.getServer().sendToPlayers(NetworkCode.SERVER_ANIMATE_ATTACK, sx, sy, tx, ty, 3.0, payloadType);
    }



    public void takeTurn(int fromX, int fromY, int toX, int toY, Attack attack, byte payloadType) {
        if(attackTimer == -1){
            System.out.println("[Server] turn has been taken");
            boolean launchSectorHasAbilities = (attack.isUsesHelicopter() && battleGrid[fromX][fromY].canLaunchHelicopter()) || (attack.isUsesPlane() && battleGrid[fromX][fromY].canLaunchPlanes()) ||  (attack.isUsesMissile() && battleGrid[fromX][fromY].canLaunchMissiles());
            boolean launchSectorIsNotHit = !battleGrid[fromX][fromY].isHit();
            if(launchSectorHasAbilities && launchSectorIsNotHit) {
                System.out.println("[Server] found turn to be valid");
                attackTimer = 0;
                animateAttack(fromX, fromY, toX, toY, payloadType);
                attack(toX, toY, attack);
            }else{
                //TODO Notify Player that turn is not valid
                System.out.println("[Server] found turn to be invalid");
            }
        }else{
            System.out.println("[Server] turn already taken");
        }

    }
    public void checkWinCondition() {
        System.out.println("[Server] checking win");
        boolean[] lost = new boolean[ServerController.Instance.getServer().getUserData().length];
        Arrays.fill(lost, true);
        for(int i = 0; i < battleGrid.length; i++){
            for(int j = 0; j < battleGrid[0].length; j++){
                if(!battleGrid[i][j].isHit() && battleGrid[i][j].isShip()){
                    lost[UserData.of(battleGrid[i][j].getPlayer()).id()] = false;
                }
            }
        }


        for(int i = 0; i < lost.length; i++) {
            if (lost[i]) {
                System.out.println("[Server] Player " + i + " lost");
                if(getPlayerById(i) != null){
                    String ip = getPlayerById(i).getIP();
                    int port = getPlayerById(i).getPort();
                    ServerController.Instance.getServer().send(ip, port, NetworkCode.SERVER_LOST_GAME, "You lost this battle!");
                    players.remove();
                }

            } else {
                System.out.println("[Server] Player " + i + " not lost");
            }
        }
        players.toFirst();
        int i = 0;
        while (players.hasAccess()){
            i++;
            players.next();
        }
        if(i == 1){
            System.out.println("[Server] Player has won");
            players.toFirst();
            String ip = players.getContent().getIP();
            int port = players.getContent().getPort();
            ServerController.Instance.getServer().send(ip, port, NetworkCode.SERVER_WON_GAME, "You won! But are there really winners in war?");
        }
    }
    private Player getPlayerById(int id) {
        players.toFirst();
        while(players.hasAccess()){
            if(players.getContent().getiD() == id){
                return players.getContent();
            }
            players.next();
        }
        return null;
    }

}
