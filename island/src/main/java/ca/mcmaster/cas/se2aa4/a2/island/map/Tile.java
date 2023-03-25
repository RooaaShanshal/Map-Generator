package ca.mcmaster.cas.se2aa4.a2.island.map;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.biome.BiomeType;
import ca.mcmaster.cas.se2aa4.a2.island.random.Randomness;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Tile {
    private final Structs.Vertex centroid;
    List<Tile> neighbors = new ArrayList<>();
    Type type;
    Structs.Polygon polygon;
    double x, y;
    double elevation;
    double volume;
    double humidity;
    BiomeType biome;
    int max = 25;
    int min = 15;
    Randomness rd;
    public Tile(Structs.Mesh m, Structs.Polygon p, Randomness rd){
        centroid = m.getVertices(p.getCentroidIdx());
        x = centroid.getX();
        y = centroid.getY();
        elevation = 1;
        polygon = p;
        this.rd = rd;
    }

    public List<Tile> getNeighbors(){
        return neighbors;
    }

    public double getElevation(){
        return elevation;
    }

    public void setElevation(double e){
        elevation = e;
    }
    public double getHumidity() { return humidity; }
    public void setHumidity(double h) { humidity = h; }
    public double getVolume() { return volume;}
    public void setVolume(double v) { volume = v;}
    public BiomeType getBiome() { return  biome; }
    public void setBiome(BiomeType b) { biome = b; }
    public Structs.Polygon getPolygon(){
        return polygon;
    }
    public void setNeighbor(Tile t){
        neighbors.add(t);
    }
    public Structs.Vertex getCentroid(){
        return centroid;
    }
    public double getX(){
        return x;
    }
    public double getY(){
        return y;
    }

    public void setType(Type t){
        type = t;
        if(t.equals(Type.OCEAN)){
            setElevation(0);
        }
        if(t.equals(Type.LAND)){
            setElevation(Math.floor(rd.randomDoubleMath() *(max - min + 1) + min));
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
