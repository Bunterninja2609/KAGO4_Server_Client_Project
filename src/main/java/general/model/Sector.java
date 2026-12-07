package general.model;

import java.awt.image.BufferedImage;

public class Sector {
    private Player player;
    private boolean hit;
    private boolean destroyed;
    private boolean visible; // nicht für Server benötigt

    private BufferedImage texture;
    private boolean isShip;

    private boolean canLaunchPlanes;
    private boolean canLaunchMissiles;
    private boolean canLaunchHelicopter;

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

    public BufferedImage getTexture() {
        return texture;
    }

    public void setTexture(BufferedImage texture) {
        this.texture = texture;
    }

    public boolean isShip() {
        return isShip;
    }

    public void setShip(boolean ship) {
        isShip = ship;
    }

    public boolean isCanLaunchPlanes() {
        return canLaunchPlanes;
    }

    public void setCanLaunchPlanes(boolean canLaunchPlanes) {
        this.canLaunchPlanes = canLaunchPlanes;
    }

    public boolean isCanLaunchMissiles() {
        return canLaunchMissiles;
    }

    public void setCanLaunchMissiles(boolean canLaunchMissiles) {
        this.canLaunchMissiles = canLaunchMissiles;
    }

    public boolean isCanLaunchHelicopter() {
        return canLaunchHelicopter;
    }

    public void setCanLaunchHelicopter(boolean canLaunchHelicopter) {
        this.canLaunchHelicopter = canLaunchHelicopter;
    }
}
