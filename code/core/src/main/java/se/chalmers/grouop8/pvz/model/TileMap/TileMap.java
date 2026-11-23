package se.chalmers.grouop8.pvz.model.TileMap;

import se.chalmers.grouop8.pvz.model.plants.Tower;

import java.util.HashMap;

public class TileMap {

    private HashMap<Integer[],Tower> tiles;
    private int row;
    private int column;


    public TileMap(int row, int column){
        this.row = row;
        this.column = column;
    }

    public HashMap<Integer[], Tower> getTiles() {
        return tiles;
    }



    /**
     *
     * The create method, which initializes the grid
     *
     *
     */
    public void create(){
        tiles = new HashMap<>();

        for (int i = 0; i < column; i++){
            for (int j = 0; j < row; j++){
                tiles.put(new Integer[]{i,j}, null);
            }
        }
    }


    /**
     * Takes an x and y position and floors it in order to
     * find the corresponding starting x,y value for a tile
     *
     * @param x The x value
     * @param y The y value
     * @return An array of two integers, the floored floats.
     */
    public Integer[] findTile(float x, float y){
        return new Integer[]{(int)(Math.floor(x)), (int)Math.floor(y)};
    }

}
