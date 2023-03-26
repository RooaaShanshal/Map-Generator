package ca.mcmaster.cas.se2aa4.a2.island.map;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.random.Randomness;

import java.util.ArrayList;
import java.util.HashMap;

public class Map {
    public HashMap<Integer, Tile> tiles = new HashMap<>();
    Structs.Mesh m;
    double max_x, max_y;
    ArrayList<Tile> oceans, lands, aquifers, sandsO, sandsL, lakes, biomes;
    ArrayList<Structs.Segment> rivers;
    ArrayList<Segment> islandRivers, mergedRivers;
    Randomness rd;

    public Map(Structs.Mesh m, Randomness rd){
        this.m = m;
        this.rd = rd;
        oceans = new ArrayList<>();
        lands = new ArrayList<>();
        sandsO = new ArrayList<>();
        sandsL = new ArrayList<>();
        lakes = new ArrayList<>();
        biomes = new ArrayList<>();
        rivers = new ArrayList<>();
        aquifers = new ArrayList<>();
        islandRivers = new ArrayList<>();
        mergedRivers = new ArrayList<>();
        makeTiles();
        getMax();
    }

    public Structs.Mesh getM() {
        return m;
    }

    public double getMax_x(){
        return max_x;
    }
    public double getMax_y(){
        return max_y;
    }

    public ArrayList<Tile> getLands(){
        return lands;
    }

    public ArrayList<Tile> getAquifers(){
        return aquifers;
    }
    public ArrayList<Tile> getSandsO(){ return sandsO; }
    public ArrayList<Tile> getSandsL(){ return sandsL; }
    public ArrayList<Tile> getOceans(){
        return oceans;
    }
    public ArrayList<Tile> getLakes() { return lakes; }
    public ArrayList<Structs.Segment> getRivers() { return rivers; }
    public ArrayList<Segment> getMergedRivers(){ return mergedRivers;}

    public ArrayList<Segment> getSegRivers() {
        islandRivers = getIslandSegments(rivers);
        return islandRivers;
    }
    public ArrayList<Segment> getIslandRivers(){ return islandRivers;}

    public void addToOceans(Tile t){
        oceans.add(t);
    }
    public void addToLands(Tile t){
        lands.add(t);
    }
    public void addToLakes(Tile t) {lakes.add(t); }
    public void addToAquifers(Tile t) {aquifers.add(t);}
    public void addToBiomes(Tile t) { biomes.add(t); }
    public void addToRivers(Structs.Segment s) { rivers.add(s); }
    public void setAllRivers(ArrayList<Segment> s){ islandRivers = s;}

    public void setMergedRivers(ArrayList<Segment> s) { mergedRivers = s;}

    public void makeTiles(){
        for(int i = 0; i < m.getPolygonsCount(); i++){
            Tile tile = new Tile(m, m.getPolygons(i),rd);
            tiles.put(i, tile);
        }
        makeNeighbours();
    }

    public void getMax(){
        for(int i = 0; i < m.getVerticesCount(); i++){
            Structs.Vertex v = m.getVertices(i);
            double x = v.getX();
            double y = v.getY();
            if(x > max_x){
                max_x = x;
            }
            if(y > max_y){
                max_y = y;
            }
        }
    }

    public void makeNeighbours(){
        for(int i = 0; i < tiles.size(); i++){
            Tile t = tiles.get(i);
            Structs.Polygon p = m.getPolygons(i);
            for(int j : p.getNeighborIdxsList()){
                Tile tn = tiles.get(j);
                t.setNeighbor(tn);
            }
        }
    }

    public ArrayList<Segment> getIslandSegments(ArrayList<Structs.Segment> segList){
        ArrayList<Segment> islandSeg = new ArrayList<>();
        for(Structs.Segment seg : segList){
            Segment segment = new Segment(seg);
            islandSeg.add(segment);
        }
        return islandSeg;
    }

}
