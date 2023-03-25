package ca.mcmaster.cas.se2aa4.a2.island.Water;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.map.*;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import java.util.*;

import static ca.mcmaster.cas.se2aa4.a2.island.map.Type.*;

public class River {
    Structs.Mesh aMesh;
    Tile tile;
    List<Structs.Polygon> polygons;
    Map map;
    final int max = 30;
    int numOfRivers;
    int length, first_vertex_idx, second_vertex_idx;
    public River(Map m, int num){
        length = 0;
        map = m;
        aMesh = map.getM();
        polygons = aMesh.getPolygonsList();
        numOfRivers = num;
        int i = getRandomNumber(0, map.getLands().size()-1);
        tile = map.getLands().get(i);
        first_vertex_idx = aMesh.getSegments(tile.getPolygon().getSegmentIdxs(0)).getV1Idx();
    }
    public Map create(){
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
                int sIdx = second_vertex_idx;
                if(isNeighbor(t.getPolygon())){
                    if(!exists()) {
                        b = true;
                        min = e;
                        minT = t;
                    }
                    else{
                        second_vertex_idx = sIdx;
                    }
                }
            }
        }
        if(minT.getType().equals(LAKE) || minT.getType().equals(OCEAN)){
            b = false;
        }
        if(b){
            length++;
            Structs.Segment s = Structs.Segment.newBuilder().setV1Idx(first_vertex_idx).setV2Idx(second_vertex_idx).build();
            first_vertex_idx = second_vertex_idx;
            map.addToRivers(s);
            tile = minT;
        }
        return b;
    }

    public boolean exists(){
        Structs.Vertex second_vertex = aMesh.getVertices(second_vertex_idx);
        for(Structs.Segment s : map.getRivers()){
            Structs.Vertex v1 = aMesh.getVertices(s.getV1Idx());
            Structs.Vertex v2 = aMesh.getVertices(s.getV1Idx());
            if(equals(v1, second_vertex) || equals(v2, second_vertex)){
                return true;
            }
        }
        return false;
    }
    public Boolean isNeighbor(Structs.Polygon p){
        Structs.Vertex first_vertex = aMesh.getVertices(first_vertex_idx);
        for(int segment_idx : p.getSegmentIdxsList()){
            Structs.Segment s = aMesh.getSegments(segment_idx);
            int v1_idx = s.getV1Idx();
            int v2_idx = s.getV2Idx();
            Structs.Vertex v1 = aMesh.getVertices(v1_idx);
            Structs.Vertex v2 = aMesh.getVertices(v2_idx);
            if(equals(v1, first_vertex)){
                second_vertex_idx = v2_idx;
                System.out.println("new second index");
                return true;
            }
            else if(equals(v2, first_vertex)){
                System.out.println("new second index");
                second_vertex_idx = v1_idx;
                return true;
            }
        }
        return false;
    }
    public Boolean equals(Structs.Vertex v1, Structs.Vertex v2){
        return v1.getX() == v2.getX() && v1.getY() == v2.getY();
    }
    public int getRandomNumber(int min, int max) {
        return (int) ((Math.random() * (max - min)) + min);
    }
}
