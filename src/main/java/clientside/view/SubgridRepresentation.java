package clientside.view;

import KAGO_framework.model.InteractiveGraphicalObject;
import KAGO_framework.model.abitur.datenstrukturen.List;
import KAGO_framework.view.DrawTool;
import clientside.control.ProgramController;
import general.Config;
import general.model.PreGameCell;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;

public class SubgridRepresentation extends InteractiveGraphicalObject {
    private double offsetX;
    private double offsetY;
    private double cellSize;
    private int mouseCellX, mouseCellY;
    private int subgridIndex;

    private double movementX;
    private double movementY;
    private boolean movingRight;
    private boolean movingLeft;
    private boolean movingUp;
    private boolean movingDown;
    private boolean zoomingIn;
    private boolean zoomingOut;



    public SubgridRepresentation() {
        cellSize = 32;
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
            cellSize += zoomingSpeed*dt;
        }
        if(zoomingOut) {
            cellSize -= zoomingSpeed*dt;
        }
        cellSize = Math.max(cellSize, 4);


        offsetX += movementX*scrollingSpeed*dt;
        offsetY += movementY*scrollingSpeed*dt;
        movementX = 0;
        movementY = 0;

    }
    @Override
    public void draw(DrawTool drawTool){
        if(ProgramController.Instance.getPreGameManager() == null) {return;}
        var subgrid = ProgramController.Instance.getPreGameManager().getSubgridByIndex(subgridIndex);
        if(subgrid != null){
            for (int i = 0; i < Config.SUBGRID_WIDTH; i++) {
                for (int j = 0; j < Config.SUBGRID_HEIGHT; j++) {
                    drawTool.setCurrentColor(new Color(0, 42, 255));
                    drawTool.drawRectangle((i-offsetX)*cellSize, (j-offsetY)*cellSize, cellSize, cellSize);
                }
            }

            subgrid.toFirst();

            while (subgrid.hasAccess()){
                subgrid.getContent().draw(drawTool, offsetX, offsetY, cellSize);
                subgrid.next();
            }
        }

    }
    public void mouseMoved(MouseEvent mouseEvent){
        mouseCellX = (int)(mouseEvent.getX()/cellSize + offsetX);
        mouseCellY = (int)(mouseEvent.getY()/cellSize + offsetY);
    }
    public void mouseClicked(MouseEvent mouseEvent){
        if(mouseEvent.getButton() == MouseEvent.BUTTON1){
            ProgramController.Instance.getPreGameManager().setCell(subgridIndex, mouseCellX, mouseCellY, ProgramController.Instance.getClientPregameUI().getShipType(), true);
        }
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
        }else if(key == KeyEvent.VK_ENTER){
            ProgramController.Instance.getPreGameManager().sendSubgrids();
        }else if(key == KeyEvent.VK_R){
            ProgramController.Instance.getPreGameManager().findCell(subgridIndex, mouseCellX, mouseCellY).setIsVertical(!ProgramController.Instance.getPreGameManager().findCell(subgridIndex, mouseCellX, mouseCellY).getIsVertical());
        }else if(key == KeyEvent.VK_BACK_SPACE || key == KeyEvent.VK_DELETE){
            ProgramController.Instance.getPreGameManager().deleteCell(subgridIndex, mouseCellX, mouseCellY);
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
    public void setSubgridIndex(int subgridIndex){
        this.subgridIndex = subgridIndex;
    }
    public void increaseSubgridIndex(int subgridIndex){
        this.subgridIndex += subgridIndex;
    }
}
