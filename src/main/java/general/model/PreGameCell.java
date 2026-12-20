package general.model;

import KAGO_framework.view.DrawTool;

import java.awt.*;

public class PreGameCell {
    private int x;
    private int y;
    private ShipType shipType;
    private boolean isVertical;

    public PreGameCell(int x, int y, ShipType shipType, boolean isVertical){
        this.x = x;
        this.y = y;
        this.shipType = shipType;
        this.isVertical = isVertical;
    }

    public int getX() {return x;}
    public int getY() {return y;}
    public ShipType getShipType() {return shipType;}
    public void setShipType(ShipType shipType){this.shipType = shipType;}
    public boolean getIsVertical() {return isVertical;}
    public void setIsVertical(boolean isVertical){this.isVertical = isVertical;}

}
