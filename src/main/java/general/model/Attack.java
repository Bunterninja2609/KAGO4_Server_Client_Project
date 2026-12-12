package general.model;

import java.awt.image.BufferedImage;

public enum Attack {
    RECONNAISSANCE(true, true, 1, new int[][]{
            {1, 1, 1},
            {1, 1, 1},
            {1, 1, 1}
    }),
    PRECISION_STRIKE(true, true, 1, new int[][]{
            {2}
    }),
    QUICK_STRIKE(true, false, 2, new int[][]{
            {0, 1, 0},
            {1, 2, 1},
            {0, 1, 0}
    }),
    CARPET_BOMB(false, true, 4, new int[][]{
            {2, 2, 2},
            {2, 2, 2},
            {2, 2, 2}
    }),
    NUKE(false, true, 10, new int[][]{
            {0, 0, 0, 2, 2, 2, 0, 0, 0},
            {0, 2, 2, 2, 2, 2, 2, 2, 0},
            {0, 2, 2, 2, 2, 2, 2, 2, 0},
            {2, 2, 2, 2, 2, 2, 2, 2, 2},
            {2, 2, 2, 2, 2, 2, 2, 2, 2},
            {2, 2, 2, 2, 2, 2, 2, 2, 2},
            {0, 2, 2, 2, 2, 2, 2, 2, 0},
            {0, 2, 2, 2, 2, 2, 2, 2, 0},
            {0, 0, 0, 2, 2, 2, 0, 0, 0},
    });

    Attack(boolean usesHelicopter, boolean usesPlane, int cost, int[][] pattern) {
        this.usesHelicopter = usesHelicopter;
        this.usesPlane = usesPlane;
        this.pattern = pattern;
        this.cost = cost;
    }

    public boolean isUsesHelicopter() {
        return usesHelicopter;
    }

    public boolean isUsesPlane() {
        return usesPlane;
    }

    public int[][] getPattern() {
        return pattern;
    }

    public int getCost() {
        return cost;
    }



    private boolean usesHelicopter;
    private boolean usesPlane;
    private int[][] pattern; // 0 - nothing; 1 - visible; 2 - hit
    private int cost;


}
