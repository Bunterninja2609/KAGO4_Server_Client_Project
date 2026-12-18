package clientside.control;

import KAGO_framework.model.abitur.datenstrukturen.List;
import general.model.PreGameCell;
import general.model.ShipType;
import general.network.NetworkCode;

public class PreGameManager {
    private final ProgramController programController;

    private volatile int subgridCount;
    private volatile int subgridWidth;
    private volatile int subgridHeight;

    private List<PreGameCell>[] subgrids;

    public PreGameManager(ProgramController programController) {
        this.programController = programController;
    }

    public void setSubgridSize(int count, int width, int height) {
        this.subgridCount = count;
        this.subgridWidth = width;
        this.subgridHeight = height;
    }

    public void addCell(int subgrid, int x, int y, ShipType shipType, boolean isVertical){
        PreGameCell newCell = new PreGameCell(x, y, shipType, isVertical);
        int subgridNr = Math.clamp(subgrid, 0, subgridCount);
        if (subgrids[subgridNr] == null) subgrids[subgridNr] = new List();
        subgrids[subgridNr].append(newCell);
    }

    public List<PreGameCell>[] getSubgrids(){return subgrids;}
    public List<PreGameCell> getSubgridByIndex(int subgridNr){return subgrids[subgridNr];}

    /**
     * Gets called by the UI when user finishes with designing all subgrids and confirms.
     */
    public void sendSubgrids(){
        programController.getClient().send(NetworkCode.CLIENT_SEND_SUBGRIDS, subgrids);
    }
}