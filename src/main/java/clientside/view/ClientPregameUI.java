package clientside.view;

import KAGO_framework.model.InteractiveGraphicalObject;
import KAGO_framework.view.DrawTool;
import clientside.control.ProgramController;
import general.Config;
import general.model.ShipType;
import general.view.Textures;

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
        drawTool.drawImageToSize(Textures.INSTANCE.getPreGameTexture(), 0, 0, Config.WINDOW_WIDTH, Config.WINDOW_HEIGHT, 0);
        drawShips(drawTool, 12*16*3,16*3);
    }
    public void drawShips(DrawTool drawTool,double dx, double dy){
        double s = 3;
        int shipAmount = 0;
        switch (selectedShip) {
            case 3:
                shipAmount = ProgramController.Instance.getPreGameManager().getAvailableShips(ShipType.AIRCRAFT_CARRIER);
                drawTool.drawImageToSize(Textures.INSTANCE.getAircraftCarrierTexture(), dx, dy, 32*s, 128*s, 0);
            break;
            case 2:
                shipAmount = ProgramController.Instance.getPreGameManager().getAvailableShips(ShipType.DESTROYER);
                drawTool.drawImageToSize(Textures.INSTANCE.getDestroyerTexture(), dx, dy, 32*s,96*s, 0);
            break;
            case 1:
                shipAmount = ProgramController.Instance.getPreGameManager().getAvailableShips(ShipType.HELIPAD);
                drawTool.drawImageToSize(Textures.INSTANCE.getHelipadTexture(), dx, dy + 32*s, 32*s,64*s, 0);
            break;
            case 0:
                shipAmount = ProgramController.Instance.getPreGameManager().getAvailableShips(ShipType.GUNSHIP);
                drawTool.drawImageToSize(Textures.INSTANCE.getGunshipTexture(), dx, dy + 64*s, 32*s,32*s, 0);
            break;
        }
        drawTool.drawText(dx, dy, "REMAINING: " + shipAmount);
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

    public ShipType getShipType() {
        switch (selectedShip) {
            case 3:
                return ShipType.AIRCRAFT_CARRIER;
                case 2:
                    return ShipType.DESTROYER;
                    case 1:
                        return ShipType.HELIPAD;
                        case 0:
                            return ShipType.GUNSHIP;
        }
        return null;
    }
}
