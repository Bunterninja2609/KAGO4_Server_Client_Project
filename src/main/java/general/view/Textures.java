package general.view;

import KAGO_framework.view.DrawTool;
import clientside.control.ProgramController;

import java.awt.image.BufferedImage;

public class Textures {
    public static Textures INSTANCE = new Textures();
    private BufferedImage[] waterTextures;
    private BufferedImage[] fireTextures;

    private BufferedImage[] helicopterTextures;
    private BufferedImage[] missileTextures;
    private BufferedImage planeTexture;
    private BufferedImage preGameTexture;

    private BufferedImage aircraftCarrierTexture;
    private BufferedImage destroyerTexture;
    private BufferedImage helipadTexture;
    private BufferedImage gunshipTexture;
    private Textures() {
        INSTANCE = this;
        waterTextures = new BufferedImage[]{
                DrawTool.getNewImage("Water 0.png"),
                DrawTool.getNewImage("Water 1.png"),
                DrawTool.getNewImage("Water 2.png"),
                DrawTool.getNewImage("Water 3.png")
        };
        fireTextures = new BufferedImage[]{
                DrawTool.getNewImage("Fire 1.png"),
                DrawTool.getNewImage("Fire 2.png"),
        };
        helicopterTextures = new BufferedImage[]{
                DrawTool.getNewImage("AttackAnimations/Helicopter 0.png"),
                DrawTool.getNewImage("AttackAnimations/Helicopter 1.png"),
                DrawTool.getNewImage("AttackAnimations/Helicopter 2.png")
        };
        missileTextures = new BufferedImage[]{
                DrawTool.getNewImage("AttackAnimations/Missile 0.png"),
                DrawTool.getNewImage("AttackAnimations/Missile 1.png"),
                DrawTool.getNewImage("AttackAnimations/Missile 2.png"),
        };
        planeTexture = DrawTool.getNewImage("AttackAnimations/Plane 0.png");
        preGameTexture = DrawTool.getNewImage("PreGameUI.png");

        aircraftCarrierTexture = DrawTool.getNewImage("Ships/Aircraft Carrier.png");
        destroyerTexture = DrawTool.getNewImage("Ships/Destroyer.png");
        helipadTexture = DrawTool.getNewImage("Ships/Helipad.png");
        gunshipTexture = DrawTool.getNewImage("Ships/Gunship.png");
    }
    public BufferedImage getWaterTexture() {
        return waterTextures[(int)((ProgramController.getWorldTimer()*10)%4)];
    }
    public BufferedImage getFireTexture() {
        return fireTextures[(int)((ProgramController.getWorldTimer()*20)%2)];
    }
    public BufferedImage getHelicopterTexture() {
        return helicopterTextures[(int)((ProgramController.getWorldTimer()*12)%2)];
    }
    public BufferedImage getMissileTexture() {
        return missileTextures[(int)((ProgramController.getWorldTimer()*20)%2)];
    }
    public BufferedImage getPlaneTexture() {
        return planeTexture;
    }
    public BufferedImage getPreGameTexture() {
        return preGameTexture;
    }
    public BufferedImage getAircraftCarrierTexture() {
        return aircraftCarrierTexture;
    }
    public BufferedImage getDestroyerTexture() {
        return destroyerTexture;
    }
    public BufferedImage getHelipadTexture() {
        return helipadTexture;
    }
    public BufferedImage getGunshipTexture() {
        return gunshipTexture;
    }

}
