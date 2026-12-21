package general.model;

import java.awt.image.BufferedImage;

public enum Attack {
    RECONNAISSANCE("Recon", "1",true, true, false, 1, new int[][]{
            {1, 1, 1},
            {1, 1, 1},
            {1, 1, 1}
    }),
    PRECISION_STRIKE("Precision Strike", "2",true, true, true, 1, new int[][]{
            {2}
    }),
    QUICK_STRIKE("Quick Strike", "3", true, false, false, 2, new int[][]{
            {0, 1, 0},
            {1, 2, 1},
            {0, 1, 0}
    }),
    CARPET_BOMB("Carpet Bomb", "4", false, true, false, 4, new int[][]{
            {2, 2, 2},
            {2, 2, 2},
            {2, 2, 2}
    }),
    NUKE("Nuke", "5", false, false, true, 10, new int[][]{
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

    Attack(String name, String keyToPress, boolean usesHelicopter, boolean usesPlane, boolean usesMissile, int cost, int[][] pattern) {
        this.usesHelicopter = usesHelicopter;
        this.usesPlane = usesPlane;
        this.usesMissile = usesMissile;
        this.pattern = pattern;
        this.cost = cost;
        this.keyToPress = keyToPress;
        this.name = name;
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
    private boolean usesMissile;
    private int[][] pattern; // 0 - nothing; 1 - visible; 2 - hit
    private int cost;
    private String keyToPress;
    private String name;


    public boolean isUsesMissile() {
        return usesMissile;
    }

    public String getKeyToPress() {
        return keyToPress;
    }

    public String getName() {
        return name;
    }
}
