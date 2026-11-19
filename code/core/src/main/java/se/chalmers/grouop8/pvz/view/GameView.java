package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import se.chalmers.grouop8.pvz.model.garden.Garden;

public class GameView {
    private final ShapeRenderer shapeRenderer;
    private final Garden garden;

    public GameView(Garden garden) {
        this.garden = garden;
        shapeRenderer = new ShapeRenderer();
    }

    public void render() {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        renderGarden();
        shapeRenderer.end();
    }

    private void renderGarden() {
        shapeRenderer.setColor(Color.RED);

        Integer[] dimensions = garden.getDimensions();
        Integer numCols = dimensions[0];
        Integer numRows = dimensions[1];

        for (int i = 0; i <= numCols; i++) {
            shapeRenderer.line(100 * i, 0, 100 * i, 100 * numRows);
        }
        for (int i = 0; i <= numRows; i++) {
            shapeRenderer.line(0, 100 * i, 100 * numCols, 100 * i);
        }
    }
}
