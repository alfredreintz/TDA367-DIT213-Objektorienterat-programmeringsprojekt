package se.chalmers.grouop8.pvz;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

import se.chalmers.grouop8.pvz.controller.GameController;
import se.chalmers.grouop8.pvz.model.GameModel;
import se.chalmers.grouop8.pvz.model.GameState;
import se.chalmers.grouop8.pvz.model.MenuStates;
import se.chalmers.grouop8.pvz.model.ModelConfig;
import se.chalmers.grouop8.pvz.view.GameView;
import se.chalmers.grouop8.pvz.view.menus.LoseMenuView;
import se.chalmers.grouop8.pvz.view.menus.MainMenuView;
import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.utils.ScreenUtils;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    GameView gameView;
    FitViewport viewport;
    GameModel model;
    GameController gameController;
    MainMenuView mainMenuView;
    LoseMenuView loseMenuView;

    @Override
    public void create() {
        viewport = new FitViewport(ModelConfig.WIDTH_COLUMNS, ModelConfig.HEIGHT_COLUMNS);
        model = new GameModel(ModelConfig.WIDTH_COLUMNS, ModelConfig.HEIGHT_COLUMNS);
        gameView = new GameView(viewport, ModelConfig.WIDTH_COLUMNS, ModelConfig.HEIGHT_COLUMNS, model.getShop());
        gameController = new GameController(viewport, GameModel.getTileMap(), model.getShop());
        mainMenuView = new MainMenuView();
        loseMenuView = new LoseMenuView();
    }

    @Override
    public void render() {
        ScreenUtils.clear(0, 0, 0,0);
        viewport.apply();

        MenuStates gameState = GameState.getGameState();
        if (null != gameState) switch (gameState) {
            case GAME:
                gameView.render(GameModel.getTileMap().createRenderData());
                model.update();
                break;
            case MAINMENU:
                mainMenuView.render(model.getDelta());
                break;
            case LOSEMENU:
                loseMenuView.render(model.getDelta());
                break;
            default:
                break;
        }
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);   // true = (0, 0) hamnar nere till vänster
    }

    @Override
    public void dispose() {

    }
}
