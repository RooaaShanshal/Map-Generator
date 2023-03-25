package ca.mcmaster.cas.se2aa4.a2.island.Water;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.map.*;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;

import java.util.*;

import static ca.mcmaster.cas.se2aa4.a2.island.map.Type.*;

public class RiverGen {
    Structs.Mesh aMesh;
    Tile tile;
    List<Structs.Polygon> polygons;
    ArrayList<Structs.Segment> river_seg;
    Map map;
    final int max = 30;
    int length, first_vertex_idx, second_vertex_idx;
    public RiverGen(Map m){
        length = 0;
        map = m;
        aMesh = map.getM();
        polygons = aMesh.getPolygonsList();
        Random r = new Random();
        int i = r.nextInt(map.getLands().size());
        tile = map.getLands().get(i);
        first_vertex_idx = aMesh.getSegments(tile.getPolygon().getSegmentIdxs(0)).getV1Idx();
        river_seg = new ArrayList<>();
    }
    public Map createRiver(){
        boolean b;
        do{
            b = getNextTile();
        }while(b && length < max);
        map.addToRivers(river_seg);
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
        double min = tile.getElevation();
        Tile minT = tile;
        boolean b = false;
        for(Tile t : tile.getNeighbors()){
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
        if(b){
            addRiver(minT);
        }
        else{
            for(int idx : getNeighbor(tile.getPolygon())){
                if(!exists(idx)) {
                    b = true;
                    second_vertex_idx = idx;
                    addRiver(tile);
                    break;
                }
            }
        }
        return b;
    }

    public void addRiver(Tile t){
        length++;
        Structs.Segment s = Structs.Segment.newBuilder().setV1Idx(first_vertex_idx).setV2Idx(second_vertex_idx).build();
        first_vertex_idx = second_vertex_idx;
        river_seg.add(s);
        tile = t;
    }

    public boolean sharesWithWater(int vertex_idx, Tile t){
        for(Tile tile : t.getNeighbors()){
            if(tile.getType().equals(OCEAN) || tile.getType().equals(LAKE)){
                if(shareVertex(tile.getPolygon(), vertex_idx)){
                    return true;
                }
            }
        }
        return false;
    }

    public boolean shareVertex(Structs.Polygon p, int vertex_idx){
        Structs.Vertex v = aMesh.getVertices(vertex_idx);
        for(int seg_idx : p.getSegmentIdxsList()){
            int v1_idx = aMesh.getSegments(seg_idx).getV1Idx();
            int v2_idx = aMesh.getSegments(seg_idx).getV2Idx();
            Structs.Vertex v1 = aMesh.getVertices(v1_idx);
            Structs.Vertex v2 = aMesh.getVertices(v2_idx);
            if(equals(v1, v) || equals(v2, v)){
                return true;
            }
        }
        return false;
    }

    public boolean exists(int idx){
        Structs.Vertex v = aMesh.getVertices(idx);
        for(Structs.Segment s : river_seg){
            Structs.Vertex v1 = aMesh.getVertices(s.getV1Idx());
            Structs.Vertex v2 = aMesh.getVertices(s.getV2Idx());
            if(equals(v1, v) || equals(v2, v)){
                return true;
            }
        }
        return existsSegment(idx);
    }

    public boolean existsSegment(int idx){
        boolean b1 = false, b2 = false;
        Structs.Vertex v = aMesh.getVertices(idx);
        Structs.Vertex first = aMesh.getVertices(first_vertex_idx);
        for(ArrayList<Structs.Segment> segments : map.getRivers()){
            for(Structs.Segment s : segments) {
                Structs.Vertex v1 = aMesh.getVertices(s.getV1Idx());
                Structs.Vertex v2 = aMesh.getVertices(s.getV2Idx());
                if(equals(v1, v) || equals(v2, v)) b1 = true;
                if(equals(v1, first) || equals(v2, first)) b2 = true;
            }
        }
        return b1 && b2;
    }

    public boolean equals(Structs.Segment s1, Structs.Segment s2){
        Structs.Vertex v1_1 = aMesh.getVertices(s1.getV1Idx());
        Structs.Vertex v1_2 = aMesh.getVertices(s1.getV2Idx());
        Structs.Vertex v2_1 = aMesh.getVertices(s2.getV1Idx());
        Structs.Vertex v2_2 = aMesh.getVertices(s2.getV2Idx());
        return (equals(v1_1, v2_1) && equals(v1_2, v2_2)) || (equals(v1_1, v2_2) && equals(v1_2, v2_1));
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
}
