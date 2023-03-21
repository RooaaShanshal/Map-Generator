package ca.mcmaster.cas.se2aa4.a2.island.map;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;

import java.util.ArrayList;
import java.util.HashMap;

public class Map {
    public HashMap<Integer, Tile> tiles = new HashMap<>();
    Structs.Mesh m;
    ArrayList<Tile> oceans = new ArrayList<>();
    ArrayList<Tile> lands = new ArrayList<>();

    public Map(Structs.Mesh m){
        this.m = m;
        makeTiles();
    }

    public ArrayList<Tile> getLands(){
        return lands;
    }

    public ArrayList<Tile> getOceans(){
        return oceans;
    }

    public void addToOceans(Tile t){
        oceans.add(t);
    }

    public void addToLands(Tile t){
        lands.add(t);
    }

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

    public void waterNeighbour(Tile tile){
        Type type = tile.getType();
        if(!type.equals(Type.LAND)){
            System.out.println("gets in the system");
            return;
        }
        for(Tile t : tile.neighbors){
            Type type1 = t.getType();
            System.out.print(type1 + " ");
            if(type1.equals(Type.OCEAN) || type1.equals(Type.LAKE)){
                System.out.println("true");
                tile.setType(Type.SAND);
                return;
            }
        }
        System.out.println();
    }

    public void finish(){
        for(Tile t : tiles.values()){
            waterNeighbour(t);
        }
    }
}
