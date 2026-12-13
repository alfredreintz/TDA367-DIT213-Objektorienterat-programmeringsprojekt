package se.chalmers.grouop8.pvz.model;

public class GameState {
    private static MenuStates gameState;

    public static MenuStates getGameState() {
        return gameState;
    }

    public static void setGameState(MenuStates state) {
        gameState = state;
    }
}
