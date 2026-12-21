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
        if(player != null) System.out.println("[Sector] PlayerID " + player.getiD());
        if(player != null) System.out.println("[Sector] PlayerID from self " + ProgramController.Instance.getClient().getSelf().id());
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

    }
    public Sector() {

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
        if (player != null && player.getiD() == ProgramController.Instance.getClient().getSelf().id()) {

            visible = true;
        }
        dt.setLineWidth((int)(tileSize/32));
        //dt.drawRectangle(x, y, tileSize);
        dt.drawImageToSize(Textures.INSTANCE.getWaterTexture(), (int)x, (int)y, tileSize, tileSize, 0);

        dt.setCurrentColor(new Color(31, 122, 255));
        dt.drawRectangle(x, y, tileSize, tileSize);

        if(!visible){
            dt.setCurrentColor(new Color(70, 75, 82, 110));
            dt.drawFilledRectangle(x, y, tileSize, tileSize);
        }else if(isShip){
            BufferedImage dText = Textures.INSTANCE.getShipTexture(texture);
            if(dText != null){
                //dt.drawImageToSize(dText, (int)x, (int)y, tileSize, tileSize);
                /*dt.drawTransformedImage(
                        dText,
                        (int)x, (int)y,
                        isVertical ? -90 : 0,
                        tileSize/dText.getWidth(), tileSize/dText.getHeight() // TODO @Joshi: so richtig, bei transformed?
                );
                */
                dt.drawImageToMaybeFlipped(dText, (int)x, (int)y, tileSize, tileSize, !isVertical);
            }
        }
        if(hit){//&& !destroyed && isShip){
            if(isShip){
                dt.drawImageToSize(Textures.INSTANCE.getFireTexture(), (int)x, (int)y, tileSize, tileSize, 0);
            }
            else{
                dt.setCurrentColor(new Color(255, 255, 255, 176));
                dt.setLineWidth((int)(tileSize/16));
                dt.drawCircle(x + tileSize/2, y + tileSize/2, tileSize/2-tileSize/16);
                dt.drawFilledCircle(x + tileSize/2, y + tileSize/2, tileSize/4);
            }
        }

    }
}
