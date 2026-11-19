package se.chalmers.grouop8.pvz.model;

import se.chalmers.grouop8.pvz.model.garden.Garden;

public class Game {
    private final Garden garden;

    public Game(int numCols, int numRows) {
        garden = new Garden(numCols, numRows);
    }

    public Garden getGarden() {
        return garden;
    }
}
