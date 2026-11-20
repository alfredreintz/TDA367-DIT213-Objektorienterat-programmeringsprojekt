package se.chalmers.grouop8.pvz.model.plants;

public class PlantFactory {
    private final int lowHealth = 50;
    private final int standardHealth = 100;
    private final int highHealth = 1000;
    private final int hugeHealth = 2000;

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
    public Plant CreatePlant(PlantType type, int column, int row) {
        switch (type) {
            case ShootingPlant:
                return new ShootingPlant(column, row, standardHealth);
            default:
                throw new IllegalArgumentException("This is not a correct plant type");
        }
    }
}
