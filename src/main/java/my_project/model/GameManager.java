package my_project.model;

import my_project.control.ProgramController;

public class GameManager {
    private ProgramController programController;
    private Player playerAtTurn;
    private Sector[][] battleGrid;

    public  GameManager(ProgramController programController, int[] gridSize) {
        this.programController = programController;
        battleGrid = new Sector[gridSize[0]][gridSize[1]];
    }

}
