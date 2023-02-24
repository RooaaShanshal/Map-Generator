package ca.mcmaster.cas.se2aa4.a2.generator;

import ca.mcmaster.cas.se2aa4.a2.io.Structs.Mesh;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Polygon;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Segment;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Vertex;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Point;

import java.util.ArrayList;
import java.util.Arrays;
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


    public boolean neighbourDuplicate(Polygon p, int idx){
        for(int idxP : p.getNeighborIdxsList()){
            if(idxP == idx)
                return false;
        }
        return true;
    }

    public void makeNeighbour(int[] polyIdx){
        for(int idx1 = 0; idx1<polyIdx.length; idx1++){
            int polyIdx1 = polyIdx[idx1];
            Polygon p1 = polygons.get(polyIdx1);
            for(int idx2 = idx1+1; idx2<polyIdx.length; idx2++){
                int polyIdx2 = polyIdx[idx2];
                System.out.print(polyIdx1 + ": ");
                if(neighbourDuplicate(p1, polyIdx2)) {
                    System.out.print(polyIdx2 + " ");
                    addNeighbor(polyIdx1, polyIdx2);
                }
            }
            System.out.println();
        }
    }

    public void addNeighbor(int idx1, int idx2){
        Polygon polygon1 = Polygon.newBuilder(polygons.get(idx1)).addNeighborIdxs(idx2).build();
        Polygon polygon2 = Polygon.newBuilder(polygons.get(idx2)).addNeighborIdxs(idx1).build();
        polygons.set(idx1, polygon1);
        polygons.set(idx2, polygon2);
    }

    public int[] findNeighbourIdx(Vertex[] vertex){
        int[] polyIdx = new int[vertex.length-1];
        int j = 0, idx2, idx1;

        for(int vIdx = 0; vIdx < vertex.length-1; vIdx++) {
            Vertex v = vertex[vIdx];
            idx2 = contains(v);
            f1 : for (int i = 0; i < polygons.size(); i++) {
                idx1 = polygons.get(i).getCentroidIdx();
                if(idx1 == idx2){
                    polyIdx[j] = i;
                    j++;
                    break f1;
                }
            }
        }
        System.out.println("FindNIdx: " + Arrays.toString(polyIdx));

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
