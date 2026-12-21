package clientside.view;

import KAGO_framework.view.DrawTool;
import general.model.Attack;
import general.view.Textures;

import java.awt.image.BufferedImage;

public class AttackAnimation {
    double sx;
    double sy;
    double tx;
    double ty;
    double cx;
    double cy;
    double lifetime;
    double timer;
    byte launchType;

    /**
     *
     * @param sx
     * @param sy
     * @param tx
     * @param ty
     * @param lifetime
     * @param launchType 0 - Helicopter; 1 - Missile; 2 - Plane
     */
    public AttackAnimation(double sx, double sy, double tx, double ty, double lifetime, byte launchType){
        this.sx = sx;
        this.sy = sy;
        this.tx = tx;
        this.ty = ty;
        this.lifetime = lifetime;
        this.launchType = launchType;
    }
    public void update(double dt) {
        timer += dt;
        //System.out.println("animationTime: " + timer + "s; lifetime: " + lifetime);
        double dx = tx - sx;
        double dy = ty - sy;
        if(timer <= lifetime) {
            cx =  sx + dx * (timer/lifetime);
            cy = sy + dy * (timer/lifetime);
        }
    }
    public void draw(DrawTool drawTool, double ox, double oy, double tilesize) {
        if(timer <= lifetime) {

            BufferedImage image = switch (launchType) {
                case 0 -> Textures.INSTANCE.getHelicopterTexture();
                case 1 -> Textures.INSTANCE.getMissileTexture();
                case 2 -> Textures.INSTANCE.getPlaneTexture();
                default -> Textures.INSTANCE.getFireTexture();
            };
            double dx = tx - sx;
            double dy = ty - sy;
            double r = Math.toDegrees(Math.atan2(dy, dx));

            drawTool.drawImageToSize(image, (cx - ox) * tilesize, (cy - oy) * tilesize, tilesize, tilesize, r-90);
        }
    }
    public boolean isFinished() {
        return timer >= lifetime;
    }
}
