package clientside.control;

import KAGO_framework.control.ViewController;
import clientside.view.ClientUI;
import general.Config;

import general.model.Player;
import general.view.ConnectionWindow;

/**
 * Ein Objekt der Klasse ProgramController dient dazu das Programm zu steuern.
 * Hinweise:
 * - Der Konstruktor sollte nicht geändert werden.
 * - Sowohl die startProgram()- als auch die updateProgram(...)-Methoden müssen vorhanden sein und ihre Signatur sollte
 *   nicht geändert werden
 * - Zusätzliche Methoden sind natürlich gar kein Problem
 */
public class ProgramController {

    //Attribute


    // Referenzen
    private final ViewController viewController;  // diese Referenz soll auf ein Objekt der Klasse viewController zeigen. Über dieses Objekt wird das Fenster gesteuert.
    private GameClient client;
    private ConnectionWindow connectionWindow;
    private PreGameManager preGameManager;
    private GameManager gameManager;
    private Player player;

    public static  ProgramController Instance;

    private ClientUI clientUI;


    /**
     * Konstruktor
     * Dieser legt das Objekt der Klasse ProgramController an, das den Programmfluss steuert.
     * Damit der ProgramController auf das Fenster zugreifen kann, benötigt er eine Referenz auf das Objekt
     * der Klasse viewController. Diese wird als Parameter übergeben.
     * @param viewController das viewController-Objekt des Programms
     */
    public ProgramController(ViewController viewController){
        this.viewController = viewController;
        preGameManager = new PreGameManager(this);
        clientUI = new ClientUI();
        Instance = this;
    }

    /**
     * Diese Methode wird genau ein mal nach Programmstart aufgerufen. Hier sollte also alles geregelt werden,
     * was zu diesem Zeipunkt passieren muss.
     */
    public void startProgram() {
        System.out.println("Starting program (Client)");
        client = new GameClient(Config.SERVER_IP, Config.SERVER_PORT);

        // Teile dem ViewController-Objekt mit, dass das House-Objekt gezeichnet werden soll
        viewController.draw(clientUI);
    }

    /***
     * Gets called by the PreGameManger after processing the pre game data and the clients
     * @param gridSize int[2] with the width and height of the game grid
     */
    public void startGame(int[] gridSize){
        gameManager = new GameManager(this, gridSize);
        preGameManager = null;
    }

    /**
     * Diese Methode wird vom ViewController-Objekt automatisch mit jedem Frame aufgerufen (ca. 60mal pro Sekunde)
     * @param dt Zeit seit letztem Frame in Sekunden
     */
    public void updateProgram(double dt){

    }

    public GameClient getClient() {
        return client;
    }

    public PreGameManager getPreGameManager() {
        return preGameManager;
    }

    public Player getPlayer(){
        return player;
    }
}
