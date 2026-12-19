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
     * Adds or updates a PreGameCell in a subgrid. <br><br>
     * INFO: For ships only the top left cell is filled with information, for minimizing the pre game data exchange.
     * The server knows the needed length and visualization for the shipTypes. Only the shipType and direction is needed. <br><br>
     * ATTENTION: The UI mustn't do errors when setting cells, e.g. a new ship can't begin inside another <br>
     * and when moving a ship the old cell needs to be deleted with deleteCell()
     * @param subgridNr the selected subgrid starting with 0 and ending with subgridCount-1
     * @param x the x-coordinate starting with 0 and ending with subgridWidth-1
     * @param y the y-coordinate starting with 0 and ending with subgridHeight-1
     * @param shipType the type of ship which is placed here
     * @param isVertical whether the ship is directed horizontally (false) or vertically (true)
     */
    public void setCell(int subgridNr, int x, int y, ShipType shipType, boolean isVertical){
        // Clamping the parameters to the possible intervall
        subgridNr = Math.clamp(subgridNr, 0, subgridCount);
        x = Math.clamp(x, 0, subgridWidth);
        y = Math.clamp(y, 0, subgridHeight);

        PreGameCell cell = findCell(subgridNr, x, y);
        if (cell == null){
            // Adding a new cell
            PreGameCell newCell = new PreGameCell(x, y, shipType, isVertical);
            if (subgrids[subgridNr] == null) subgrids[subgridNr] = new List();
            subgrids[subgridNr].append(newCell);
        } else {
            // Update cell's data
            cell.setShipType(shipType);
            cell.setIsVertical(isVertical);
        }
    }

    public void deleteCell(int subgridNr, int x, int y){
        List<PreGameCell> subgrid = subgrids[subgridNr];
        if (subgrid == null) return;
        subgrid.toFirst();
        while (subgrid.hasAccess()){
            if (subgrid.getContent().getX() == x && subgrid.getContent().getY() == y) subgrid.remove();
            subgrid.next();
        }
    }

    private PreGameCell findCell(int subgridNr, int x, int y){
        List<PreGameCell> subgrid = subgrids[subgridNr];
        if (subgrid == null) return null;
        subgrid.toFirst();
        while (subgrid.hasAccess()){
            if (subgrid.getContent().getX() == x && subgrid.getContent().getY() == y) return subgrid.getContent();
            subgrid.next();
        }
        return null;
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