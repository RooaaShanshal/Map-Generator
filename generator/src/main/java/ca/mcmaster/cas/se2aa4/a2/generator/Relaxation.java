package ca.mcmaster.cas.se2aa4.a2.generator;

import ca.mcmaster.cas.se2aa4.a2.io.Structs.*;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Point;

import java.util.ArrayList;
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
        generatePolygonsWithColors();
        generateVerticesColors();
        generateSegmentsColors();
        return Mesh.newBuilder().addAllPolygons(polygons).addAllSegments(segments).addAllVertices(vertices).build();
    }


    public void reset(){
        polygons.clear();
        segments.clear();
        vertices.clear();
    }

    public void removeVertices(Polygon p){
        int segIdx = p.getSegmentIdxs(0);
        Segment seg = segments.get(segIdx);
        int vertexIdx = seg.getV1Idx();
        vertices.remove(vertexIdx);
    }

    public void print(){
        int i = 0;
        for(Polygon p: polygons){
            System.out.println("P"+i);
            for(int sehIdx: p.getSegmentIdxsList()){
                System.out.print(sehIdx + " ");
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

    public Mesh iteration(){
        Mesh aMesh = generateMesh();
        List<Vertex> vertexArrayList;
        for (int i = 0; i < iterations; i++) {
            //print();
            for (Polygon p : polygons) {
                removeVertices(p);
            }
            vertexArrayList = vertices;
            aMesh = generateMesh(vertexArrayList);
        }
        return aMesh;
    }

}