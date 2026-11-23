package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import se.chalmers.grouop8.pvz.model.TileMap.TileMap;

public class TileView {
    TowerView towerView = new TowerView();

    TileMap tileMap;
    int columns;
    int rows;
    ShapeRenderer shapeRenderer;

    public TileView(TileMap tileMap, ShapeRenderer shapeRenderer) {
        this.tileMap = tileMap;
        this.shapeRenderer = shapeRenderer;
        columns = tileMap.getColumn();
        rows = tileMap.getRow();
    }

    public void update() {
        for (int i = 0; i < columns; i++) {
            for (int j = 0; j < rows; j++) {
                if (tileMap.getTileValue(new Integer[]{i, j}) != null) {
                    // Here (x, y) = (i, j)
                    towerView.drawTower(i, j);
                }
            }
        }

        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.setColor(Color.RED);

        int numCols = tileMap.getColumn();
        int numRows = tileMap.getRow();

        for (int i = 0; i <= numCols; i++) {
            shapeRenderer.line(i, 0,i, numRows);
        }
        for (int i = 0; i <= numRows; i++) {
            shapeRenderer.line(0,  i, numCols, i);
        }
        shapeRenderer.end();
    }
}
