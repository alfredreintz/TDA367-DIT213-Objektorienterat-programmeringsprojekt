package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import se.chalmers.grouop8.pvz.model.Plant;

public class GameView {
    private final ShapeRenderer shapeRenderer;

    public GameView() {
        shapeRenderer = new ShapeRenderer();
    }

    public void render(Plant plant) { // TODO: This should be replaced with some form of standard object that is renderable.

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        shapeRenderer.setColor(Color.GREEN);
        shapeRenderer.rect(plant.getX(), plant.getY(), 40, 40);

        shapeRenderer.end();
    }

    public void dispose() {
        shapeRenderer.dispose();
    }
}
