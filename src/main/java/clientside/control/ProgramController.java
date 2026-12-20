package clientside.control;

import KAGO_framework.control.ViewController;
import clientside.view.BattleGridRepresentation;
import clientside.view.ClientPregameUI;
import clientside.view.ClientUI;
import clientside.view.SubgridRepresentation;
import general.Config;

import general.model.Sector;
import general.model.network.UserData;
import serverside.view.ConnectionWindow;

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
    private PreGameManager preGameManager;
    private GameManager gameManager;

    public static  ProgramController Instance;

    private ClientUI clientUI;
    private ClientPregameUI clientPregameUI;
    private SubgridRepresentation subgridRepresentation;
    private UserData[] users;
    private BattleGridRepresentation battleGridRepresentation;

    private static double WORLD_TIMER = 0;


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
        clientPregameUI = new ClientPregameUI();
        clientUI = new ClientUI();
        Instance = this;
        subgridRepresentation = new SubgridRepresentation();

        /*
        for (int i = 0; i < 20; i++) {
            players.append(new Player(i, "player" + i, "128.23.74."+(i*i+3*i+2), (int)(i*16-2+Math.sin(i)*i)));
        }
        players.toFirst();
        for (int i = 0; i < 20; i++) {
            if(Math.random()<0.2){
                player = players.getContent();
            }
            players.next();
        }

         */
    }

    /**
     * Diese Methode wird genau ein mal nach Programmstart aufgerufen. Hier sollte also alles geregelt werden,
     * was zu diesem Zeipunkt passieren muss.
     */
    public void startProgram() {
        System.out.println("Starting program (Client)");
        client = new GameClient(Config.SERVER_IP, Config.SERVER_PORT);

        viewController.register(subgridRepresentation);
        viewController.draw(subgridRepresentation);

        viewController.draw(clientPregameUI);
        viewController.register(clientPregameUI);


        users = getClient().getUsers();
        //startGame(s);
    }

    /***
     * Gets called by the PreGameManager after processing the pre game data and the clients
     * @param grid int[2] with the width and height of the game grid
     */
    public void startGame(Sector[][] grid){
        System.out.println("Starting game (Client)");
        gameManager = new GameManager(grid);
        preGameManager = null;

        battleGridRepresentation = new BattleGridRepresentation(grid, 32, 0,0);
        viewController.draw(battleGridRepresentation);
        viewController.register(battleGridRepresentation);
        viewController.removeInteractable(clientPregameUI);
        viewController.removeDrawable(clientPregameUI);
        viewController.removeInteractable(subgridRepresentation);
        viewController.removeDrawable(subgridRepresentation);
        viewController.draw(clientUI);
        viewController.register(clientUI);
    }

    /**
     * Diese Methode wird vom ViewController-Objekt automatisch mit jedem Frame aufgerufen (ca. 60mal pro Sekunde)
     * @param dt Zeit seit letztem Frame in Sekunden
     */
    public void updateProgram(double dt){
        WORLD_TIMER += dt;
    }

    public GameClient getClient() {
        return client;
    }

    public PreGameManager getPreGameManager() {
        return preGameManager;
    }

    public static double getWorldTimer(){
        return WORLD_TIMER;
    }

    public GameManager getGameManager() {
        return gameManager;
    }
    public ClientUI getClientUI() {
        return clientUI;
    }
    public BattleGridRepresentation getBattleGridRepresentation() {
        return battleGridRepresentation;
    }

    public ClientPregameUI getClientPregameUI() {
        return clientPregameUI;
    }
}
