package ca.mcmaster.cas.se2aa4.a2.generator;

import ca.mcmaster.cas.se2aa4.a2.io.Structs.*;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Point;

import java.util.ArrayList;
import java.util.List;

public class Relaxation extends IrregularGen{
    int iterations;

    public Relaxation(int iterations){
        this.iterations = iterations;
    }

    public Relaxation(){
        iterations = 3;
    }

    public Mesh generateMesh(){
        IrregularMesh i = new IrregularMesh();
        i.generate(width, height, num_polygons);
        ArrayList<Coordinate[]> c = i.getVoronoi();
        ArrayList<Point> centroids = i.getCentroids();
        setPolygons(c);
        addCentroids(centroids);
        generateVerticesColors();
        generateSegmentsColors();
        generatePolygonsWithColors();
        return Mesh.newBuilder().addAllPolygons(polygons).addAllSegments(segments).addAllVertices(vertices).build();
    }

    public Mesh generateMesh(List<Vertex> vertices){
        IrregularMesh i = new IrregularMesh();
        i.setCoord(vertices);
        ArrayList<Coordinate[]> c = i.getVoronoi();
        ArrayList<Point> centroids = i.getCentroids();
        setPolygons(c);
        addCentroids(centroids);
        generateVerticesColors();
        generateSegmentsColors();
        generatePolygonsWithColors();
        return Mesh.newBuilder().addAllPolygons(polygons).addAllSegments(segments).addAllVertices(vertices).build();
    }

    public void reset(){
        polygons.clear();
        segments.clear();
        vertices.clear();
    }

    public void removeVertices(Polygon p){
        int segIdx = p.getSegmentIdxs(0);
        Segment seg = segments.get(0);
        int vertexIdx = seg.getV1Idx();
        vertices.remove(vertexIdx);
    }

    public Mesh Iteration(){
        Mesh aMesh = generateMesh();
        List<Vertex> vertexArrayList;
        for(int i = 0; i<iterations; i++){
            for(Polygon p : polygons){
                removeVertices(p);
            }
            vertexArrayList = aMesh.getVerticesList();
            reset();
            aMesh = generateMesh(vertexArrayList);
        }
        return aMesh;
    }

}