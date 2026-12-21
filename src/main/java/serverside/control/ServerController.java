package serverside.control;

import KAGO_framework.control.ViewController;
import KAGO_framework.model.abitur.datenstrukturen.List;
import general.Config;
import general.model.Player;
import general.model.Sector;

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
    private double timer = 0.0;
    private boolean gameHasLaunched = false;
    private boolean preGameHasLaunched;

    // Referenzen
    private final ViewController viewController;  // diese Referenz soll auf ein Objekt der Klasse viewController zeigen. Über dieses Objekt wird das Fenster gesteuert.
    private GameServer server;

    private GameManager gameManager;
    private PreGameManager preGameManager;
    public static ServerController Instance;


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
        //startGame();
    }

    /**
     * Diese Methode wird vom ViewController-Objekt automatisch mit jedem Frame aufgerufen (ca. 60mal pro Sekunde)
     * @param dt Zeit seit letztem Frame in Sekunden
     */
    public void updateProgram(double dt){
        timer += dt;
        if(gameManager != null) gameManager.update(dt);
        /*
        if(timer > 10 && !preGameHasLaunched) startPreGame(
                Config.SUBGRIDS_AMOUNT,Config.SUBGRID_WIDTH,Config.SUBGRID_HEIGHT,
                Config.DESTROYERS_AMOUNT, Config.HELIPAD_AMOUNT, Config.GUNSHIP_AMOUNT, Config.AIRCRAFT_CARRIER_AMOUNT
        );
        */

    }

    public void startPreGame(int subgridAmount, int subgridWidth, int subgridHeight, int destroyers, int helipdad, int gunship, int aircraft_carrier) {
        server.startPreGame(subgridAmount, subgridWidth, subgridHeight, destroyers, helipdad, gunship, aircraft_carrier);
        preGameManager = new PreGameManager(subgridAmount, subgridWidth, subgridHeight);
        preGameHasLaunched = true;
    }

    public GameServer getServer() {return server;}
    public List<Player> getPlayers(){
        return server.getPlayers();
    }
    public PreGameManager getPreGameManager(){return preGameManager;}
    public GameManager getGameManager() {return gameManager;}

    public void startGame(Sector[][] s){
        /*
        TIPP: Durch neuen Konstruktor von Sector funktioniert dieser Dev-Test nicht mehr (müsste isVertical an 4. Stelle einfügen), alternativ new Sector(true) für nur Wasser

        Sector[][] s = new Sector[20][20];
        for (int i = 0; i < s.length; i++) {
            for (int j = 0; j < s[0].length; j++) {
                s[i][j] = new Sector(new Player(0,"0","0",0), false, "  ", true, true, true);
                if (Math.random()<0.9){
                    s[i][j] = new Sector(null, true, "a" + ((int) (Math.random() * 4)+1), true, true, true);
                }
            }
        }
        */
        for(int i = 0; i < s.length; i++){
            for(int j = 0; j < s[0].length; j++){
                if(s[i][j] == null){
                    s[i][j] = new Sector();
                }
            }
        }
        System.out.println("Starting game (Server)");
        gameManager = new GameManager(s);

        gameHasLaunched = true;
    }
}
