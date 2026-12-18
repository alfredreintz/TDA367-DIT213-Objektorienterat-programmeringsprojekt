    package se.chalmers.grouop8.pvz.model.towers;

    public class TowerFactory {
        private static final int lowerHealth = 50;
        private static final int standardHealth = 100;
        private static final int highHealth = 1000;
        private static final int hugeHealth = 2000;

        /**
         * Constructs the tower from which type and its location, the factory also adds on
         * the amount of health the tower should have.
         *
         * @param type of tower
         * @param column position on the grid
         * @param row position on the grid
         * @return Towers
         * @throws IllegalArgumentException if non specified enum is used.
         */
        public static Tower CreateTower(TowerType type, float column, float row) {
            switch (type) {
                case CrossbowTower:
                    return new CrossbowTower(column, row, standardHealth);
                case CannonTower:
                    return new CannonTower(column, row, standardHealth);
                case ProductionTower:
                    return new ProductionTower(column, row, lowerHealth);
                default:
                    throw new IllegalArgumentException("This is not a correct tower type");
            }
        }
    }
