package ca.mcmaster.cas.se2aa4.a2.generator;

import ca.mcmaster.cas.se2aa4.a2.io.Structs.Mesh;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Polygon;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Segment;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Vertex;
import org.locationtech.jts.geom.*;
import org.locationtech.jts.triangulate.DelaunayTriangulationBuilder;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;


public class IrregularGen extends MeshGen{

    int num_polygons;
    public IrregularGen(){
        num_polygons = 30;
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
            double x = makeLimit(coordinate.getX());
            double y = makeLimit(coordinate.getY());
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

    private double makeLimit(double i){
//        if(i<0){
//            return 0;
//        }
//        else if(i>500){
//            return 500;
//        }
        return make2Decimal(i);
    }

    public void printPolygons(){
        int i = 0;
        Vertex v1, v2;
        for(Polygon p : polygons){
            //System.out.println("P"+i);
            i++;
        }
    }

    public void addCentroids(ArrayList<Point> p){
        double x, y;
        int idx;
        for(int i = 0; i<p.size(); i++){
            x = p.get(i).getX();
            y = p.get(i).getY();
            //System.out.println(x + " " + y);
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


    private void getPolygonsNeighbors(IrregularMesh aMesh, Polygon myPoly){
        DelaunayTriangulationBuilder builder = new DelaunayTriangulationBuilder();
        ArrayList<Polygon> polyNeighbors = new ArrayList<>();

        List<Integer> mySeg = myPoly.getSegmentIdxsList();

        //ArrayList<Coordinate[]> coord = aMesh.getVoronoi();
        GeometryFactory geom = new GeometryFactory();
        //builder.setSites(coord);
        Geometry triangles = builder.getTriangles(geom);
        builder.setSites(triangles);
        builder.getEdges(geom);
        //System.out.println(builder.getEdges(geom));


        for(Polygon p : polygons){
            List<Integer> seg = p.getSegmentIdxsList();
            for(Integer m : mySeg){
                for(Integer s : seg){
                    if(Objects.equals(m, s)){
                        polyNeighbors.add(p);
                    }
                }
            }
        }
        int i = 0;
        for (Polygon polyNeighbor : polyNeighbors){
            //System.out.println(polyNeighbor.getNeighborIdxs(i));
            i++;
        }

        //Geometry tri = builder.getTriangles(geom);

    }

    private void delaunay(){

    }
}
