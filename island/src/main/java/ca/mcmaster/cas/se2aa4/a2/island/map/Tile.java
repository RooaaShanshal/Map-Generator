package ca.mcmaster.cas.se2aa4.a2.island.map;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;

import java.util.ArrayList;
import java.util.List;

public class Tile {
    private Structs.Vertex centroid;
    List<Tile> neighbors;
    Type type;

    public Tile(Structs.Mesh m, Structs.Polygon p){
        centroid = m.getVertices(p.getCentroidIdx());
    }

    public void setNeighbors(Structs.Mesh m, Structs.Polygon p){
        List<Integer> indexNeighbors = p.getNeighborIdxsList();
        List<Tile> newList = new ArrayList<>();
        for(Integer i : indexNeighbors){
            Structs.Polygon p1 = m.getPolygons(i);
            Tile t = new Tile(m, p1);
            newList.add(t);
        }
        this.neighbors = newList;
    }

    public Structs.Vertex getCentroid(){
        return centroid;
    }

    public boolean equals(Object o){
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Tile tile = (Tile) o;
        return centroid.equals(tile.getCentroid());
    }
    public void setType(Type t){
        type = t;
    }
}
