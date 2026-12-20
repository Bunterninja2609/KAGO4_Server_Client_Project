package general;

/**
 * In dieser Klasse werden globale, statische Einstellungen verwaltet.
 * Die Werte können nach eigenen Wünschen angepasst werden.
 */
public class Config {

    // Titel des Programms (steht oben in der Fenstertitelzeile)
    public final static String WINDOW_TITLE = "Leeres Vorlagenprojekt des KAGO-Frameworks";

    // Konfiguration des Standardfensters: Anzeige und Breite des Programmfensters (Width) und Höhe des Programmfensters (Height)
    public final static boolean SHOW_DEFAULT_WINDOW = true;
    public final static int WINDOW_WIDTH = 240*3;
    public final static int WINDOW_HEIGHT = 160*3+29;   // Effektive Höhe ist etwa 29 Pixel geringer (Titelleiste wird mitgezählt)

    // Weitere Optionen für das Projekt
    public final static boolean useSound = true;
    public static boolean IS_SERVER = false;
    public static String SERVER_IP = "localhost";
    public static int SERVER_PORT = 0000;
    public static String USERNAME = "";

    public static int STARTING_BUDGET = 0;
    public static int BUDGET_PER_ROUND = 0;

    // max anzahl subgrids
    public static int PLACEABLE_SHIPS = 5;
    // wenn width oder height 1 ist, muss die andere seite mindestens so lang sein
    public static int MIN_SUBGRID_LENGTH_IF_ONE_WIDE = 5;

    // PreGame
    public static int SUBGRIDS_AMOUNT = 0;
    public static int SUBGRID_HEIGHT = 0;
    public static int SUBGRID_WIDTH = 0;

    public static int DESTROYERS_AMOUNT = 0;
    public static int HELIPAD_AMOUNT = 0;
    public static int GUNSHIP_AMOUNT = 0;
    public static int AIRCRAFT_CARRIER_AMOUNT = 0;

}
