package ca.mcmaster.cas.se2aa4.a2.island.map;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;

import java.util.ArrayList;
import java.util.HashMap;

public class Map {
    public HashMap<Integer, Tile> tiles = new HashMap<>();
    Structs.Mesh m;
    ArrayList<Tile> oceans;
    ArrayList<Tile> lands;
    ArrayList<Tile> sandsO;
    ArrayList<Tile> sandsL;
    ArrayList<Tile> lakes;

    public Map(Structs.Mesh m){
        this.m = m;
        oceans = new ArrayList<>();
        lands = new ArrayList<>();
        sandsO = new ArrayList<>();
        sandsL = new ArrayList<>();
        lakes = new ArrayList<>();
        makeTiles();
    }

    public ArrayList<Tile> getLands(){
        return lands;
    }
    public ArrayList<Tile> getSandsO(){
        return sandsO;
    }
    public ArrayList<Tile> getSandsL(){
        return sandsL;
    }
    public ArrayList<Tile> getOceans(){
        return oceans;
    }
    public ArrayList<Tile> getLakes() { return lakes; }
    public void addToOceans(Tile t){
        oceans.add(t);
    }
    public void addToLands(Tile t){
        lands.add(t);
    }
    public void addToLakes(Tile t) {lakes.add(t); }
    public void makeTiles(){
        for(int i = 0; i < m.getPolygonsCount(); i++){
            Tile tile = new Tile(m, m.getPolygons(i));
            tiles.put(i, tile);
        }
        makeNeighbours();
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

}
