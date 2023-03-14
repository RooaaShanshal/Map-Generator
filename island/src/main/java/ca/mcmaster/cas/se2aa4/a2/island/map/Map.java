package ca.mcmaster.cas.se2aa4.a2.island.map;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;

import java.util.HashMap;

public class Map {
    public HashMap<Integer, Tile> tiles;

    public Map(Structs.Mesh m){
        HashMap<Integer, Tile> newMap = new HashMap<>();
        for(int i = 0; i < m.getPolygonsCount(); i++){
            Tile tile = new Tile(m, m.getPolygons(i));
            newMap.put(i, tile);
        }
        for(int i = 0; i < newMap.size(); i++){
            Tile t = newMap.get(i);
            Structs.Polygon p = m.getPolygons(i);
            t.setNeighbors(m, p);
            newMap.put(i, t);
        }
        this.tiles = newMap;
    }

}
