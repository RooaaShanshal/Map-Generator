package ca.mcmaster.cas.se2aa4.a2.island;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class Map {
    public HashMap<Integer, Tile> tiles;

    public Map(Structs.Mesh m){
        for(int i = 0; i < m.getPolygonsCount(); i++){
            Tile tile = new Tile(m, m.getPolygons(i));
            tiles.put(i, tile);
        }
        for(int i = 0; i < tiles.size(); i++){
            Tile t = tiles.get(i);
            Structs.Polygon p = m.getPolygons(i);
            t.setNeighbors(m, p);
            tiles.put(i, t);
        }
    }

}
