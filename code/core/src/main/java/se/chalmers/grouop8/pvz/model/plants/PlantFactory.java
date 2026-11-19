package se.chalmers.grouop8.pvz.model.plants;

public class PlantFactory {
    private int standardHealth = 100;

    public Plant CreatePlant(PlantType type, int column, int row) {
        switch (type) {
            case ShootingPlant:
                return new ShootingPlant(column, row, standardHealth);
            default:
                throw new IllegalArgumentException("This is not a correct plant type");
        }
    }
}
