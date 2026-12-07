package clientside.view;


import KAGO_framework.model.GraphicalObject;
import KAGO_framework.view.DrawTool;
import clientside.control.ProgramController;
import general.Config;
import general.model.Player;

import java.awt.*;

public class ClientUI extends GraphicalObject {
    public ClientUI() {
        width = Config.WINDOW_WIDTH;
        height = Config.WINDOW_HEIGHT;
    }
    @Override
    public void draw(DrawTool drawTool) {
        drawTool.setCurrentColor(new Color(76, 147, 161));
        drawTool.drawFilledRectangle(0, 0, getWidth(), getHeight());
        debugDraw(drawTool, 10, 10);
    }
    private void debugDraw(DrawTool drawTool, double x, double y) {
        double margin = 10;
        double lineHeight = 12;
        drawTool.setCurrentColor(new Color(44, 83, 122));
        drawTool.drawRectangle(x, y, 200, margin * 2 + lineHeight * 4);
        if(Config.IS_SERVER){
            drawTool.drawText(x + margin, y + lineHeight + margin, "Client + Server");
        }else{
            drawTool.drawText(x + margin, y + lineHeight + margin, "Client");
        }
        drawTool.drawText(x + margin, y + 2*lineHeight + margin, Config.SERVER_IP);
        drawTool.drawText(x + margin, y + 3*lineHeight + margin, "" + Config.SERVER_PORT);
        drawTool.drawText(x + margin, y + 4*lineHeight + margin, Config.USERNAME);

    }
    private void drawPlayers(DrawTool drawTool, double x, double y) {
        double margin = 10;
        double lineHeight = 12;

        for(int pIndex = 0; pIndex < 10; pIndex++){
            Player p = new Player();//TODO: Player should be chosen from list of connected Players
            drawTool.setCurrentColor(new Color(255, 0, 0));
            if (p == ProgramController.Instance.getPlayer()){
                drawTool.setCurrentColor(new Color(255, 179, 0));
                drawTool.drawText(x + margin, y + (pIndex+1)*lineHeight + margin, p.getName());
            }
        }
    }
}
