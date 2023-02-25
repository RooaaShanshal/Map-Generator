package ca.mcmaster.cas.se2aa4.a2.generator;

import ca.mcmaster.cas.se2aa4.a2.io.Structs.*;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Polygon;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Point;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Relaxation extends IrregularGen{
    int iterations;
    IrregularMesh i = new IrregularMesh();

    public Relaxation(int iterations){
        this.iterations = iterations;
    }

    public Relaxation(int num, int iterations){
        super(num);
        this.iterations = iterations;
    }

    public Mesh generate(){
        firstIteration();
        for (int i = 0; i < iterations; i++) {
            iteration();
        }
        return getColors();
    }

    private void firstIteration(){
        i.generate(width, height, num_polygons);
        ArrayList<Coordinate[]> c = i.getVoronoi();
        i.getCentroids();
        setPolygons(c);
    }

    private void iteration(){
        ArrayList<Integer> vertices_to_remove = new ArrayList<>();
        for (Polygon p : polygons) {
            vertices_to_remove.add(removeVertices(p));
        }
        Collections.sort(vertices_to_remove);
        Collections.reverse(vertices_to_remove);
        adjustV(vertices_to_remove);

        generateMesh(vertices);
    }

    private int removeVertices(Polygon p){
        int segIdx = p.getSegmentIdxs(0);
        Segment seg = segments.get(segIdx);
        return seg.getV1Idx();
    }

    private void adjustV(ArrayList<Integer> v){
        for(int i : v){
            try {
                vertices.remove(i);
            }catch (IndexOutOfBoundsException e){
                System.out.println("Already removed that index");
            }
        }
    }
    private void generateMesh(List<Vertex> vertices){
        i.setCoord(vertices);
        ArrayList<Coordinate[]> c = i.getVoronoi();
        ArrayList<Point> centroids = i.getCentroids();
        reset();
        setPolygons(c);
        addCentroids(centroids);
    }

    private Mesh getColors(){
        triangles = i.delaunay();
        delaunayVertices(triangles);
        generateVerticesColors();
        generateSegmentsColors();
        generatePolygonsWithColors();
        return Mesh.newBuilder().addAllVertices(vertices).addAllSegments(segments).addAllPolygons(polygons).build();
    }

    private void reset(){
        polygons.clear();
        segments.clear();
        vertices.clear();
    }

}