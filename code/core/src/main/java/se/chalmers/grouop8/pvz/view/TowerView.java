package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import se.chalmers.grouop8.pvz.model.plants.Tower;

import java.awt.*;

// Ths is a temporary view, only for visualization and
// ... we probably need to abstract this a lot more later on
public class TowerView {
    ShapeRenderer shapeRenderer;

    public TowerView(ShapeRenderer shapeRenderer){
        this.shapeRenderer = shapeRenderer;
    }

    public void render(int x, int y) {
        shapeRenderer.setColor(Color.GREEN);
        shapeRenderer.circle(x, y, 0.5f, 64);
        shapeRenderer.end();
    }
}
