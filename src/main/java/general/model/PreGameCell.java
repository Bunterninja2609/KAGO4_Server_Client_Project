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
    public void setIsVertical(boolean isVertical){this.isVertical = isVertical;}

    public void draw(DrawTool drawTool, double offsetX, double offsetY, double size) {
        if(isVertical){
            switch (shipType){
                case GUNSHIP -> drawTool.drawImageToSize(Textures.INSTANCE.getGunshipTexture(), (x - offsetX) * size, (y - offsetY) * size, size, size);
                case HELIPAD -> drawTool.drawImageToSize(Textures.INSTANCE.getHelipadTexture(), (x - offsetX) * size, (y - offsetY) * size, size, size * 2);
                case DESTROYER -> drawTool.drawImageToSize(Textures.INSTANCE.getDestroyerTexture(), (x - offsetX) * size, (y - offsetY) * size, size, size * 3);
                case AIRCRAFT_CARRIER -> drawTool.drawImageToSize(Textures.INSTANCE.getAircraftCarrierTexture(), (x - offsetX) * size, (y - offsetY) * size, size, size * 4);
            }
        }else{
            System.out.println("Hey its me, rotateity");
            //TODO Irgendwie 90° Drehen
            switch (shipType){
                case GUNSHIP -> drawTool.drawImageToSize(Textures.INSTANCE.getGunshipTexture(), (x - offsetX) * size, (y - offsetY) * size, size, size);
                case HELIPAD -> drawTool.drawImageToSize(Textures.INSTANCE.getHelipadTexture(), (x - offsetX) * size, (y - offsetY) * size, size * 2, size );
                case DESTROYER -> drawTool.drawImageToSize(Textures.INSTANCE.getDestroyerTexture(), (x - offsetX) * size, (y - offsetY) * size, size * 3, size);
                case AIRCRAFT_CARRIER -> drawTool.drawImageToSize(Textures.INSTANCE.getAircraftCarrierTexture(), (x - offsetX) * size, (y - offsetY) * size, size * 4, size);
            }
        }
    }
}
