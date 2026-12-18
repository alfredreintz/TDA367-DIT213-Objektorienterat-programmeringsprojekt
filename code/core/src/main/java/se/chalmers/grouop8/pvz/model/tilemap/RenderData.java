package se.chalmers.grouop8.pvz.model.tilemap;

import java.util.ArrayList;

/**
 * Wrapper class for the RenderEntities so that the View only accepts a correct ArrayList
 */
public class RenderData {
    private final ArrayList<RenderEntity> entities;

    public RenderData(ArrayList<RenderEntity> entities) {
        this.entities = entities;
    }

    public ArrayList<RenderEntity> getEntities() {
        return entities;
    }
}
