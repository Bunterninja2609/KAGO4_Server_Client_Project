package general.view;

import KAGO_framework.view.DrawTool;
import clientside.control.ProgramController;

import java.awt.image.BufferedImage;

public class Textures {
    public static Textures INSTANCE = new Textures();
    private BufferedImage[] waterTextures;
    private BufferedImage[] fireTextures;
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
    }
    public BufferedImage getWaterTexture() {
        return waterTextures[(int)((ProgramController.getWorldTimer()*10)%4)];
    }
    public BufferedImage getFireTexture() {
        return fireTextures[(int)((ProgramController.getWorldTimer()*20)%2)];
    }
}
