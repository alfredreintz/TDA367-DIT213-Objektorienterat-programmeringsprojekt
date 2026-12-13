package se.chalmers.grouop8.pvz.model.TileMap;

import java.util.List;
import se.chalmers.grouop8.pvz.model.plants.CannonTower;
import se.chalmers.grouop8.pvz.model.plants.ProductionTower;
import se.chalmers.grouop8.pvz.model.plants.ShootingTower;
import se.chalmers.grouop8.pvz.model.plants.Tower;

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

        map.put(ShootingTower.class, new String[]{textures.get(0)});
        map.put(ProductionTower.class, new String[]{textures.get(0)});
        map.put(CannonTower.class, new String[]{textures.get(0)});

        this.texturesMap = map;
    }


    /**
     * Creates a RenderEntity to parse over to the View
     * @param tower input Tower
     * @return RenderEntity
     */
    public RenderEntity createEntity(Tower tower) {
        String[] keys = texturesMap.get(tower.getClass());

        if (keys[0] == null) {
            throw new IllegalArgumentException("This texture doesn't exist yet");
        }

        return new RenderEntity(tower.getColumn(), tower.getRow(), RenderType.TOWER, keys);
    }
}
