package serverside.control;

import KAGO_framework.model.abitur.datenstrukturen.List;
import general.Config;
import general.model.PreGameCell;
import general.model.Sector;
import general.model.Player;

import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;

import static java.lang.Math.sqrt;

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
        Es gibt je Subgrid ein Rechteck, dass 20% breiter und höher ist, als ein Subgrid.
        Die Rechtecke werden im ganzen Grid gleichmäßig angeordnet, mit jeweils einem Sektor Abstand in alle Seiten.
        Jedes Subgrid wird zufällig in eines der Rechtecke platziert.
        Für das Platzieren gibt es eine eigene Methode, die die PreGameCells ausließt, die Schiffe erkennt und ins grid einfügt und den Rest als Wasser lässt.
        Durch den Array receivedSubgrids iterieren und Daten konvertieren, bis alle Subgrids null sind.
        Zum Schluss das game grid an alle Clients schicken und Game starten.
        */

        // Anzahl der Rechtecke muss eine Quadratzahl sein, also nach oben auffüllen
        int xAndYAmountOfRectangles = (int)(Math.sqrt(Config.SUBGRIDS_AMOUNT)) + 1;
        int nextSquareNumber = (int)Math.pow(xAndYAmountOfRectangles,2);
        int amountAddedSubgrids = nextSquareNumber - Config.SUBGRIDS_AMOUNT;

        // Ggf. zusätzliche leere Subgrids einfügen
        List<PreGameCell>[] subgridArray = new List[receivedSubgrids.length + amountAddedSubgrids];
        for (int i = receivedSubgrids.length; i < subgridArray.length; i++){
            subgridArray[i] = new List<PreGameCell>();
        }

        // Subgrids schuffeln
        for (int i = subgridArray.length - 1; i > 0; i--){
            int j = ThreadLocalRandom.current().nextInt(0, i + 1);
            List<PreGameCell> tmp = subgridArray[i];
            subgridArray[i] = subgridArray[j];
            subgridArray[j] = tmp;
        }

        // Array in Liste umwandeln, da einfacher Objekte rauszunehmen
        List<List<PreGameCell>> subgridList = new List();
        for (List<PreGameCell> subgrid : subgridArray) subgridList.append(subgrid);
        subgridArray = null;

        // Alle PreGameCell-Subgrids in Sector[][]-Subgrids konvertieren
        List<Sector[][]> sectorSubgridList = new List();
        subgridList.toFirst();
        while(subgridList.hasAccess()){
            sectorSubgridList.append(convertSubgrid(subgridList.getContent()));
            subgridList.next();
        }
        subgridList = null;

        // Leeres gameGrid mit den richtigen Maßen erstellen
        int rectangleWidth = (int)1.2 * Config.SUBGRID_WIDTH +1;
        int rectangleHeight = (int)1.2 * Config.SUBGRID_HEIGHT +1;
        int borderingEmptySectors = xAndYAmountOfRectangles -1;

        int gameGridWidth = rectangleWidth * xAndYAmountOfRectangles + borderingEmptySectors;
        int gameGridHeight = rectangleHeight * xAndYAmountOfRectangles + borderingEmptySectors;

        Sector[][] gameGrid = new Sector[gameGridWidth][gameGridHeight];

        // Iterativ alle Rechtecke befüllen mit subgrids, wobei ihre Position im Rechteck random ist

        // TODO Befüllung implementieren

        return new Sector[1][1]; // TODO return the correct game grid
    }

    /**
     * Converts the PreGameCell-Subgrid to a Sector-Subgrid
     * @return the converted subgrid, which can be used for the game grid
     */
    private Sector[][] convertSubgrid(List<PreGameCell> list){
        // TODO Konvertierung implementieren

        return new Sector[1][1]; // TODO return the correct subgrid
    }

}
