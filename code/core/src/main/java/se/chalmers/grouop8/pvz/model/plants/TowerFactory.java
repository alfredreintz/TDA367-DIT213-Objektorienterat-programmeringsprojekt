package se.chalmers.grouop8.pvz.model.plants;

public class TowerFactory {
    private static final int standardHealth = 100;

    /**
     * Constructs the plant from which type and its location, the factory also adds on
     * the amount of health the plant should have.
     *
     * @param type of plant
     * @param column position on the grid
     * @param row position on the grid
     * @return Plant
     * @throws IllegalArgumentException if non specified enum is used.
     */
    public static Tower CreatePlant(TowerType type, int column, int row) {
        switch (type) {
            case ShootingPlant:
                return new ShootingTower(column, row, standardHealth);
            default:
                throw new IllegalArgumentException("This is not a correct plant type");
        }
    }
}
