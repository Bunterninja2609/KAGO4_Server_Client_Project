package my_project_client.control;

import my_project.control.ProgramController;
import my_project.model.Player;
import my_project_client.model.Sector;

public class GameManager {
    private my_project.control.ProgramController programController;
    private Player playerAtTurn;
    private Sector[][] battleGrid;

    public  GameManager(ProgramController programController, int[] gridSize) {
        this.programController = programController;
        battleGrid = new Sector[gridSize[0]][gridSize[1]];
    }
}
