package ca.mcmaster.cas.se2aa4.a2.generator;

import ca.mcmaster.cas.se2aa4.a2.io.Structs.*;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Polygon;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Point;

import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Relaxation extends IrregularGen{
    int iterations;

    public Relaxation(int iterations){
        this.iterations = iterations;
    }

    public Relaxation(int num, int iterations){
        super(num);
        this.iterations = iterations;
    }

    public Relaxation(){
        iterations = 0;
    }

    public Mesh generateMesh(List<Vertex> vertices){
        IrregularMesh i = new IrregularMesh();
        i.setCoord(vertices);
        ArrayList<Coordinate[]> c = i.getVoronoi();
        ArrayList<Point> centroids = i.getCentroids();
        reset();
        setPolygons(c);
        addCentroids(centroids);
        return Mesh.newBuilder().addAllPolygons(polygons).addAllSegments(segments).addAllVertices(vertices).build();
    }


    public void reset(){
        polygons.clear();
        segments.clear();
        vertices.clear();
    }

    public int removeVertices(Polygon p){
        int segIdx = p.getSegmentIdxs(0);
        Segment seg = segments.get(segIdx);
        int vertexIdx = seg.getV1Idx();
        return vertexIdx;
    }

    public void print(){
        int i = 0;
        for(Polygon p: polygons){
            System.out.println("P"+i);
            for(int sehIdx: p.getSegmentIdxsList()){
                Segment s = segments.get(sehIdx);
                System.out.println("V1: " + s.getV1Idx() + " V2: " + s.getV2Idx());
            }
            System.out.println();
            i++;
        }
    }


    public Mesh generateMesh(){
        IrregularMesh i = new IrregularMesh();
        i.generate(width, height, num_polygons);
        ArrayList<Coordinate[]> c = i.getVoronoi();
        ArrayList<Point> centroids = i.getCentroids();
        setPolygons(c);
        return Mesh.newBuilder().addAllPolygons(polygons).addAllSegments(segments).addAllVertices(vertices).build();
    }

    public Mesh Generate(){
        generateVerticesColors();
        //printVertexColor();
        generateSegmentsColors();
        generatePolygonsWithColors();
        return Mesh.newBuilder().addAllVertices(vertices).addAllSegments(segments).addAllPolygons(polygons).build();
    }

    public Mesh iteration(){
        Mesh aMesh = generateMesh();
        for (int i = 0; i < iterations; i++) {
            aMesh = test();
        }
        aMesh = Generate();
        return aMesh;
    }

    void printVertexColor(){
        System.out.println("We're in print color");
        int i = 0;
        for(Vertex v : vertices){
            System.out.print(i + ": ");
            System.out.println(extractColor(v.getPropertiesList()));
            i++;
        }
    }

    void adjustV(ArrayList<Integer> v){
        for(int i : v){
            try {
                System.out.println(i + " " + vertices.size());
                vertices.remove(i);
            }catch (IndexOutOfBoundsException e){}
        }
    }

    public Mesh test(){
        Mesh aMesh;
        int idx = 0;
        ArrayList<Integer> vertices_to_remove = new ArrayList<>();
        for (Polygon p : polygons) {
            System.out.println(idx);
            vertices_to_remove.add(removeVertices(p));
            idx++;
        }
        Collections.sort(vertices_to_remove);
        Collections.reverse(vertices_to_remove);
        adjustV(vertices_to_remove);
        aMesh = generateMesh(vertices);
        return aMesh;
    }
}