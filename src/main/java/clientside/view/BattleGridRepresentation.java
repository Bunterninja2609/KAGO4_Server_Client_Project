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
    public BattleGridRepresentation(Sector[][] grid, double tileSize, double offsetX, double offsetY) {
        this.grid = grid;
        this.tileSize = tileSize;
        this.offsetX = offsetX;
        this.offsetY = offsetY;
    }
    @Override
    public void update(double dt) {
        offsetX += movementX*dt;
        offsetY += movementY*dt;
    }
    @Override
    public void draw(DrawTool drawTool) {
        drawTool.setCurrentColor(new Color(76, 147, 161));
        drawTool.drawFilledRectangle(0, 0, Config.WINDOW_WIDTH, Config.WINDOW_HEIGHT);
        int leftMostIndex = (int)(0 + offsetX/tileSize);
        int topMostIndex = (int)(0 + offsetY/tileSize);
        int rightMostIndex = (int)(Config.WINDOW_WIDTH/tileSize + offsetX/tileSize);
        int bottomMostIndex = (int)(Config.WINDOW_HEIGHT/tileSize + offsetY/tileSize);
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
            movementX -= 1;
        }else if (key == KeyEvent.VK_RIGHT){
            movementX += 1;
        }else if (key == KeyEvent.VK_UP){
            movementY -= 1;
        }else if (key == KeyEvent.VK_DOWN){
            movementY += 1;
        }
    }
    @Override
    public void keyReleased(int key){
        if (key == KeyEvent.VK_LEFT){
            movementX += 1;
        }else if (key == KeyEvent.VK_RIGHT){
            movementX -= 1;
        }else if (key == KeyEvent.VK_UP){
            movementY += 1;
        }else if (key == KeyEvent.VK_DOWN){
            movementY -= 1;
        }
    }
}
