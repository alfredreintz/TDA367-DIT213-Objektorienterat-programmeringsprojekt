package se.chalmers.grouop8.pvz.model.plants;

public class TowerFactory {
    private static final int standardHealth = 100;
    private static final int highHealth = 1000;
    private static final int hugeHealth = 2000;

    /**
     * Constructs the plant from which type and its location, the factory also adds on
     * the amount of health the plant should have.
     *
     * @param type of plant
     * @param column position on the grid
     * @param row position on the grid
     * @return Towers
     * @throws IllegalArgumentException if non specified enum is used.
     */
    public static Tower CreateTower(TowerType type, float row, float column) {
        switch (type) {
            case ShootingTower:
                return new ShootingTower(row, column, standardHealth);
            default:
                throw new IllegalArgumentException("This is not a correct plant type");
        }
    }
}
