package serverside.control;

import KAGO_framework.model.abitur.datenstrukturen.List;
import general.model.PreGameCell;
import general.model.Sector;
import general.model.Player;
import general.model.ShipType;

import java.util.LinkedHashMap;
import java.util.concurrent.ThreadLocalRandom;

public class PreGameManager {
    private final ServerController controller;
    private final GameServer server;

    private volatile int subgridAmount;
    private volatile int subgridWidth;
    private volatile int subgridHeight;

    private List<SubgridWrapper> receivedSubgrids;
    private List<PlayerRecord> playerRecords;

    private int subgridsCounter;

    private record SubgridWrapper(Player player, List<PreGameCell> subgrid){}

    private record PlayerRecord(Player player, boolean sentSubgrids){
        private PlayerRecord witherSent(){
            return new PlayerRecord(this.player, true);
        }
    }

    public PreGameManager(int subgridAmount, int subgridWidth, int subgridHeight){
        this.controller = ServerController.Instance;
        this.server = controller.getServer();

        this.subgridAmount = subgridAmount;
        this.subgridWidth = subgridWidth;
        this.subgridHeight = subgridHeight;
        this.receivedSubgrids = new List<SubgridWrapper>();

        // Create list with a record for each player for keeping track of who sent in subgrids
        List<Player> players = server.getPlayers();
        playerRecords = new List<PlayerRecord>();
        players.toFirst();
        while (players.hasAccess()){
            playerRecords.append(new PlayerRecord(players.getContent(), false));
            players.next();
        }
    }

    public void receiveSubgrids(String pClientIP, int pClientPort, List<PreGameCell>[] newSubgrids){
        Player player = server.getPlayer(pClientIP, pClientPort);
        if (player == null) throw new IllegalArgumentException("Unbekannter Spieler: " + pClientIP + ":" + pClientPort);
        if (newSubgrids.length > subgridAmount) throw new IllegalArgumentException(
                "Mehr Subgrids übergeben als erlaubt von IP: " + pClientIP + ", port: " + pClientPort + ", Player.ID: " + player.getiD()
        );

        // Add new subgrids to reveivedSubgrids
        for (int i = 0; i < newSubgrids.length; i++){
            receivedSubgrids.append(new SubgridWrapper(player, newSubgrids[i]));
            subgridsCounter++;
        }

        // Update the player's record
        PlayerRecord record = null;
        playerRecords.toFirst();
        while(playerRecords.hasAccess()){
            if (playerRecords.getContent().player.getiD() == player.getiD()){
                playerRecords.setContent(playerRecords.getContent().witherSent());
                break;
            }
            playerRecords.next();
        }

        // Check whether all players have sent their subgrids and the game grid is ready to be generated
        playerRecords.toFirst();
        while(playerRecords.hasAccess()){
            if (playerRecords.getContent().sentSubgrids == true) playerRecords.next();
            else return;
        }

        // Call for creating a game grid and call for starting the game/ sending it to the clients
        Sector[][] gameGrid = createGameGrid();
        controller.startGame(gameGrid);
    }

