package clientside.view;


import KAGO_framework.model.GraphicalObject;
import KAGO_framework.model.InteractiveGraphicalObject;
import KAGO_framework.view.DrawTool;
import clientside.control.ProgramController;
import general.Config;
import general.model.Attack;
import general.model.Player;
import general.model.Sector;
import general.model.network.UserData;
import general.view.Textures;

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
        drawLaunchTypes(drawTool, 10, 100, 32, 32);
        drawAttacks(drawTool, 10, 132);
        drawGameStateOverlay(drawTool);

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
        double margin = 4;
        double lineHeight = 14;
        Sector l = ProgramController.Instance.getGameManager().getLaunchSector();
        if(l == null)return;
        boolean missile = l.canLaunchMissiles();
        boolean helicopter = l.canLaunchHelicopter();
        boolean plane = l.canLaunchPlanes();
        drawTool.setCurrentColor(new Color(44, 83, 122));
        drawTool.drawRectangle(x, y, 200, margin * 2 + lineHeight * 4);
        int i = 0;
        for(Attack a : Attack.values()){

                boolean canLaunch = (a.isUsesMissile() && missile) || (helicopter  && a.isUsesHelicopter()) || (plane && a.isUsesPlane());
                if(canLaunch){
                    drawTool.setCurrentColor(new Color(124, 124, 124, 197));
                    drawTool.drawFilledRectangle(x, y + (lineHeight + margin)*i, 200, lineHeight);
                    drawTool.setCurrentColor(new Color(0, 0, 0, 255));
                    drawTool.drawText(x, y + (lineHeight + margin)*i + lineHeight, "Press " + a.getKeyToPress() + " to select " + a.getName());
                    i++;
                }
        }
    }

    private void drawLaunchTypes(DrawTool drawTool, double x, double y, double indvWidth, double indvHeight) {
        double margin = 10;
        double border = 12;
        drawTool.setCurrentColor(new Color(255, 0, 0));
        if(ProgramController.Instance.getGameManager().getLaunchSector() != null){
            if(ProgramController.Instance.getGameManager().getLaunchSector().canLaunchHelicopter()){
                drawTool.drawImageToSize(Textures.INSTANCE.getHelicopterTexture(), x, y, indvWidth, indvHeight, 0);
            }
            if(ProgramController.Instance.getGameManager().getLaunchSector().canLaunchMissiles()){
                drawTool.drawImageToSize(Textures.INSTANCE.getMissileTexture(), x + indvWidth + border, y, indvWidth, indvHeight, 0);
            }
            if (ProgramController.Instance.getGameManager().getLaunchSector().canLaunchPlanes()){
                drawTool.drawImageToSize(Textures.INSTANCE.getPlaneTexture(), x + 2*indvWidth + border, y, indvWidth, indvHeight, 0);

            }
        }

    }

    @Override
    public void keyPressed(int keyCode){
        if(ProgramController.Instance.getGameManager().isAtTurn()){
            if(keyCode == KeyEvent.VK_ESCAPE){
                ProgramController.Instance.getGameManager().chooseLaunchSector(null);
                ProgramController.Instance.getGameManager().chooseTargetSector(null);
            }else if(keyCode == KeyEvent.VK_ENTER){
                System.out.println("Attack pressed on clientside");
                if(ProgramController.Instance.getGameManager().getLaunchSector() != null && ProgramController.Instance.getGameManager().getTargetSector() != null){
                    System.out.println("Attack valid on clientside");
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
    public void drawGameStateOverlay(DrawTool drawTool) {
        if(ProgramController.Instance.getGameManager().isLost()){
            drawTool.setCurrentColor(new Color(217, 0, 0, 157));
            drawTool.drawFilledRectangle(0, 0, Config.WINDOW_WIDTH, Config.WINDOW_HEIGHT);
        }
        if(ProgramController.Instance.getGameManager().isWon()){
            drawTool.setCurrentColor(new Color(14, 217, 0, 157));
            drawTool.drawFilledRectangle(0, 0, Config.WINDOW_WIDTH, Config.WINDOW_HEIGHT);
        }
        if(!ProgramController.Instance.getGameManager().isAtTurn()){
            drawTool.setCurrentColor(new Color(0, 149, 255, 58));
            drawTool.drawFilledRectangle(0, 0, Config.WINDOW_WIDTH, Config.WINDOW_HEIGHT);
        }

    }

}
