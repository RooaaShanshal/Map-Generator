package ca.mcmaster.cas.se2aa4.a2.island.river;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.map.*;

import java.util.List;
import java.util.Random;
import java.util.RandomAccess;

public class River {
    Map aMap;
    Structs.Mesh aMesh;

    List<Structs.Segment> segments = aMesh.getSegmentsList();
    List<Structs.Vertex> vertices = aMesh.getVerticesList();

    Structs.Property notBeach;
    Structs.Property Elevation;

    public int getRandomNumber(int min, int max) {
        return (int) ((Math.random() * (max - min)) + min);
    }

    public List<Structs.Vertex> returnVertices(){
        int i = getRandomNumber(0, aMesh.getPolygonsCount());
        Structs.Polygon poly = aMesh.getPolygons(i);
        List<Integer> polySegsIdx = poly.getSegmentIdxsList();
        List<Structs.Vertex> polyVertices = null;
        for(int j = polySegsIdx.get(0); i<polySegsIdx.size(); i++){
            polyVertices.add(aMesh.getVertices(j));
        }

        return polyVertices;

    }

    public void riverSpring(){
        List<Structs.Vertex> polyVert = returnVertices();
        int i = getRandomNumber(0, polyVert.size()-1);

    }

}