    /**
     * Generates a playable game grid by converting the received PreGameCell-subgrid-wrappers into Sector[][]-subgrids
     * and distributing them randomly across the game grid.
     */
    private Sector[][] createGameGrid(){
        /*
        IDEE:
        Es gibt je Subgrid ein Rechteck (Slot), dass 20% breiter und höher ist, als ein Subgrid.
        Die Rechtecke werden im ganzen Grid gleichmäßig angeordnet, mit jeweils einem Sector Abstand in alle Seiten.
        Jedes Subgrid wird zufällig in eines der Rechtecke mit einer zufälligen Verschiebung im Rechteck selbst platziert.
        Die Subgrids werden vom Format SubgridWrapper(Player, List<PreGameCell>) in Sector[][] konvertiert. Dabei werden Schiffe platziert, der Rest mit Wasser befüllt.
        Zum Schluss das gameGrid an alle Clients schicken und Game starten.
        */

        // Anzahl der Slot-Rechtecke muss eine Quadratzahl sein weil Spielfeld quadratisch sein soll, also Anzahl nach oben mit leeren Subgrids auffüllen
        int slotsPerSide = (int) Math.ceil(Math.sqrt(subgridsCounter));
        int totalSlots = (int) Math.pow(slotsPerSide, 2);
        int paddingSubgridCount = totalSlots - subgridsCounter;

        // Ggf. zusätzliche leere Subgrids einfügen
        for (int i = 0; i < paddingSubgridCount; i++){
            receivedSubgrids.append(new SubgridWrapper(null,new List<PreGameCell>()));
            subgridsCounter++;
        }

        // Liste in Array umwandeln fürs leichtere Schuffeln
        SubgridWrapper[] subgridArray = new SubgridWrapper[subgridsCounter];
        int index = 0;
        receivedSubgrids.toFirst();
        while (receivedSubgrids.hasAccess()){
            subgridArray[index] = receivedSubgrids.getContent();
            receivedSubgrids.next();
            index++;
        }
        receivedSubgrids = null;

        // Subgrids schuffeln
        for (int i = subgridArray.length - 1; i > 0; i--){
            int j = ThreadLocalRandom.current().nextInt(0, i + 1);
            SubgridWrapper tmp = subgridArray[i];
            subgridArray[i] = subgridArray[j];
            subgridArray[j] = tmp;
        }

        // Leeres gameGrid mit den richtigen Maßen erstellen
        int slotWidth = (int)(1.2 * subgridWidth) +1;
        int slotHeight = (int)(1.2 * subgridHeight) +1;
        int totalBorders = slotsPerSide -1; // Empty water-Sectors as borders between slots

        int gameGridWidth = slotWidth * slotsPerSide + totalBorders;
        int gameGridHeight = slotHeight * slotsPerSide + totalBorders;

        Sector[][] gameGrid = new Sector[gameGridWidth][gameGridHeight];

        // Alle Subgrids konvertieren und einfügen ins gameGrid

        // --------- ↓ Mit KI verbessert Anfang ---------

        // jitter = Schwankung der Position im Slot für mehr Zufall
        int maxJitterX = slotWidth - subgridWidth;   // Max. Verschiebung im Slot nach rechts
        int maxJitterY = slotHeight - subgridHeight; // Max. Verschiebung im Slot nach unten

        for (int i = 0; i < subgridArray.length; i++) {
            //Berechnung der Zeile und Spalte des Slots (Beispiel siehe Ende der Methode)
            int slotCol = i % slotsPerSide;
            int slotRow = i / slotsPerSide;
            System.out.println("slot col and row: " + slotCol + " " + slotRow);
            // Koordinaten des Slots im gameGrid je nach col und row
            int slotStartX = slotCol * (slotWidth + 1);
            int slotStartY = slotRow * (slotHeight + 1);
            System.out.println("slot start: " + slotStartX + " " + slotStartY);
            // Zufällige Verschiebung im Slot zwischen 0 und maxOffset einschließlich
            int jitterX = ThreadLocalRandom.current().nextInt(maxJitterX + 1);
            int jitterY = ThreadLocalRandom.current().nextInt(maxJitterY + 1);
            System.out.println("jitter: " + jitterX + " " + jitterY);
            // Koordinaten für den Subgrid: Koordinaten des Slots + zufällige Verschiebung im Slot
            int subgridStartX = slotStartX + jitterX;
            int subgridStartY = slotStartY + jitterY;
            System.out.println("subgridstart: " +subgridStartX + " " + subgridStartY);
            // Konvertierung des Subgrids von SubgridWrapper(Player, List<PreGameCell>) zu Sector[][] und einfügen ins gameGrid
            SubgridWrapper wrapper = subgridArray[i];
            Sector[][] convertedSubgrid = convertSubgrid(wrapper);

            for (int cellX = 0; cellX < convertedSubgrid.length; cellX++) {
                for (int cellY = 0; cellY < convertedSubgrid[cellX].length; cellY++) {
                    System.out.println("cellX: " + cellX + " cellY: " + cellY);
                    gameGrid[subgridStartX + cellX][subgridStartY + cellY] = convertedSubgrid[cellX][cellY];
                }
            }
        }

        // --------- ↑ Mit KI verbessert Ende ---------

        return gameGrid;

        /**
         * BEISPIEL der Berechnung für slotCol & slotRow bei slotsPerSide = 3
         * Format für Position des Slots: (slotCol,slotRow)
         *
         * mit i%3 und i/3 erhält man immer die richtige Spalte und Zeile
         * slotRow wird durch den int-cast runtergerundet: z.B. i = 4, (int)4/3 = 1
         *
         * i = 0 -> (0%3,0/3) -> (0,0) (erster Slot)
         * i = 2 -> (2%3,2/3) -> (2,0) (dritter Slot, Zeile zuende)
         * i = 3 -> (3%3,3/3) -> (0,1) (vierter Slot, erster in Zeile 2)
         */
    }

