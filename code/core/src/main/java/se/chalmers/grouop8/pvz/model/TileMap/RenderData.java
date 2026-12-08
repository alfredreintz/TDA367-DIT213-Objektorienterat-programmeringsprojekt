package se.chalmers.grouop8.pvz.model.TileMap;

import java.util.ArrayList;

public class RenderData {
    private final ArrayList<RenderEntity> entities;

    public RenderData(ArrayList<RenderEntity> entities) {
        this.entities = entities;
    }

    public ArrayList<RenderEntity> getEntities() {
        return entities;
    }
}
