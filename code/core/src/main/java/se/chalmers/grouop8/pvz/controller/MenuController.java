package se.chalmers.grouop8.pvz.controller;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;

import se.chalmers.grouop8.pvz.model.GameState;
import se.chalmers.grouop8.pvz.model.MenuStates;

public class MenuController extends InputAdapter{
	public boolean keyDown (int keycode) {
		if (keycode == Input.Keys.SPACE) switch (GameState.getGameState()) {
            case GAME:
                return false;
            case MAINMENU:
                GameState.setGameState(MenuStates.GAME);
                return true;
            case LOSEMENU:
                GameState.setGameState(MenuStates.MAINMENU);
                return true;
        }
        return false;
	}
}
