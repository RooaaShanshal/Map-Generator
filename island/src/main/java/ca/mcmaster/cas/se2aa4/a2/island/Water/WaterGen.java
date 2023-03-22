package ca.mcmaster.cas.se2aa4.a2.island.Water;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;

import java.util.List;

abstract public class WaterGen implements Humidity{
    Map map;
    Structs.Mesh aMesh;

    public WaterGen(Map m){
        map = m;
    }
    public Map setHumidity(){
        return map;
    }

    public int getRandomNumber(int min, int max) {
        return (int) ((Math.random() * (max - min)) + min);
    }

    public Structs.Polygon getRandomPoly(){
        int i = getRandomNumber(0, aMesh.getPolygonsCount());
        return aMesh.getPolygons(i);
    }

    public List<Structs.Vertex> returnVertices(Structs.Polygon poly){
        List<Integer> polySegsIdx = poly.getSegmentIdxsList();
        List<Structs.Vertex> polyVertices = null;
        for(int i = polySegsIdx.get(0); i<polySegsIdx.size(); i++){
            polyVertices.add(aMesh.getVertices(i));
        }

        return polyVertices;

    }

}
