package general.view;

import KAGO_framework.view.DrawTool;
import clientside.control.ProgramController;

import java.awt.image.BufferedImage;

public class Textures {
    public static Textures INSTANCE = new Textures();
    private BufferedImage[] waterTexture;
    private BufferedImage[] fireTextures;
    private Textures() {
        INSTANCE = this;
        fireTextures = new BufferedImage[]{
                DrawTool.getNewImage("water1.png"),
                DrawTool.getNewImage("water2.png"),
                DrawTool.getNewImage("water3.png")
        };
        fireTextures = new BufferedImage[]{
                DrawTool.getNewImage("fire1.png"),
                DrawTool.getNewImage("fire2.png"),
        };
    }
    public BufferedImage getWaterTexture() {
        return waterTexture[(int)(ProgramController.getWorldTimer()%3)];
    }
    public BufferedImage getFireTexture() {
        return fireTextures[(int)(ProgramController.getWorldTimer()%2)];
    }
}
