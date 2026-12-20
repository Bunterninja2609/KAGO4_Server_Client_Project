package clientside.view;


import KAGO_framework.model.GraphicalObject;
import KAGO_framework.model.InteractiveGraphicalObject;
import KAGO_framework.view.DrawTool;
import clientside.control.ProgramController;
import general.Config;
import general.model.Attack;
import general.model.Player;
import general.model.network.UserData;

import java.awt.*;
import java.awt.event.KeyEvent;

public class ClientUI extends InteractiveGraphicalObject {
    public ClientUI() {
        width = Config.WINDOW_WIDTH;
        height = Config.WINDOW_HEIGHT;
    }
    @Override
    public void draw(DrawTool drawTool) {


        debugDraw(drawTool, 10, 10);
        //drawPlayers(drawTool, 210, 10);
        drawWhosAtTurn(drawTool,width/2, 0);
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
        //ProgramController.Instance.getPlayers().toFirst();
        int pIndex = 0;
        for(UserData uD : ProgramController.Instance.getClient().getUsers()){
            //Player p = ProgramController.Instance.getPlayers().getContent();
            drawTool.setCurrentColor(new Color(255, 0, 0));
            if (uD == ProgramController.Instance.getClient().getSelf()){
                drawTool.setCurrentColor(new Color(255, 179, 0));
            }
            drawTool.drawText(x + margin, y + (pIndex+1)*lineHeight + margin, "" + uD.username());

            //ProgramController.Instance.getPlayers().next();
            pIndex++;
        }
    }
    private void drawWhosAtTurn(DrawTool drawTool, double x, double y) {
        double w = 150;
        double h = 16;
        double m = 2;
        drawTool.setCurrentColor(new Color(255, 255, 255));
        drawTool.drawFilledRectangle(x-w/2, y, w, h);
        drawTool.setCurrentColor(new Color(0, 0, 0));
        if(ProgramController.Instance.getGameManager().isAtTurn()){
            drawTool.drawText(x - w/2+m, y+h-m, "Its your turn!");
        }else{
            drawTool.drawText(x - w/2+m, y+h-m, "Its " + ProgramController.Instance.getGameManager().getPlayerAtTurn() +"'s turn!");
        }
    }
    private void drawAttacks(DrawTool drawTool, double x, double y) {
        double margin = 10;
        double lineHeight = 12;
        drawTool.setCurrentColor(new Color(44, 83, 122));
        drawTool.drawRectangle(x, y, 200, margin * 2 + lineHeight * 4);
        int i = 0;
        for(Attack a : Attack.values()){

        }
    }
    @Override
    public void keyPressed(int keyCode){
        if(ProgramController.Instance.getGameManager().isAtTurn()){
            if(keyCode == KeyEvent.VK_ESCAPE){
                ProgramController.Instance.getGameManager().chooseLaunchSector(null);
                ProgramController.Instance.getGameManager().chooseTargetSector(null);
            }else if(keyCode == KeyEvent.VK_ENTER){
                if(ProgramController.Instance.getGameManager().getLaunchSector() != null && ProgramController.Instance.getGameManager().getTargetSector() != null){
                    ProgramController.Instance.getGameManager().takeTurn(ProgramController.Instance.getGameManager().getSelectedAttackType());
                }
            }else if(keyCode == KeyEvent.VK_1){
                ProgramController.Instance.getGameManager().setSelectedAttackType(Attack.PRECISION_STRIKE);
            }else if(keyCode == KeyEvent.VK_2){
                ProgramController.Instance.getGameManager().setSelectedAttackType(Attack.QUICK_STRIKE);
            }else if(keyCode == KeyEvent.VK_3){
                ProgramController.Instance.getGameManager().setSelectedAttackType(Attack.RECONNAISSANCE);
            }else if(keyCode == KeyEvent.VK_4){
                ProgramController.Instance.getGameManager().setSelectedAttackType(Attack.CARPET_BOMB);
            }else if(keyCode == KeyEvent.VK_5){
                ProgramController.Instance.getGameManager().setSelectedAttackType(Attack.NUKE);
            }
        }
    }

}
