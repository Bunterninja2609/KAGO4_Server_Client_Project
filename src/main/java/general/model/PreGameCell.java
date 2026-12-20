package general.model;

import KAGO_framework.view.DrawTool;
import general.view.Textures;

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
    public void setIsVertical(boolean isVertical){
        this.isVertical = isVertical;
    }

    public void draw(DrawTool drawTool, double offsetX, double offsetY, double size) {

        switch (shipType){
            case GUNSHIP -> drawTool.drawImageToMaybeFlipped(Textures.INSTANCE.getGunshipTexture(), (x - offsetX) * size, (y - offsetY) * size, size, size,  !isVertical);
            case HELIPAD -> drawTool.drawImageToMaybeFlipped(Textures.INSTANCE.getHelipadTexture(), (x - offsetX) * size, (y - offsetY) * size, size, size*2,  !isVertical);
            case DESTROYER -> drawTool.drawImageToMaybeFlipped(Textures.INSTANCE.getDestroyerTexture(), (x - offsetX) * size, (y - offsetY) * size, size, size*3,  !isVertical);
            case AIRCRAFT_CARRIER -> drawTool.drawImageToMaybeFlipped(Textures.INSTANCE.getAircraftCarrierTexture(), (x - offsetX) * size, (y - offsetY) * size, size, size*4,  !isVertical);
        }

    }
}
