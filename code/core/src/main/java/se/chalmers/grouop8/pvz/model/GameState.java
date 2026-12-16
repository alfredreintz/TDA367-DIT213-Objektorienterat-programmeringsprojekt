package se.chalmers.grouop8.pvz.model;

public class GameState {
    // Use states for the menus
    // Either this or using screens (the more proper way) but screens are way more of a hassle to implement with our current architecture
    // Would require quite an effort for refactoring which, in my opinion (Noah), is not worth it at this point
    // States are a small bit more annoying to implement but for the purposes of this project it is completely fine 
    private static MenuStates gameState = MenuStates.MAINMENU;

    public static MenuStates getGameState() {
        return gameState;
    }

    public static void setGameState(MenuStates state) {
        gameState = state;
        if (state == MenuStates.MAINMENU) {
            GameModel.reset();
        }
    }
}
