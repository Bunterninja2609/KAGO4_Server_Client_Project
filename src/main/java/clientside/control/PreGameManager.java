package clientside.control;

import KAGO_framework.model.abitur.datenstrukturen.List;
import general.model.PreGameCell;
import general.model.ShipType;
import general.network.NetworkCode;

public class PreGameManager {
    private final ProgramController programController;

    private volatile int subgridAmount;
    private volatile int subgridWidth;
    private volatile int subgridHeight;

    private int destroyersCounter;
    private int helipadCounter;
    private int gunshipCounter;
    private int aircraft_carrierCounter;

    private List<PreGameCell>[] subgrids;

    public PreGameManager(ProgramController programController) {
        this.programController = programController;
    }

    public void setSubgridSize(int count, int width, int height) {
        System.out.println("Setting subgrid size " + count + " x " + width + " x " + height);
        this.subgridAmount = count;
        this.subgridWidth = width;
        this.subgridHeight = height;
    }

    public void setShipTypesAmount(int destroyers, int helipdad, int gunship, int aircraft_carrier){
        System.out.println("Setting ShipTypes amount: " + destroyers + " destroyers (2) " + helipdad +
                " helipad (3) " + gunship + " gunship (3) " + aircraft_carrier + " aircraft_carrier (4)");
        this.destroyersCounter = destroyers;
        this.helipadCounter = helipdad;
        this.gunshipCounter = gunship;
        this.aircraft_carrierCounter = aircraft_carrier;
    }

    /**
     * Adds or updates a PreGameCell in a subgrid. <br><br>
     * INFO: For ships only the top left cell is filled with information, for minimizing the pre game data exchange.
     * The server knows the needed length and visualization for the shipTypes. Only the shipType and direction is needed. <br><br>
     * ATTENTION: The UI mustn't do errors when setting cells, e.g. a new ship can't begin inside another <br>
     * and when moving a ship the old cell needs to be deleted with deleteCell()
     * @param subgridIndex the selected subgrid starting with 0 and ending with subgridCount-1
     * @param x the x-coordinate starting with 0 and ending with subgridWidth-1
     * @param y the y-coordinate starting with 0 and ending with subgridHeight-1
     * @param shipType the type of ship which is placed here
     * @param isVertical whether the ship is directed horizontally (false) or vertically (true)
     */
    public void setCell(int subgridIndex, int x, int y, ShipType shipType, boolean isVertical){
        // Clamping the parameters to the possible intervall
        subgridIndex = Math.clamp(subgridIndex, 0, subgridAmount -1);
        x = Math.clamp(x, 0, subgridWidth-1);
        y = Math.clamp(y, 0, subgridHeight-1);

        PreGameCell cell = findCell(subgridIndex, x, y);
        // Adding a new cell
        if (cell == null){
            if(getAvailableShips(shipType) > 0){
                PreGameCell newCell = new PreGameCell(x, y, shipType, isVertical);
                if (subgrids == null) subgrids = new List[subgridAmount];
                if (subgrids[subgridIndex] == null) subgrids[subgridIndex] = new List();
                subgrids[subgridIndex].append(newCell);

                switch(shipType){
                    case ShipType.DESTROYER -> destroyersCounter--;
                    case ShipType.HELIPAD -> helipadCounter--;
                    case ShipType.GUNSHIP -> gunshipCounter--;
                    case ShipType.AIRCRAFT_CARRIER -> aircraft_carrierCounter--;
                }
            }



        } else {
            // Update cell's data
            cell.setShipType(shipType);
            cell.setIsVertical(isVertical);
        }


    }

    public void deleteCell(int subgridIndex, int x, int y){
        if (subgrids == null) return;
        if (subgridIndex < 0 || subgridIndex >= subgrids.length) throw new IllegalArgumentException("Gefragtes subgridIndex für findCell() existiert nicht.");

        List<PreGameCell> subgrid = subgrids[subgridIndex];
        if (subgrid == null) return;
        subgrid.toFirst();
        while (subgrid.hasAccess()){
            if (subgrid.getContent().getX() == x && subgrid.getContent().getY() == y) {
                switch(subgrid.getContent().getShipType()){
                    case ShipType.DESTROYER -> destroyersCounter++;
                    case ShipType.HELIPAD -> helipadCounter++;
                    case ShipType.GUNSHIP -> gunshipCounter++;
                    case ShipType.AIRCRAFT_CARRIER -> aircraft_carrierCounter++;
                }
                subgrid.remove();
                break;
            }
            else subgrid.next();
        }
    }

    public PreGameCell findCell(int subgridIndex, int x, int y){
        if (subgrids == null) return null;
        if (subgridIndex < 0 || subgridIndex >= subgrids.length) throw new IllegalArgumentException("Gefragtes subgridIndex für findCell() existiert nicht.");

        List<PreGameCell> subgrid = subgrids[subgridIndex];
        if (subgrid == null) return null;
        subgrid.toFirst();
        while (subgrid.hasAccess()){
            if (subgrid.getContent().getX() == x && subgrid.getContent().getY() == y) return subgrid.getContent();
            subgrid.next();
        }
        return null;
    }

    public List<PreGameCell>[] getSubgrids(){return subgrids;}
    public List<PreGameCell> getSubgridByIndex(int subgridIndex){
        if(subgrids == null) return null;
        return subgrids[subgridIndex];
    }
    public int getAvailableShips(ShipType shipType){
        switch (shipType){
            case ShipType.DESTROYER: return destroyersCounter;
            case ShipType.HELIPAD: return helipadCounter;
            case ShipType.GUNSHIP: return gunshipCounter;
            case ShipType.AIRCRAFT_CARRIER: return aircraft_carrierCounter;
            default: return 0;
        }
    }

    /**
     * Gets called by the UI when user finishes with designing all subgrids and confirms.
     */
    public void sendSubgrids(){
        if (subgrids == null) throw new RuntimeException(subgridAmount + " subgrids need to be designed before sending them to the host. Currently there are none designed.");
        programController.getClient().send(NetworkCode.CLIENT_SEND_SUBGRIDS, (Object) subgrids);
    }
}