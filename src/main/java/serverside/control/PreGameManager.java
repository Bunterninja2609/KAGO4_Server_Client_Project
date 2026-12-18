package serverside.control;

import KAGO_framework.model.abitur.datenstrukturen.List;
import general.model.PreGameCell;
import general.model.Sector;

public class PreGameManager {
    private final ServerController controller;
    private final GameServer server;

    private volatile int subgridCount;
    private volatile int subgridWidth;
    private volatile int subgridHeight;

    private List<PreGameCell>[] receivedSubgrids;
    private Sector[][] gameGrid;

    public PreGameManager(int subgridCount, int subgridWidth, int subgridHeight){
        this.controller = ServerController.Instance;
        this.server = controller.getServer();
        this.subgridCount = subgridCount;
        this.receivedSubgrids = new List[subgridCount];
        this.subgridWidth = subgridWidth;
        this.subgridHeight = subgridHeight;
    }

    public void receiveSubgrids(List<PreGameCell>[] subgrids){
        // TODO bekommene subgrids an reveivedSubgrids anheften
        // Methode, die überprüft, ob alle Player Subgrids versendet haben, absonsten (?)
        // gameGrid erstellen (Algorithmus)
    }

}
