package serverside.control;

import KAGO_framework.model.abitur.datenstrukturen.List;
import general.model.PreGameCell;
import general.model.Sector;
import general.model.Player;

import java.util.Arrays;

public class PreGameManager {
    private final ServerController controller;
    private final GameServer server;

    private volatile int subgridCount;
    private volatile int subgridWidth;
    private volatile int subgridHeight;

    private List<PreGameCell>[] receivedSubgrids;
    private Sector[][] gameGrid;

    private List<SubgridRecord> subgridRecords;

    private record SubgridRecord(Player player, boolean sentSubgrids){
        private SubgridRecord witherSent(){
            return new SubgridRecord(this.player, true);
        }
    }

    public PreGameManager(int subgridCount, int subgridWidth, int subgridHeight){
        this.controller = ServerController.Instance;
        this.server = controller.getServer();
        this.subgridCount = subgridCount;
        this.receivedSubgrids = new List[subgridCount];
        this.subgridWidth = subgridWidth;
        this.subgridHeight = subgridHeight;
    }

    public void receiveSubgrids(String pClientIP, int pClientPort, List<PreGameCell>[] newSubgrids){
        List<Player> players = server.getPlayers();
        if (receivedSubgrids == null) receivedSubgrids = new List[]{};

        if (subgridRecords == null){
            // Create list with a record for each player

            if (players == null) throw new RuntimeException("Playerliste ist null");
            subgridRecords = new List<SubgridRecord>();
            players.toFirst();
            while (players.hasAccess()){
                subgridRecords.append(new SubgridRecord(players.getContent(), false));
                players.next();
            }
        }

        // Concat the newSubgrids with the rest of the receivedSubgrids
        List[] result = Arrays.copyOf(receivedSubgrids, receivedSubgrids.length + newSubgrids.length);
        System.arraycopy(newSubgrids, 0, receivedSubgrids, receivedSubgrids.length, newSubgrids.length);
        receivedSubgrids = result;

        // Update the player's record's sent (of the subgrids) to true
        SubgridRecord record = null;
        subgridRecords.toFirst();
        inner: while(subgridRecords.hasAccess()){
            if (subgridRecords.getContent().player.getIP() == pClientIP && subgridRecords.getContent().player.getPort() == pClientPort){
                subgridRecords.setContent(subgridRecords.getContent().witherSent());
                break inner;
            }
            subgridRecords.next();
        }

        // Check whether all players have sent their subgrids and the game grid is ready to be generated
        subgridRecords.toFirst();
        while(subgridRecords.hasAccess()){
            if (subgridRecords.getContent().sentSubgrids == true) subgridRecords.next();
            else return;
        }

        createGameGrid();
    }

    private void createGameGrid(){

        // TODO Aus receivedSubgrids mit Algorithmus Spielfeld generieren
    }

}
