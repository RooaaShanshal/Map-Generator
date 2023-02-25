package ca.mcmaster.cas.se2aa4.a2.generator;

import ca.mcmaster.cas.se2aa4.a2.io.Structs.*;
import org.junit.jupiter.api.Test;
import org.locationtech.jts.geom.Coordinate;

import java.util.ArrayList;
import java.util.List;

public class MeshGenTest {

    public void printSegments(ArrayList<Segment> segments, ArrayList<Vertex> vertices){
        int i = 0;
        for(Segment s : segments){
            Vertex v1 = vertices.get(s.getV1Idx());
            Vertex v2 = vertices.get(s.getV2Idx());
            System.out.println(i + " V1: " + v1.getX() + " " + v1.getY() + " V2: " + v2.getX() + " " + v2.getY());
            i++;
        }
    }

    public void printTriangle(List<org.locationtech.jts.geom.Polygon> triangle, Mesh m){
        double x, y;
        for(org.locationtech.jts.geom.Polygon t : triangle){
            Coordinate[] c = t.getCoordinates();
            for(Coordinate coordinate : c) {
                x = coordinate.getX();
                y = coordinate.getY();
                System.out.printf("(%.2f, %.2f) ", x, y);
            }
            System.out.println();
        }
        printCentroids(m.getPolygonsList(), m.getVerticesList());
    }

    void printSeg(Polygon p, List<Vertex> vertices, List<Segment> segments){
        Vertex v1, v2;
        for(int s : p.getSegmentIdxsList()){
            v1 = vertices.get(segments.get(s).getV1Idx());
            v2 = vertices.get(segments.get(s).getV2Idx());
            System.out.println(" V1: (" + v1.getX() +"," + v1.getY() + ") V2: (" + v2.getX() + "," + v2.getY() + ")");
        }
    }


    void printN(List<Polygon> polygons){
        int i = 0;
        for(Polygon p : polygons) {
            System.out.println(i + ": ");
            for(int n : p.getNeighborIdxsList()) {
                System.out.print(n + " ");
            }
            System.out.println();
            i++;
        }
    }

    void printVertex(Vertex v){
        System.out.println("("+v.getX()+", "+v.getY()+")");
    }

    void printCentroids(List<Polygon> polygons, List<Vertex> vertices){
        int i = 0;
        for(Polygon p : polygons){
            System.out.print(i + " ");
            printVertex(vertices.get(p.getCentroidIdx()));
            i++;
        }
        printN(polygons);
    }



    public void print(Mesh m){
        int i = 0;
        for(Polygon p: m.getPolygonsList()){
            System.out.println("P"+i);
            printSeg(p, m.getVerticesList(), m.getSegmentsList());
            System.out.println();
            i++;
        }

    }
}
