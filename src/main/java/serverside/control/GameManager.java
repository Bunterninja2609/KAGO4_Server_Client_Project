package serverside.control;

import KAGO_framework.model.abitur.datenstrukturen.List;
import clientside.control.ProgramController;
import general.model.Attack;
import general.model.Player;
import general.model.Sector;
import general.network.NetworkCode;

public class GameManager {
    private Sector[][] battleGrid;
    private Player playerAtTurn;
    private List<Player> players;
    public GameManager(Sector[][] battleGrid) {
        players = ServerController.Instance.getPlayers();
        players.toFirst();
        this.battleGrid = battleGrid;
        ServerController.Instance.getServer().sendToPlayers(NetworkCode.SERVER_START_GAME, (Object) battleGrid);
        startRound(players.getContent());
    }
    private void startRound(Player pPlayer) {
        playerAtTurn = pPlayer;
        ServerController.Instance.getServer().sendToPlayers(NetworkCode.SERVER_SET_TURN, pPlayer);
        System.out.println("[Server] Player " + pPlayer.getName() + " at turn");

        players.next();
        if(!players.hasAccess()){
            players.toFirst();
        }
    }
    public void hit(int x, int y) {
        x = Math.clamp(x, 0, battleGrid.length - 1);
        y = Math.clamp(y, 0, battleGrid[0].length - 1);
        battleGrid[x][y].setHit(true);
        //TODO notify owner of hit field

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
        System.out.println("[Server] turn has been taken");
        boolean launchSectorHasAbilities = (!attack.isUsesHelicopter() || battleGrid[fromX][fromY].canLaunchHelicopter() && !attack.isUsesPlane() || battleGrid[fromX][fromY].canLaunchPlanes());
        boolean launchSectorIsNotHit = !battleGrid[fromX][fromY].isHit();
        if(launchSectorHasAbilities && launchSectorIsNotHit) {
            System.out.println("[Server] found turn to be valid");
            animateAttack(fromX, fromY, toX, toY, payloadType);
            attack(toX, toY, attack);
        }else{
            //TODO Notify Player that turn is not valid
            System.out.println("[Server] found turn to be invalid");
        }
    }

}
