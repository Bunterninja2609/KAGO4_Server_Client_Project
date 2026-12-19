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
        this.subgridWidth = subgridWidth;
        this.subgridHeight = subgridHeight;
        this.receivedSubgrids = new List[subgridCount];
    }

    public void receiveSubgrids(String pClientIP, int pClientPort, List<PreGameCell>[] newSubgrids){
        List<Player> players = server.getPlayers();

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

        Sector[][] gameGrid = createGameGrid();
        controller.startGame(gameGrid);
    }

    /**
     * Generates a playable game grid by converting the received PreGameCell-subgrids into Sector-subgrids and distributing them randomly across the game grid.
     */
    private Sector[][] createGameGrid(){
        /*
        IDEE:
        Es gibt je Subgrid ein Rechteck, dass 10% breiter und höher ist, als ein Subgrid.
        Die Rechtecke werden im ganzen Grid gleichmäßig angeordnet, mit jeweils einem Sektor Abstand in alle Seiten.
        Jedes Subgrid wird zufällig in eines der Rechtecke platziert.
        Für das Platzieren gibt es eine eigene Methode, die die PreGameCells ausließt, die Schiffe erkennt und ins grid einfügt und den Rest als Wasser lässt.
        Durch den Array receivedSubgrids iterieren und Daten konvertieren, bis alle Subgrids null sind.
        Zum Schluss das game grid an alle Clients schicken und Game starten.
        */




        return new Sector[1][1]; // TODO return the correct game grid
    }

}
