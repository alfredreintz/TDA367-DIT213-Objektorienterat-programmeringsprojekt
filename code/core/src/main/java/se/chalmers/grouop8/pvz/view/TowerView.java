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
        shapeRenderer.circle((float) (x+0.5), (float) (y+0.5), 0.4f, 64);
        shapeRenderer.circle((float) (x+0.5), (float) (y+0.5), 0.35f, 64);
        shapeRenderer.circle((float) (x+0.5), (float) (y+0.5), 0.3f, 64);
    }
}
