package general.model;

import KAGO_framework.view.DrawTool;
import clientside.control.ProgramController;
import general.view.Textures;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Sector {
    private Player player;
    private boolean hit;
    private boolean destroyed;
    private boolean visible; // nicht für Server benötigt

    private String texture; //TODO implement as Bytes // dann auch convertSubgrid() in PreGameManager serverside anpassen
    private boolean isShip;
    private boolean isVertical;

    private boolean canLaunchPlanes;
    private boolean canLaunchMissiles;
    private boolean canLaunchHelicopter;

    public Sector(Player player, boolean isShip, String texture, boolean isVertical, boolean canLaunchPlanes, boolean canLaunchMissiles, boolean canLaunchHelicopter) {
        this.player = player;
        this.hit = false;
        this.destroyed = false;
        this.visible = false;
        this.isShip = isShip;
        this.texture = texture;
        this.isVertical = isVertical;
        this.canLaunchPlanes = canLaunchPlanes;
        this.canLaunchMissiles = canLaunchMissiles;
        this.canLaunchHelicopter = canLaunchHelicopter;
        if (player != null && player.getiD() == ProgramController.Instance.getClient().getSelf().id()) {
            // TODO @Joshi mögliche Fehlerquelle bei Instanziierung wenn es auf dem Server läuft (?)
            /*
            * WARNUNG von Gemini:
            * Client-Singleton im Server-Code (Sector.java):
            * Im Konstruktor greifst du auf ProgramController.Instance.getClient().getSelf().id() zu.
            * Läuft convertSubgrid() auf dem Server, droht eine NullPointerException (oder falsche visible-Flags).
            */
            visible = true;
        }
    }
    public Sector(boolean onlyWater) {
        // TODO @Joshi falls es Attribute gibt (visible?), die für Wasser extra gesetzt werden müssen, dann bitte machen
        //  Ansonsten müsste Wasser sowieso gezeichnet werden und die booleans sind schon false
    }


    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public boolean isHit() {
        return hit;
    }
    public void setHit(boolean hit) {
        this.hit = hit;
    }

    public boolean isDestroyed() {
        return destroyed;
    }

    public void setDestroyed(boolean destroyed) {
        this.destroyed = destroyed;
    }

    public boolean isVisible() {
        return visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }
/*
    public BufferedImage getTexture() {
        return texture;
    }

    public void setTexture(BufferedImage texture) {
        this.texture = texture;
    }

 */

    public boolean isShip() {
        return isShip;
    }

    public void setShip(boolean ship) {
        isShip = ship;
    }

    public boolean canLaunchPlanes() {
        return canLaunchPlanes;
    }

    public void setCanLaunchPlanes(boolean canLaunchPlanes) {
        this.canLaunchPlanes = canLaunchPlanes;
    }

    public boolean canLaunchMissiles() {
        return canLaunchMissiles;
    }

    public void setCanLaunchMissiles(boolean canLaunchMissiles) {
        this.canLaunchMissiles = canLaunchMissiles;
    }

    public boolean canLaunchHelicopter() {
        return canLaunchHelicopter;
    }

    public void setCanLaunchHelicopter(boolean canLaunchHelicopter) {
        this.canLaunchHelicopter = canLaunchHelicopter;
    }

    public void draw(DrawTool dt, double x, double y, double tileSize) {

        //dt.drawRectangle(x, y, tileSize);
        dt.drawImageToSize(Textures.INSTANCE.getWaterTexture(), (int)x, (int)y, tileSize, tileSize);

        dt.setCurrentColor(new Color(31, 122, 255));
        dt.drawRectangle(x, y, tileSize, tileSize);
        if(hit){//&& !destroyed && isShip){
            dt.drawImageToSize(Textures.INSTANCE.getFireTexture(), (int)x, (int)y, tileSize, tileSize);
        }
        if(!visible){
            dt.setCurrentColor(new Color(70, 75, 82, 110));
            dt.drawFilledRectangle(x, y, tileSize, tileSize);
        }else if(isShip){
            BufferedImage dText = Textures.INSTANCE.getShipTexture(texture);
            if(dText != null){
                //dt.drawImageToSize(dText, (int)x, (int)y, tileSize, tileSize);
                dt.drawTransformedImage(
                        dText,
                        (int)x, (int)y,
                        isVertical ? -90 : 0,
                        tileSize/dText.getWidth(), tileSize/dText.getHeight() // TODO @Joshi: so richtig, bei transformed?
                );
            }
        }

    }
}
