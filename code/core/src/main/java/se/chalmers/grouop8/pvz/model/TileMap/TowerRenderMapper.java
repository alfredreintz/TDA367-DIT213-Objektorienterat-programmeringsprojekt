package se.chalmers.grouop8.pvz.model.TileMap;

import java.util.List;

import se.chalmers.grouop8.pvz.model.towers.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class TowerRenderMapper {
    private final Map<Class<? extends Tower>, String[]> texturesMap;

    public final static ArrayList<String> textures = new ArrayList<>(List.of("tower_guild", "tower_crossbow", "tower_cannon"));

    /**
     * Creates a Hashmap for all textures
     */
    public TowerRenderMapper() {
        Map<Class<? extends Tower>, String[]> map = new HashMap<>();

        map.put(CrossbowTower.class, new String[]{"tower_crossbow"});   // tower_crossbow
        map.put(CannonTower.class, new String[]{"tower_cannon"});     // tower_cannon
        map.put(ProductionTower.class, new String[]{"tower_guild"});

        this.texturesMap = map;
    }

    /**
     * Creates an entity for packing into a framework to send over to the View for processing and drawing.
     * @param tower The class which continas information
     * @return The finished Entity
     */
    public RenderEntity createEntity(Tower tower) {
        String[] keys = texturesMap.get(tower.getClass());

        if (keys == null || keys[0] == null) {
            throw new IllegalArgumentException(
                "No texture registered for " + tower.getClass().getSimpleName());
        }

        return new RenderEntity(tower.getColumn(), tower.getRow(), RenderType.TOWER, keys);
    }
}
