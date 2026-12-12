package serverside.control;

import KAGO_framework.control.ViewController;
import KAGO_framework.model.abitur.datenstrukturen.List;
import general.Config;
import general.model.Player;

/**
 * Ein Objekt der Klasse ProgramController dient dazu das Programm zu steuern.
 * Hinweise:
 * - Der Konstruktor sollte nicht geändert werden.
 * - Sowohl die startProgram()- als auch die updateProgram(...)-Methoden müssen vorhanden sein und ihre Signatur sollte
 *   nicht geändert werden
 * - Zusätzliche Methoden sind natürlich gar kein Problem
 */
public class ServerController {

    //Attribute


    // Referenzen
    private final ViewController viewController;  // diese Referenz soll auf ein Objekt der Klasse viewController zeigen. Über dieses Objekt wird das Fenster gesteuert.
    private GameServer server;

    private GameManager gameManager;
    private PreGameManager preGameManager;
    public static ServerController Instance;
    private List<Player> players;

    /**
     * Konstruktor
     * Dieser legt das Objekt der Klasse ProgramController an, das den Programmfluss steuert.
     * Damit der ProgramController auf das Fenster zugreifen kann, benötigt er eine Referenz auf das Objekt
     * der Klasse viewController. Diese wird als Parameter übergeben.
     * @param viewController das viewController-Objekt des Programms
     */
    public ServerController(ViewController viewController){
        this.viewController = viewController;
        Instance = this;
    }

    /**
     * Diese Methode wird genau ein mal nach Programmstart aufgerufen. Hier sollte also alles geregelt werden,
     * was zu diesem Zeipunkt passieren muss.
     */
    public void startProgram() {
        System.out.println("Starting program (Server)");
        server = new GameServer(Config.SERVER_PORT);
        // Teile dem ViewController-Objekt mit, dass das House-Objekt gezeichnet werden soll
        //viewController.draw();
    }

    /**
     * Diese Methode wird vom ViewController-Objekt automatisch mit jedem Frame aufgerufen (ca. 60mal pro Sekunde)
     * @param dt Zeit seit letztem Frame in Sekunden
     */
    public void updateProgram(double dt){

    }

    public void startGame(int subgridCount, int subgridWidth, int subgridHeight) {
        server.startGame(subgridCount, subgridWidth, subgridHeight);
    }

    public GameServer getServer() {
        return server;
    }
    public void addPlayer(Player p) {
        players.append(p);
    }
    public List<Player> getPlayers(){
        return players;
    }
}
