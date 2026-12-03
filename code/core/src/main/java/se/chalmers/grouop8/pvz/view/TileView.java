package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import se.chalmers.grouop8.pvz.model.TileMap.TileMap;

public class TileView {
    ShapeRenderer shapeRenderer;

    private int numCols;
    private int numRows;

    public TileView(ShapeRenderer shapeRenderer, int numCols, int numRows) {
        this.shapeRenderer = shapeRenderer;
        this.numCols = numCols;
        this.numRows = numRows;
    }

    public void render() {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        for (int i = 0; i < numCols; i++) {
            for (int j = 0; j < numRows - 1; j++) {
                if ((i + j) % 2 == 0) {
                    shapeRenderer.setColor(Color.GREEN);
                } else {
                    shapeRenderer.setColor(Color.LIME);
                }
                shapeRenderer.rect(i, j, 1, 1);
            }
        }
        shapeRenderer.setColor(Color.SKY);
        for (int i = 0; i < numCols; i++) {
            shapeRenderer.rect(i, numRows - 1, 1, 1);
        }
        shapeRenderer.end();
    }
}
