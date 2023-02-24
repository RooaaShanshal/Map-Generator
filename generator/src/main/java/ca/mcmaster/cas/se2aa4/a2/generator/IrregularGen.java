package ca.mcmaster.cas.se2aa4.a2.generator;

import ca.mcmaster.cas.se2aa4.a2.io.Structs.Mesh;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Polygon;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Segment;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Vertex;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Point;

import java.util.ArrayList;
import java.util.List;


public class IrregularGen extends MeshGen{

    int num_polygons;
    public IrregularGen(){
        num_polygons = 6;
    }
    public IrregularGen(int num_polygons){
        this.num_polygons = num_polygons;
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
        List<org.locationtech.jts.geom.Polygon> triangles = i.delaunay();
        delaunayVertices(triangles);
        printCentroids();
        return Mesh.newBuilder().addAllPolygons(polygons).addAllSegments(segments).addAllVertices(vertices).build();
    }


    void setPolygons(ArrayList<Coordinate[]> c){
        int i = 0;
        for(Coordinate[] coordinates : c){
                //System.out.println("P"+i);
                setSegments(coordinates);
            i++;
        }
    }

    private void setSegments(Coordinate[] coordinates){
        int i = -1;
        int j;
        ArrayList<Integer> segIdx = new ArrayList<>();
        for(Coordinate coordinate : coordinates){
            double x = setCoordinate(coordinate.getX());
            double y = setCoordinate(coordinate.getY());
            //System.out.println(x + " " + y);
            Vertex v = Vertex.newBuilder().setX(x).setY(y).build();
            j = i;
            i = contains(v);
            if(i == -1){
                vertices.add(v);
                i = vertices.size()-1;
            }
            if(j!=-1 && i != j){
                Segment s = Segment.newBuilder().setV1Idx(j).setV2Idx(i).build();
                int seg = contains(s);
                if(seg == -1){
                    segments.add(s);
                    seg = segments.size()-1;
                }
                segIdx.add(seg);
            }
        }
        makePoly(segIdx);
    }

    public void printSegments(Polygon p){
        Vertex v1, v2;
        for(int s : p.getSegmentIdxsList()){
            v1 = vertices.get(segments.get(s).getV1Idx());
            v2 = vertices.get(segments.get(s).getV2Idx());
            //System.out.println(" V1: (" + v1.getX() +"," + v1.getY() + ") V2: (" + v2.getX() + "," + v2.getY() + ")");
        }
    }


    private void makePoly(ArrayList<Integer> segmentsIdx){
        Polygon p = Polygon.newBuilder().addAllSegmentIdxs(segmentsIdx).build();
        int i = contains(p);
        if(i == -1) {
            polygons.add(p);
            i = polygons.size() -1;
        }
        printSegments(polygons.get(i));
    }

    private double setCoordinate(double i){
        return make2Decimal(i);
    }

    public void printPolygons(){
        int i = 0;
        Vertex v1, v2;
        for(Polygon p : polygons){
           // System.out.println("P"+i);
            i++;
        }
    }

    public void addCentroids(ArrayList<Point> p){
        double x, y;
        int idx;
        for(int i = 0; i<p.size(); i++){
            x = make2Decimal(p.get(i).getX());
            y = make2Decimal(p.get(i).getY());
      //      System.out.println(x + " " + y);
            Vertex v = Vertex.newBuilder().setX(x).setY(y).build();
            idx = contains(v);
            if(idx == -1){
                vertices.add(v);
                idx = vertices.size()-1;
            }
            Polygon polygon = Polygon.newBuilder(polygons.get(i)).setCentroidIdx(idx).build();
            polygons.set(i, polygon);
        }
    }

    public Vertex coordToVertex(Coordinate c){
        double x = make2Decimal(c.getX());
        double y = make2Decimal(c.getY());
        Vertex v = Vertex.newBuilder().setX(x).setY(y).build();
        return v;
    }

    public void printVertex(Vertex v){
        System.out.println("("+v.getX()+", "+v.getY()+")");
    }

    public void printCentroids(){
        int i = 0;
        for(Polygon p : polygons){
            System.out.print(i + " ");
            printVertex(vertices.get(p.getCentroidIdx()));
            i++;
        }
        printN();
    }

    void printN(){
        for(Polygon p : polygons) {
            for(int n : p.getNeighborIdxsList()) {
                System.out.print(n + " ");
            }
            System.out.println();
        }
    }


    public boolean neighbourDuplicate(Polygon p, int idx){
        for(int idxP : p.getNeighborIdxsList()){
            if(idxP == idx)
                return false;
        }
        return true;
    }

    public void makeNeighbour(int[] polyIdx){
        for(int i = 0; i<polyIdx.length; i++){
            int idx1 = polyIdx[i];
            Polygon p1 = polygons.get(idx1);
            for(int j = 1; j<polyIdx.length; j++){
                int idx2 = polyIdx[j];
                Polygon p2 = polygons.get(idx2);
                if(neighbourDuplicate(p1, idx2)) {
                    Polygon polygon1 = Polygon.newBuilder(p1).addNeighborIdxs(polyIdx[j]).build();
                    Polygon polygon2 = Polygon.newBuilder(p2).addNeighborIdxs(polyIdx[i]).build();
                    polygons.set(idx1, polygon1);
                    polygons.set(idx2, polygon2);
                }
            }
        }
    }

    public int[] findNeighbourIdx(Vertex[] vertex){
        int[] polyIdx = new int[vertex.length];
        int j = 0;
        for(int i = 0; i<polygons.size(); i++){
            int idx = polygons.get(i).getCentroidIdx();
            Vertex v1 = vertices.get(idx);
            for(Vertex v2 : vertex){
                if(equals(v1, v2)){
                    polyIdx[j] = i;
                }
            }
        }
        return polyIdx;
    }

    public void delaunayVertices(List<org.locationtech.jts.geom.Polygon> triangles){
        for(org.locationtech.jts.geom.Polygon p : triangles){
            Coordinate[] c = p.getCoordinates();
            Vertex[] ver = new Vertex[c.length];
            int i = 0;
            for(Coordinate co : c){
                ver[i] = coordToVertex(co);
                i++;
            }
            int[] polyIdx = findNeighbourIdx(ver);
            makeNeighbour(polyIdx);
        }
    }
}
