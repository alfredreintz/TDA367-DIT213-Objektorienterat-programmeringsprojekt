package se.chalmers.grouop8.pvz;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

import se.chalmers.grouop8.pvz.controller.GameController;
import se.chalmers.grouop8.pvz.model.GameModel;
import se.chalmers.grouop8.pvz.model.ModelConfig;
import se.chalmers.grouop8.pvz.screens.MainMenuScreen;
import se.chalmers.grouop8.pvz.screens.MenuStates;
import se.chalmers.grouop8.pvz.view.GameView;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    GameView gameView;
    FitViewport viewport;
    GameModel model;
    GameController gameController;
    MainMenuScreen mainMenu;
    MenuStates state;
    SpriteBatch batch;
    BitmapFont font;

    @Override
    public void create() {
        viewport = new FitViewport(ModelConfig.WIDTH_COLUMNS, ModelConfig.HEIGHT_COLUMNS);
        model = new GameModel(ModelConfig.WIDTH_COLUMNS, ModelConfig.HEIGHT_COLUMNS);
        gameView = new GameView(viewport, ModelConfig.WIDTH_COLUMNS, ModelConfig.HEIGHT_COLUMNS);
        gameController = new GameController(viewport, GameModel.getTileMap(), model.getPlayer());
        batch = new SpriteBatch();
        font = new BitmapFont();

        mainMenu = new MainMenuScreen();
        state = MenuStates.MAINMENU;

        //Observer patterns
        model.getPlayer().subscribe(gameView.getShopView());
    }

    @Override
    public void render() {
        if(state == MenuStates.GAME) {
            ScreenUtils.clear(0, 0, 0,0);
            viewport.apply();
            gameView.render(gameController.getRenderData());
            model.update();
            if (Gdx.input.isKeyPressed(Keys.P)) {
                state = MenuStates.MAINMENU;
            }
        } else if (state == MenuStates.MAINMENU) {
            ScreenUtils.clear(0, 0, 0,0);
            batch.begin();
            font.draw(batch, "Title Screen!", Gdx.graphics.getWidth()*.25f, Gdx.graphics.getHeight() * .75f);
            font.draw(batch, "Click the circle to win.", Gdx.graphics.getWidth()*.25f, Gdx.graphics.getHeight() * .5f);
            font.draw(batch, "Press space to play.", Gdx.graphics.getWidth()*.25f, Gdx.graphics.getHeight() * .25f);
            batch.end();
		    if (Gdx.input.isKeyPressed(Keys.SPACE)) {
                state = MenuStates.GAME;
            }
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
