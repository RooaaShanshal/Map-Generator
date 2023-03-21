package ca.mcmaster.cas.se2aa4.a2.island.map;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;

import java.util.ArrayList;
import java.util.List;

public class Tile {
    private final Structs.Vertex centroid;
     List<Tile> neighbors = new ArrayList<>();
    Type type;
    Structs.Polygon polygon;
    float elevation;

    public Tile(Structs.Mesh m, Structs.Polygon p){
        centroid = m.getVertices(p.getCentroidIdx());
        polygon = p;
    }

    public void setElevation(float e){
        elevation = e;
    }

    public Structs.Polygon getPolygon(){
        return polygon;
    }

    public void setNeighbor(Tile t){
        neighbors.add(t);
    }

    public Structs.Vertex getCentroid(){
        return centroid;
    }

    public void setType(Type t){
        type = t;
        if(t.equals(Type.OCEAN)){
            elevation = 0;
        }
    }

    public Type getType(){
        return type;
    }
    public boolean equals(Object o){
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Tile tile = (Tile) o;
        return centroid.equals(tile.getCentroid());
    }

}
