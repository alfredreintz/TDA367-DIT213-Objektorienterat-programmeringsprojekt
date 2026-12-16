package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import se.chalmers.grouop8.pvz.model.TileMap.TileMap;

public class TileView {
    ShapeRenderer shapeRenderer;

    private int numCols;
    private int numRows;

    private final int tileWidth = 1;
    private final int tileHeight = 1;

    public TileView(ShapeRenderer shapeRenderer, int numCols, int numRows) {
        this.shapeRenderer = shapeRenderer;
        this.numCols = numCols;
        this.numRows = numRows;
    }

    /**
     * Draws the tiles and the sky, i.e. the playing field
     */
    public void render() {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        for (int i = 0; i < numCols; i++) {
            for (int j = 0; j < numRows - 1; j++) {
                if ((i + j) % 2 == 0) {
                    shapeRenderer.setColor(Color.GREEN);
                } else {
                    shapeRenderer.setColor(Color.LIME);
                }
                shapeRenderer.rect(i, j, tileWidth, tileHeight);
            }
        }
        shapeRenderer.setColor(Color.SKY);
        for (int i = 0; i < numCols; i++) {
            shapeRenderer.rect(i, numRows - 1, tileWidth, tileHeight);
        }
        shapeRenderer.end();
    }
}
