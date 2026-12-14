package se.chalmers.grouop8.pvz.model.TileMap;

import java.util.List;

import se.chalmers.grouop8.pvz.model.plants.*;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class TowerRenderMapper {
    private final Map<Class<? extends Tower>, String[]> texturesMap;

    public final static ArrayList<String> textures = new ArrayList<>(List.of("tower_crossbow", "tower_cannon"));

    /**
     * Creates a Hashmap for all textures
     */
    public TowerRenderMapper() {
        Map<Class<? extends Tower>, String[]> map = new HashMap<>();

        map.put(CrossbowTower.class, new String[]{textures.get(0)});   // tower_crossbow
        map.put(CannonTower.class, new String[]{textures.get(1)});     // tower_cannon
        map.put(ProductionTower.class, new String[]{textures.get(0)});
        map.put(ShootingTower.class, new String[]{textures.get(0)});

        this.texturesMap = map;
    }

    public RenderEntity createEntity(Tower tower) {
        String[] keys = texturesMap.get(tower.getClass());

        if (keys == null || keys[0] == null) {
            throw new IllegalArgumentException(
                "No texture registered for " + tower.getClass().getSimpleName());
        }

        return new RenderEntity(tower.getColumn(), tower.getRow(), RenderType.TOWER, keys);
    }
}
