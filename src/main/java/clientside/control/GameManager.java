package clientside.control;

import general.model.Player;
import general.model.Sector;

public class GameManager {
    private ProgramController programController;
    private Player playerAtTurn;
    private Sector[][] battleGrid;

    public GameManager(ProgramController programController, Sector[][] grid) {
        this.programController = programController;
        battleGrid = grid;
    }
}
