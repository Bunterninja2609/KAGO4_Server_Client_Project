package general.model;

public enum ShipType {
    GUNSHIP(new byte[][]{
            {1},
    }),
    HELIPAD(new byte[][]{
            {1, 2},
    }),
    DESTROYER(new byte[][]{
            {1, 3, 1},
    }),
    AIRCRAFT_CARRIER(new byte[][]{
            {3, 4, 4, 4},
    });


    ShipType (byte[][] cellTypes) {
        this.cellTypes = cellTypes;
    }

    /**
     * 0 -> water
     * 1 -> exists
     * 2 -> Only Helicopter
     * 3 -> Only Missile
     * 4 -> Only Plane
     *
     * 5 -> Only Helicopter and Missile
     * 6 -> Only Plane and Missile
     *
     * 7 -> Only Helicopter and Plane
     * 8 -> Only Missile and Plane
     *
     * 9 -> All
     */
    private byte[][] cellTypes;
    public byte[][] getCellTypes() {
        return cellTypes;
    }

    public static ShipType getShipTypeByName(String name) {
        for (ShipType shipType : ShipType.values()) {
            if (name.equals(shipType.name())) return shipType;
        }
        return null;
    }
}
