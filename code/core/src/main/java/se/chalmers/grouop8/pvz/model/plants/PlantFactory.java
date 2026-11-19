package se.chalmers.grouop8.pvz.model.plants;

public class PlantFactory {
    private int standardHealth = 100;

    /**
     * Constructs the plant from which type and its location, the factory also adds on
     * the amount of health the plant should have.
     * Function throws exception if a non specified enum is used.
     *
     * @param type
     * @param column
     * @param row
     * @return Plant
     * @throws IllegalArgumentException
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