    /**
     * Converts the subgrid from 'SubgridWrapper(Player, List<PreGameCell>)' to 'Sector[][]'
     * @return the converted subgrid, which can be inserted into the gameGrid
     */
    private Sector[][] convertSubgrid(SubgridWrapper wrapper){
        List<PreGameCell> list = wrapper.subgrid;
        Sector[][] subgrid = new Sector[subgridWidth][subgridHeight];

        if (!(list == null)) list.toFirst();
        if (list == null || !list.hasAccess()){ // Leeres Subgrid mit nur Wasser zurückgeben, weil Liste des Subgrids leer ist
            for (int i = 0; i < subgridWidth; i++){
                for (int j = 0; j < subgridHeight; j++){
                    // TODO @Joshi texture = null für Wasser (?)
                    subgrid[i][j] = new Sector();
                }
            }
            return subgrid;
        }

        // Ansonsten Subgrid mit min. einem Schiff erstellen:

        list.toFirst();
        while(list.hasAccess()){
            System.out.println("Test2: " + list.getContent());
            Object cell = list.getContent();
            LinkedHashMap<String, ?> map = (LinkedHashMap<String, ?>) cell;
            boolean isVertical = (boolean) map.get("isVertical");
            double getX = (Double) map.get("x");
            double getY = (Double) map.get("y");

            ShipType ship = ShipType.getShipTypeByName((String) map.get("shipType")); // cell.getShipType();
            if (ship == null) throw new RuntimeException("shipType im PreGameCell leer, d.h. clientside unerlaubterweise PreGameCell ohne Schiff initialisiert");
            String texture = "";
            switch(ship){
                case ShipType.GUNSHIP -> texture = "g";
                case ShipType.HELIPAD -> texture = "h";
                case ShipType.DESTROYER -> texture = "d";
                case ShipType.AIRCRAFT_CARRIER -> texture = "a";
            }

            int shipLength = ship.getCellTypes()[0].length;
            for (int i = 0; i < shipLength; i++){
                boolean canLaunchPlanes = containsAny(ship.getCellTypes()[0][i], (byte) 4, (byte) 6, (byte) 7, (byte) 8, (byte) 9);
                boolean canLaunchMissiles = containsAny(ship.getCellTypes()[0][i], (byte) 3, (byte) 5, (byte) 6, (byte) 9);
                boolean canLaunchHelicopter = containsAny(ship.getCellTypes()[0][i], (byte) 2, (byte) 5, (byte) 7, (byte) 9);
                /*Sector newSector = new Sector(wrapper.player, true, texture+(1+i), cell.getIsVertical(), canLaunchPlanes, canLaunchMissiles, canLaunchHelicopter);
                subgrid[cell.getX() + i*(cell.getIsVertical() ? 0 : 1)][cell.getY() + i*(cell.getIsVertical() ? 1 : 0)] = newSector;*/
                Sector newSector = new Sector(wrapper.player, true, texture+(1+i), isVertical, canLaunchPlanes, canLaunchMissiles, canLaunchHelicopter);
                //TODO EDGE CASE
                subgrid[(int) (getX + i*(isVertical ? 0 : 1))][(int) (getY + i*((boolean) map.get("isVertical") ? 1 : 0))] = newSector;
            }
            list.next();
        }

        // ALle restlichen mit Wasser füllen
        for (int i = 0; i < subgridWidth; i++){
            for (int j = 0; j < subgridHeight; j++){
                // TODO @Joshi texture = null für Wasser (?)
                if (subgrid[i][j] == null) subgrid[i][j] = new Sector();
            }
        }

        return subgrid;
    }

    private boolean containsAny(byte b, byte... targets) {
        for (byte t : targets) if (b == t) return true;
        return false;
    }

}
