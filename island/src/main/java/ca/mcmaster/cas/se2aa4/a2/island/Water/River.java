package ca.mcmaster.cas.se2aa4.a2.island.Water;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.map.*;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;

import java.util.*;

import static ca.mcmaster.cas.se2aa4.a2.island.map.Type.*;

public class River implements Humidity{

    Tile spring;
    Structs.Mesh aMesh;

    Structs.Polygon springPoly;
    Tile tile;
    List<Structs.Polygon> polygons;
    Map map;
    final int max = 30;
    int i, first_vertex_idx, second_vertex_idx;
    Structs.Vertex first_vertex, second_vertex;

    public River(Map m){
        i = 0;
        map = m;
        aMesh = map.getM();
        polygons = aMesh.getPolygonsList();
        int i = getRandomNumber(0, map.getLands().size()-1);
        tile = map.getLands().get(i);
        Structs.Vertex v = aMesh.getVertices(aMesh.getSegments(tile.getPolygon().getSegmentIdxs(0)).getV1Idx());
        first_vertex = v;
        first_vertex_idx = getIndex(v);
    }

    public int getIndex(Structs.Vertex v){
        for(int i = 0; i<aMesh.getVerticesCount(); i++){
            if(equals(aMesh.getVertices(i), v)){
                return i;
            }
        }
        return 0;
    }

    public Boolean getNextTile(){
        if(tile.getType().equals(OCEAN) || tile.getType().equals(LAKE)){
            return false;
        }
        double min = tile.getElevation();
        Tile minT = tile;
        boolean b = false;
        for(int i = 0; i < tile.getNeighbors().size(); i++){
            Tile t = tile.getNeighbors().get(i);
            double e = t.getElevation();
            if(min >= e){
                if(isNeighbor(t.getPolygon())){
                    if(!exists(sharedV(t))) {
                        b = true;
                        min = e;
                        minT = t;
                    }
                }
            }
        }
        if(b && i<max){
            i++;
            shareV(minT);
            Structs.Segment s = Structs.Segment.newBuilder().setV1Idx(first_vertex_idx).setV2Idx(second_vertex_idx).build();
            map.addToRivers(s);
            tile = minT;
        }
        return b;
    }

    public Structs.Vertex sharedV(Tile t){
        Structs.Polygon p1 = t.getPolygon();
        for(int i = 0; i<p1.getSegmentIdxsCount(); i++){
            Structs.Segment s = aMesh.getSegments(p1.getSegmentIdxs(i));
            int v1 = s.getV1Idx();
            int v2 = s.getV2Idx();
            if(equals(first_vertex, aMesh.getVertices(v1))){
                return aMesh.getVertices(v2);
            }

            if(equals(first_vertex, aMesh.getVertices(v2))){
                return aMesh.getVertices(v1);
            }
        }
        return aMesh.getVertices(0);
    }

    public boolean exists(Structs.Vertex v){
        for(Structs.Segment s : map.getRivers()){
            Structs.Vertex v1 = map.getM().getVertices(s.getV1Idx());
            Structs.Vertex v2 = map.getM().getVertices(s.getV2Idx());
            if(equals(v1, v) || equals(v2, v)) {
                return true;
            }
        }
        return false;
    }

    public boolean exists(){
        ArrayList<Structs.Segment> s = map.getRivers();
        if(s.size() == 0){
            return false;
        }
        Structs.Segment segment = s.get(s.size()-1);
        Structs.Vertex v1 = map.getM().getVertices(segment.getV1Idx());
        return equals(v1, second_vertex);
    }

    public Map notFinished(){
        boolean b;
        do{
            b = getNextTile();
            first_vertex_idx = second_vertex_idx;
            first_vertex = second_vertex;
        }while(b && i < max);

        for(Structs.Segment s : map.getRivers()){
            System.out.println(s);
        }
        return map;
    }

    public Boolean isNeighbor(Structs.Polygon p){
        for(Structs.Vertex vertex : returnVertices(p)){
            if(equals(vertex, first_vertex)){
                return true;
            }
        }
        return false;
    }
    public Boolean equals(Structs.Vertex v1, Structs.Vertex v2){
        return v1.getX() == v2.getX() && v1.getY() == v2.getY();
    }

    public void shareV(Tile t){

        Structs.Polygon p1 = t.getPolygon();
        for(int i = 0; i<p1.getSegmentIdxsCount(); i++){
            Structs.Segment s = aMesh.getSegments(p1.getSegmentIdxs(i));
            int v1 = s.getV1Idx();
            int v2 = s.getV2Idx();
            if(equals(first_vertex, aMesh.getVertices(v1))){
                second_vertex = aMesh.getVertices(v2);
                second_vertex_idx = v2;
            }

            if(equals(first_vertex, aMesh.getVertices(v2))){
                second_vertex = aMesh.getVertices(v1);
                second_vertex_idx = v1;
            }
        }
    }



    public int getRandomNumber(int min, int max) {
        return (int) ((Math.random() * (max - min)) + min);
    }
    public Structs.Polygon getRandomPoly(){
        int i = getRandomNumber(0, aMesh.getPolygonsCount());
        return aMesh.getPolygons(i);
    }
    public ArrayList<Structs.Vertex> returnVertices(Structs.Polygon poly){
        List<Integer> polySegsIdx = poly.getSegmentIdxsList();
        ArrayList<Structs.Vertex> polyVertices = new ArrayList<>();
        for(int i = 0; i<polySegsIdx.size(); i++){
            Structs.Segment s = aMesh.getSegments(polySegsIdx.get(i));
            int v1 = s.getV1Idx();
            int v2 = s.getV2Idx();
            polyVertices.add(aMesh.getVertices(v1));
            polyVertices.add(aMesh.getVertices(v2));
        }
        return polyVertices;
    }


    public void getOriginTile(Structs.Polygon p){
        spring = new Tile(aMesh, springPoly);
    }

    public int checkType(Tile t){
        List<Tile> neighbours = t.getNeighbors();
        for(Tile tile : neighbours){
            if(tile.getType() == LAKE ||tile.getType() == OCEAN){
                return 1;
            }
        }
        return 0;
    }

    @Override
    public void setVolume(Tile t){
        t.setVolume(t.getVolume());
    }

}
