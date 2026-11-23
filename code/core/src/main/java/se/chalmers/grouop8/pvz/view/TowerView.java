package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

// Ths is a temporary view, only for visualization and
// ... we probably need to abstract this a lot more later on
public class TowerView {
    ShapeRenderer shapeRenderer;

    public void drawTower(int x, int y) {
        shapeRenderer.setColor(Color.GREEN);
        shapeRenderer.circle(x, y, 0.5f, 64);
        shapeRenderer.end();
    }
}
