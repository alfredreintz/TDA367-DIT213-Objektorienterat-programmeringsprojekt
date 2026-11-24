package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import se.chalmers.grouop8.pvz.model.TileMap.TileMap;

public class TileView {
    TileMap tileMap;
    ShapeRenderer shapeRenderer;
    TowerView towerView;

    public TileView(ShapeRenderer shapeRenderer, TileMap tileMap ) {
        this.tileMap = tileMap;
        this.shapeRenderer = shapeRenderer;
        this.towerView = new TowerView(shapeRenderer);
    }

    public void render() {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        System.out.println(tileMap.getColumns());
        for (int i = 0; i < tileMap.getColumns(); i++) {
            for (int j = 0; j < tileMap.getRows(); j++) {
                System.out.println(tileMap.getTileValue(new Integer[]{2, 2}));
                if (tileMap.getTileValue(new Integer[]{i, j}) != null) {
                    // Here (x, y) = (i, j)
                    System.out.println("hej"
                    );
                    towerView.render(i, j);
                }
            }
        }
        shapeRenderer.end();

        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.setColor(Color.RED);

        int numCols = tileMap.getColumns();
        int numRows = tileMap.getRows();

        for (int i = 0; i <= numCols; i++) {
            shapeRenderer.line(i, 0,i, numRows);
        }
        for (int i = 0; i <= numRows; i++) {
            shapeRenderer.line(0,  i, numCols, i);
        }
        shapeRenderer.end();
    }
}
