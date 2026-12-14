package clientside.view;

import KAGO_framework.model.InteractiveGraphicalObject;
import KAGO_framework.view.DrawTool;
import general.Config;
import general.model.Sector;

import java.awt.*;
import java.awt.event.KeyEvent;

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
    public BattleGridRepresentation(Sector[][] grid, double tileSize, double offsetX, double offsetY) {
        this.grid = grid;
        this.tileSize = tileSize;
        this.offsetX = offsetX;
        this.offsetY = offsetY;
    }
    @Override
    public void update(double dt) {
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
            tileSize += 1*dt;
        }
        if(zoomingOut) {
            tileSize -= 1*dt;
        }
        tileSize = Math.max(tileSize, 4);


        offsetX += movementX*dt;
        offsetY += movementY*dt;
        movementX = 0;
        movementY = 0;
    }
    @Override
    public void draw(DrawTool drawTool) {
        drawTool.setCurrentColor(new Color(18, 78, 137));
        drawTool.drawFilledRectangle(0, 0, Config.WINDOW_WIDTH, Config.WINDOW_HEIGHT);
        int leftMostIndex = (int)(0 + offsetX/tileSize);
        int topMostIndex = (int)(0 + offsetY/tileSize);
        int rightMostIndex = (int)(Config.WINDOW_WIDTH - offsetX/tileSize);
        int bottomMostIndex = (int)(Config.WINDOW_HEIGHT - offsetY/tileSize);
        for (int i = leftMostIndex; i < Math.min(rightMostIndex, grid.length); i++) {
            for (int j = topMostIndex; j < Math.min(bottomMostIndex, grid[0].length); j++) {
                double tx = (i - offsetX) * tileSize;
                double ty = (j - offsetY) * tileSize;
                grid[i][j].draw(drawTool, tx, ty, tileSize);
            }
        }
        super.draw(drawTool);
    }
    @Override
    public void keyPressed(int key){
        if (key == KeyEvent.VK_LEFT){
            movingLeft = true;
        }else if (key == KeyEvent.VK_RIGHT){
            movingRight = true;
        }else if (key == KeyEvent.VK_UP){
            movingUp = true;
        }else if (key == KeyEvent.VK_DOWN){
            movingDown = true;
        }else if (key == KeyEvent.VK_SPACE){
            zoomingIn = true;
        } else if (key == KeyEvent.VK_SHIFT) {
            zoomingOut = true;
        }
    }
    @Override
    public void keyReleased(int key){
        if (key == KeyEvent.VK_LEFT){
            movingLeft = false;
        }else if (key == KeyEvent.VK_RIGHT){
            movingRight = false;
        }else if (key == KeyEvent.VK_UP){
            movingUp = false;
        }else if (key == KeyEvent.VK_DOWN){
            movingDown = false;
        }else if (key == KeyEvent.VK_SPACE){
            zoomingIn = false;
        } else if (key == KeyEvent.VK_SHIFT) {
            zoomingOut = false;
        }
    }
}
