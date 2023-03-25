package ca.mcmaster.cas.se2aa4.a2.island.Water;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.map.*;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.random.Randomness;

import java.util.*;

import static ca.mcmaster.cas.se2aa4.a2.island.map.Type.*;

public class RiverGen {
    Structs.Mesh aMesh;
    Tile tile;
    List<Structs.Polygon> polygons;
    Map map;
    final int max = 30;
    int length, first_vertex_idx, second_vertex_idx;
    Randomness rd;
    public RiverGen(Map m, Randomness rd){
        length = 0;
        map = m;
        aMesh = map.getM();
        polygons = aMesh.getPolygonsList();
        this.rd = rd;
        int i = rd.randomInt(0, map.getLands().size() - 1);
        tile = map.getLands().get(i);
        first_vertex_idx = aMesh.getSegments(tile.getPolygon().getSegmentIdxs(0)).getV1Idx();
    }
    public Map createRiver(){
        boolean b;
        do{
            b = getNextTile();
        }while(b && length < max);

        for(Structs.Segment s : map.getRivers()){
            System.out.println(s);
        }
        return map;
    }

    public void printInformation(Tile t){
        System.out.println("-------------------Tile Information -------------------");
        System.out.println("Elevation: " + t.getElevation());
        System.out.println("Vertices: ");
        for(int s : t.getPolygon().getSegmentIdxsList()){
            Structs.Segment segment = aMesh.getSegments(s);
            System.out.println(segment);
        }

    }
    public Boolean getNextTile(){
        System.out.println("First index : " + first_vertex_idx);
        printInformation(tile);
        double min = tile.getElevation();
        Tile minT = tile;
        boolean b = false;
        for(Tile t : tile.getNeighbors()){
            printInformation(t);
            double e = t.getElevation();
            if(min >= e){
                for(int i : getNeighbor(t.getPolygon())){
                    if(!exists(i)) {
                        b = true;
                        min = e;
                        minT = t;
                        second_vertex_idx = i;
                        break;
                    }
                }
            }
        }
        if(minT.getType().equals(LAKE) || minT.getType().equals(OCEAN)){
            return false;
        }
        if(b){
            length++;
            Structs.Segment s = Structs.Segment.newBuilder().setV1Idx(first_vertex_idx).setV2Idx(second_vertex_idx).build();
            first_vertex_idx = second_vertex_idx;
            map.addToRivers(s);
            tile = minT;
        }
        else{
            for(int idx : getNeighbor(tile.getPolygon())){
                if(!exists(idx)) {
                    b = true;
                    second_vertex_idx = idx;
                    length++;
                    Structs.Segment s = Structs.Segment.newBuilder().setV1Idx(first_vertex_idx).setV2Idx(second_vertex_idx).build();
                    first_vertex_idx = second_vertex_idx;
                    map.addToRivers(s);
                    break;
                }
            }
        }
        return b;
    }

    public boolean exists(int idx){
        Structs.Vertex second_vertex = aMesh.getVertices(idx);
        for(Structs.Segment s : map.getRivers()){
            Structs.Vertex v1 = aMesh.getVertices(s.getV1Idx());
            Structs.Vertex v2 = aMesh.getVertices(s.getV2Idx());
            if(equals(v1, second_vertex) || equals(v2, second_vertex)){
                return true;
            }
        }
        return false;
    }
    public ArrayList<Integer> getNeighbor(Structs.Polygon p){
        ArrayList<Integer> vertex_idx = new ArrayList<>();
        Structs.Vertex first_vertex = aMesh.getVertices(first_vertex_idx);
        for(int segment_idx : p.getSegmentIdxsList()){
            Structs.Segment s = aMesh.getSegments(segment_idx);
            int v1_idx = s.getV1Idx();
            int v2_idx = s.getV2Idx();
            Structs.Vertex v1 = aMesh.getVertices(v1_idx);
            Structs.Vertex v2 = aMesh.getVertices(v2_idx);
            if(equals(v1, first_vertex)){
                vertex_idx.add(v2_idx);
            }
            else if(equals(v2, first_vertex)){
                vertex_idx.add(v1_idx);
            }
        }
        return vertex_idx;
    }
    public Boolean equals(Structs.Vertex v1, Structs.Vertex v2){
        return v1.getX() == v2.getX() && v1.getY() == v2.getY();
    }
    public int getRandomNumber(int min, int max) {
        return (int) ((Math.random() * (max - min)) + min);
    }
}
