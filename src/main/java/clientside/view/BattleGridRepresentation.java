package clientside.view;

import KAGO_framework.model.InteractiveGraphicalObject;
import KAGO_framework.view.DrawTool;
import clientside.control.GameManager;
import clientside.control.ProgramController;
import general.Config;
import general.model.Sector;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;

public class BattleGridRepresentation extends InteractiveGraphicalObject {
    private Sector[][] grid;
    private double tileSize;
    private double offsetX;
    private double offsetY;
    private double movementX;
    private double movementY;
    private boolean movingRight;
    private boolean movingLeft;
    private boolean movingUp;
    private boolean movingDown;
    private boolean zoomingIn;
    private boolean zoomingOut;
    private AttackAnimation attackAnimation;
    public BattleGridRepresentation(Sector[][] grid, double tileSize, double offsetX, double offsetY) {
        this.grid = grid;
        this.tileSize = tileSize;
        this.offsetX = offsetX;
        this.offsetY = offsetY;
    }
    @Override
    public void update(double dt) {
        double zoomingSpeed = 10;
        double scrollingSpeed = 10;
        if(movingRight) {
            movementX += 1;
        }
        if(movingLeft) {
            movementX -= 1;
        }
        if(movingUp) {
            movementY -= 1;
        }
        if(movingDown) {
            movementY += 1;
        }
        if(zoomingIn) {
            tileSize += zoomingSpeed*dt;
        }
        if(zoomingOut) {
            tileSize -= zoomingSpeed*dt;
        }
        tileSize = Math.max(tileSize, 4);


        offsetX += movementX*scrollingSpeed*dt;
        offsetY += movementY*scrollingSpeed*dt;
        movementX = 0;
        movementY = 0;
        if(attackAnimation != null) {
            attackAnimation.update(dt);

        }
    }
    @Override
    public void draw(DrawTool drawTool) {
        double lx1 = -10e20;
        double ly1 = -10e20;
        double lx2 = -10e20;
        double ly2 = -10e20;
        drawTool.setCurrentColor(new Color(18, 78, 137));
        drawTool.drawFilledRectangle(0, 0, Config.WINDOW_WIDTH, Config.WINDOW_HEIGHT);
        int leftMostIndex = (int)Math.max(0 + offsetX/tileSize, 0);
        int topMostIndex = (int)Math.max(0 + offsetY/tileSize, 0);
        int rightMostIndex = (int)(Config.WINDOW_WIDTH - offsetX/tileSize);
        int bottomMostIndex = (int)(Config.WINDOW_HEIGHT - offsetY/tileSize);
        for (int i = leftMostIndex; i < Math.min(rightMostIndex, grid.length); i++) {
            for (int j = topMostIndex; j < Math.min(bottomMostIndex, grid[0].length); j++) {
                double tx = (i - offsetX) * tileSize;
                double ty = (j - offsetY) * tileSize;
                grid[i][j].draw(drawTool, tx, ty, tileSize);
                if(grid[i][j] == ProgramController.Instance.getGameManager().getLaunchSector()) {
                    drawTool.setCurrentColor(new Color(26, 255, 0, 77));
                    drawTool.drawFilledRectangle(tx, ty, tileSize, tileSize);
                    lx1 = tx + tileSize/2;
                    ly1 = ty + tileSize/2;
                }
                if (grid[i][j] == ProgramController.Instance.getGameManager().getTargetSector()) {
                    drawTool.setCurrentColor(new Color(255, 0, 0, 77));
                    drawTool.drawFilledRectangle(tx, ty, tileSize, tileSize);
                    lx2 = tx + tileSize/2;
                    ly2 = ty + tileSize/2;
                }
            }
        }
        drawTool.setLineWidth((int)(tileSize/3));
        drawTool.setCurrentColor(new Color(255, 0, 0, 255));
        if(lx1 != -10e20 && lx2 != -10e20 && ly1 != -10e20 && ly2 != -10e20){
            drawTool.drawLine(lx1, ly1, lx2, ly2);
        }
        if(attackAnimation != null) {
            attackAnimation.draw(drawTool, offsetX, offsetY, tileSize);
            if(attackAnimation.isFinished()){
                ProgramController.Instance.getGameManager().executeAttack();
                attackAnimation = null;
            }
        }

        super.draw(drawTool);
    }
    @Override
    public void keyPressed(int key){
        if (key == KeyEvent.VK_A){
            movingLeft = true;
        }else if (key == KeyEvent.VK_D){
            movingRight = true;
        }else if (key == KeyEvent.VK_W){
            movingUp = true;
        }else if (key == KeyEvent.VK_S){
            movingDown = true;
        }else if (key == KeyEvent.VK_SPACE){
            zoomingIn = true;
        } else if (key == KeyEvent.VK_SHIFT) {
            zoomingOut = true;
        } else if (key == KeyEvent.VK_ENTER) {

        }
    }
    @Override
    public void keyReleased(int key){
        if (key == KeyEvent.VK_A){
            movingLeft = false;
        }else if (key == KeyEvent.VK_D){
            movingRight = false;
        }else if (key == KeyEvent.VK_W){
            movingUp = false;
        }else if (key == KeyEvent.VK_S){
            movingDown = false;
        }else if (key == KeyEvent.VK_SPACE){
            zoomingIn = false;
        } else if (key == KeyEvent.VK_SHIFT) {
            zoomingOut = false;
        }
    }
    @Override
    public void mousePressed(MouseEvent e){
        if (e.getButton() == MouseEvent.BUTTON1 && ProgramController.Instance.getGameManager().isAtTurn()){
            //hit && !destroyed && isShip
            int sx = (int)Math.clamp(e.getX()/tileSize + (offsetX), 0, grid.length);
            int sy = (int)Math.clamp(e.getY()/tileSize + (offsetY), 0, grid[0].length);
            Sector sector = grid[sx][sy];
            if(sector != null) {
                if(ProgramController.Instance.getGameManager().getLaunchSector() == null) {
                    ProgramController.Instance.getGameManager().chooseLaunchSector(sector);
                    ProgramController.Instance.getGameManager().chooseLaunchCoords(sx, sy);
                }else{
                    if(ProgramController.Instance.getGameManager().getLaunchSector() == sector){
                        ProgramController.Instance.getGameManager().chooseLaunchSector(null);
                    }else{
                        ProgramController.Instance.getGameManager().chooseTargetSector(sector);
                        ProgramController.Instance.getGameManager().chooseTargetCoords(sx, sy);
                    }

                }

            }
        }
    }
    public void startPayloadAnimation(int sx, int sy, int tx, int ty, double lifetime, byte payloadType){
        attackAnimation = new AttackAnimation(sx, sy, tx, ty, lifetime, payloadType);
    }
}
