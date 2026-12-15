package serverside.control;

import KAGO_framework.model.abitur.datenstrukturen.List;
import general.model.Attack;
import general.model.Player;
import general.model.Sector;

public class GameManager {
    private Sector[][] battleGrid;
    private Player playerAtTurn;
    private List<Player> players;
    public GameManager() {
        players = ServerController.Instance.getPlayers();
        players.toFirst();
        startRound(players.getContent());
    }
    private void startRound(Player pPlayer) {
        playerAtTurn = pPlayer;
        //TODO notify players whos on turn now
        players.next();
        if(!players.hasAccess()){
            players.toFirst();
        }
    }
    public void hit(int x, int y) {
        battleGrid[x][y].setHit(true);
        //TODO notify owner of hit field
        //TODO move to next player
    }
    public void makeVisible(int x, int y) {
        battleGrid[x][y].setVisible(true);
    }
    public void attack(int x, int y, Attack attack) {
        //TODO send attack to clients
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



    public void takeTurn(int fromX, int fromY, int toX, int toY, Attack attack, byte payloadType) {
        boolean launchSectorHasAbilities = (!attack.isUsesHelicopter() || battleGrid[fromX][fromY].canLaunchHelicopter() && !attack.isUsesPlane() || battleGrid[fromX][fromY].canLaunchPlanes());
        boolean launchSectorIsNotHit = !battleGrid[fromX][fromY].isHit();
        if(launchSectorHasAbilities && launchSectorIsNotHit) {
            attack(toX, toY, attack);
        }else{
            //TODO Notify Player that turn is not valid
        }
    }

}
