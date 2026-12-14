package clientside.view;

import KAGO_framework.model.InteractiveGraphicalObject;
import KAGO_framework.view.DrawTool;
import general.Config;
import general.view.Textures;

import javax.swing.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;

public class ClientPregameUI extends InteractiveGraphicalObject {
    private int selectedShip = 0;
    @Override
    public void update(double dt) {
        selectedShip %= 4;
    }
    @Override
    public void draw(DrawTool drawTool) {
        drawTool.drawImageToSize(Textures.INSTANCE.getPreGameTexture(), 0, 0, Config.WINDOW_WIDTH, Config.WINDOW_HEIGHT);
        drawShips(drawTool, 12*16*3,16*3);
    }
    public void drawShips(DrawTool drawTool,double dx, double dy){
        double s = 3;
        /*

        drawTool.drawImageToSize(Textures.INSTANCE.getAircraftCarrierTexture(), dx, dy, 32*s, 128*s);
        drawTool.drawImageToSize(Textures.INSTANCE.getDestroyerTexture(), dx+32*s, dy, 32*s,96*s);
        drawTool.drawImageToSize(Textures.INSTANCE.getHelipadTexture(), dx+32*s, dy + 96*s, 32*s,64*s);
        drawTool.drawImageToSize(Textures.INSTANCE.getGunshipTexture(), dx, dy + 128*s, 32*s,32*s);
         */
        switch (selectedShip) {
            case 3:
                drawTool.drawImageToSize(Textures.INSTANCE.getAircraftCarrierTexture(), dx, dy, 32*s, 128*s);
            break;
            case 2:
                drawTool.drawImageToSize(Textures.INSTANCE.getDestroyerTexture(), dx, dy, 32*s,96*s);
            break;
            case 1:
                drawTool.drawImageToSize(Textures.INSTANCE.getHelipadTexture(), dx, dy + 32*s, 32*s,64*s);
            break;
            case 0:
                drawTool.drawImageToSize(Textures.INSTANCE.getGunshipTexture(), dx, dy + 64*s, 32*s,32*s);
            break;
        }
    }
    @Override
    public void keyPressed(int keyCode) {
        if (keyCode == KeyEvent.VK_E) {
            selectedShip ++;
        }else if (keyCode == KeyEvent.VK_Q) {
            selectedShip --;
            if (selectedShip < 0) {
                selectedShip = 3;
            }
        } else if (keyCode == KeyEvent.VK_ENTER) {
            //TODO Player Ready
        }
    }
    @Override
    public void mousePressed(MouseEvent e){
        if (e.getButton() == MouseEvent.BUTTON1) {
            //TODO place ship
        } else if (e.getButton() == MouseEvent.BUTTON2) {
            //TODO delete ship
        }

    }
}
