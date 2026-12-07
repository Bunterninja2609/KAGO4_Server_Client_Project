package clientside.view;


import KAGO_framework.model.GraphicalObject;
import KAGO_framework.view.DrawTool;
import general.Config;

import java.awt.*;

public class ClientUI extends GraphicalObject {
    public ClientUI() {
        width = Config.WINDOW_WIDTH;
        height = Config.WINDOW_HEIGHT;
    }
    @Override
    public void draw(DrawTool drawTool) {
        drawTool.setCurrentColor(new Color(76, 147, 161));
        drawTool.drawRectangle(0, 0, getWidth(), getHeight());
    }
}
