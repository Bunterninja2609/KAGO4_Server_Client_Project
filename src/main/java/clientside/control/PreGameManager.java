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

    /**
     * Adds or updates a PreGameCell in a subgrid. <br>
     * Info: For ships only the top left cell is filled with information, for minimizing the pre game data exchange. <br>
     * The server knows the needed length and visualization for the shipTypes. Only the shipType and direction is needed.
     * @param subgrid the selected subgrid starting with 0 and ending with subgridCount-1
     * @param x the x-ccordinate starting with 0 and ending with subgridWidth-1
     * @param y the y-ccordinate starting with 0 and ending with subgridHeight-1
     * @param shipType the type of ship which is placed here
     * @param isVertical whether the ship is directed horizontally (false) or vertically (true)
     */
    public void setCell(int subgrid, int x, int y, ShipType shipType, boolean isVertical){
        // Clamping the parameters to the possible intervall
        int subgridNr = Math.clamp(subgrid, 0, subgridCount);
        int xCoord = Math.clamp(x, 0, subgridWidth);
        int yCoord = Math.clamp(y, 0, subgridHeight);

        // Searching for the cell, in case it exists in the list already
        // ATTENTION: The UI mustn't do errors when setting cells, as a new ship can't begin inside another
        /*subgrids[subgridNr].toFirst();
        while (subgrids[subgridNr].hasAccess()){
            if (subgrids[subgridNr].getContent)
        }*/
        // TODO Case update cell implementieren

        // Adding a new cell
        PreGameCell newCell = new PreGameCell(xCoord, yCoord, shipType, isVertical);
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