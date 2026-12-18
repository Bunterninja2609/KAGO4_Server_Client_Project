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

    private BufferedImage destroyedAircraftCarrierTexture;
    private BufferedImage destroyedDestroyerTexture;
    private BufferedImage destroyedHelipadTexture;
    private BufferedImage destroyedGunshipTexture;

    private BufferedImage aircraftCarrierTexture1;
    private BufferedImage aircraftCarrierTexture2;
    private BufferedImage aircraftCarrierTexture3;
    private BufferedImage aircraftCarrierTexture4;

    private BufferedImage destroyerTexture1;
    private BufferedImage destroyerTexture2;
    private BufferedImage destroyerTexture3;

    private BufferedImage helipadTexture1;
    private BufferedImage helipadTexture2;

    private BufferedImage aircraftCarrierTexture1d;
    private BufferedImage aircraftCarrierTexture2d;
    private BufferedImage aircraftCarrierTexture3d;
    private BufferedImage aircraftCarrierTexture4d;

    private BufferedImage destroyerTexture1d;
    private BufferedImage destroyerTexture2d;
    private BufferedImage destroyerTexture3d;

    private BufferedImage helipadTexture1d;
    private BufferedImage helipadTexture2d;

    private BufferedImage gunshipTextured;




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

        destroyedAircraftCarrierTexture = DrawTool.getNewImage("Ships/Destroyed/Aircraft Carrier.png");
        destroyedDestroyerTexture = DrawTool.getNewImage("Ships/Destroyed/Destroyer.png");
        destroyedHelipadTexture = DrawTool.getNewImage("Ships/Destroyed/Helipad.png");
        destroyedGunshipTexture = DrawTool.getNewImage("Ships/Destroyed/Gunship.png");



        aircraftCarrierTexture1 = aircraftCarrierTexture.getSubimage(0,0,32,32);
        aircraftCarrierTexture2 = aircraftCarrierTexture.getSubimage(0,32,32,32);
        aircraftCarrierTexture3 = aircraftCarrierTexture.getSubimage(0,64,32,32);
        aircraftCarrierTexture4 = aircraftCarrierTexture.getSubimage(0,96,32,32);

        destroyerTexture1 = destroyerTexture.getSubimage(0,0,32,32);
        destroyerTexture2 = destroyerTexture.getSubimage(0,32,32,32);
        destroyerTexture3 = destroyerTexture.getSubimage(0,64,32,32);

        helipadTexture1 = helipadTexture.getSubimage(0,0,32,32);
        helipadTexture2 = helipadTexture.getSubimage(0,32,32,32);
        aircraftCarrierTexture1d = destroyedAircraftCarrierTexture.getSubimage(0,0,32,32);
        aircraftCarrierTexture2d = destroyedAircraftCarrierTexture.getSubimage(0,32,32,32);
        aircraftCarrierTexture3d = destroyedAircraftCarrierTexture.getSubimage(0,64,32,32);
        aircraftCarrierTexture4d = destroyedAircraftCarrierTexture.getSubimage(0,96,32,32);
/*
        destroyerTexture1d = destroyedDestroyerTexture.getSubimage(0,0,32,32);
        destroyerTexture2d = destroyedDestroyerTexture.getSubimage(0,32,32,32);
        destroyerTexture3d = destroyedDestroyerTexture.getSubimage(0,64,32,32);

        helipadTexture1d = destroyedHelipadTexture.getSubimage(0,0,32,32);
        helipadTexture2d = destroyedHelipadTexture.getSubimage(0,32,32,32);

 */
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


    public BufferedImage getShipTexture(String tile) {
        if(tile.contains("x")){
            switch (tile.charAt(0)) {
                case 'a':
                    switch (tile.charAt(1)) {
                        case '1':
                            return aircraftCarrierTexture1d;
                        case '2':
                            return aircraftCarrierTexture2d;
                        case '3':
                            return aircraftCarrierTexture3d;
                        case '4':
                            return aircraftCarrierTexture4d;
                    }
                case 'd':
                    switch (tile.charAt(1)) {
                        case '1':
                            return destroyerTexture1d;
                        case '2':
                            return destroyerTexture2d;
                        case '3':
                            return destroyerTexture3d;
                    }
                case 'h':
                    switch (tile.charAt(1)) {
                        case '1':
                            return helipadTexture1d;
                        case '2':
                            return helipadTexture2d;
                    }
                case 'g':
                    return destroyedGunshipTexture;
            }
        }
        switch (tile.charAt(0)) {
            case 'a':
                switch (tile.charAt(1)) {
                    case '1':
                        return aircraftCarrierTexture1;
                        case '2':
                            return aircraftCarrierTexture2;
                            case '3':
                                return aircraftCarrierTexture3;
                                case '4':
                                    return aircraftCarrierTexture4;
                }
            case 'd':
                switch (tile.charAt(1)) {
                    case '1':
                        return destroyerTexture1;
                        case '2':
                            return destroyerTexture2;
                            case '3':
                                return destroyerTexture3;
                }
            case 'h':
                switch (tile.charAt(1)) {
                    case '1':
                        return helipadTexture1;
                        case '2':
                            return helipadTexture2;
                }
            case 'g':
                return gunshipTexture;
        }
        return null;
    }
}
