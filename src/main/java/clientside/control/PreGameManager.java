package clientside.control;

public class PreGameManager {
    private final ProgramController programController;

    private volatile int subgridCount;
    private volatile int subgridWidth;
    private volatile int subgridHeight;

    public PreGameManager(ProgramController programController) {
        this.programController = programController;
    }

    public void setSubgridSize(int count, int width, int height) {
        this.subgridCount = count;
        this.subgridWidth = width;
        this.subgridHeight = height;
    }

    public boolean hasSubgridSize() {
        return subgridCount > 0;
    }

    public int getSubgridCount() {
        return subgridCount;
    }

    public int getSubgridWidth() {
        return subgridWidth;
    }

    public int getSubgridHeight() {
        return subgridHeight;
    }


}
