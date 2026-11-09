import KAGO_framework.Config;
import KAGO_framework.control.MainController;
import my_project.view.ConnectionWindow;

import javax.swing.*;
import java.awt.*;

public class MainProgram {

    /**
     * Die Main-Methode von Java startet das Programm. Sie ist einzigartig im ganzen Projekt.
     * Sie startet das Framework. Weitere Details zum Ablauf kann man sehen, wenn man mit STRG+Linksklick auf
     * "startFramework()" in der Methode klickt.
     *
     * Der gesamte Prozess endet mit dem Erzeugen eines Objekts der Klasse "ProgramController", die sich im Paket "my_project > control"
     * befindet. Dort sollte deine Arbeit beginnen.
     */
    static ConnectionWindow window;

    static JFrame frame;
    public static void main (String[] args){
        MainController.startFramework();
        window = new ConnectionWindow();
        frame = new JFrame();
        frame.setContentPane(window.getMainPane());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setPreferredSize(new Dimension(500, 300));
        frame.pack();
        frame.setVisible(true);
    }
}
