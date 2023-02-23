package ca.mcmaster.cas.se2aa4.a2.generator;

import ca.mcmaster.cas.se2aa4.a2.io.Structs.Property;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Mesh;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Polygon;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Segment;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Vertex;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Triangle;
import org.locationtech.jts.triangulate.DelaunayTriangulationBuilder;

import java.util.ArrayList;
import java.util.List;


public class IrregularGen extends MeshGen{

    public Mesh generateMesh(){
        IrregularMesh i = new IrregularMesh();
        i.generate(width, height);
        ArrayList<Coordinate[]> c = i.getVoronoi();
        ArrayList<Point> centroids = i.getCentroids();
        setPolygons(c);
        //getCentroids();
        generateVerticesColors();
        generateSegmentsColors();
        generatePolygonsWithColors();
        //printPolygons();
        return Mesh.newBuilder().addAllPolygons(polygons).addAllSegments(segments).addAllVertices(vertices).build();
    }

    private void setPolygons(ArrayList<Coordinate[]> c){
        int i = 0;
        for(Coordinate[] coordinates : c){
            System.out.println("P"+1);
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
            System.out.println(x + " " + y);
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
            System.out.println(" V1: (" + v1.getX() +"," + v1.getY() + ") V2: (" + v2.getX() + "," + v2.getY() + ")");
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
        if(i<0){
            return 0;
        }
        else if(i>500){
            return 500;
        }
        return make2Decimal(i);
    }
    private void getCentroids(){
        ArrayList<Polygon> pol = new ArrayList<>();
        for(Polygon p : polygons){
            pol.add(Polygon.newBuilder(p).setCentroidIdx(getCentroid(p)).build());
        }
        polygons = pol;
    }

    private int getCentroid(Polygon p) {
        List<Integer> segs = p.getSegmentIdxsList();
        double x = 0;
        double y = 0;
        int i = 0;
        double V_x, V_y;
        for(Integer idx: segs) {
            Segment s = segments.get(idx);
            V_x = vertices.get(s.getV1Idx()).getX();
            V_y = vertices.get(s.getV1Idx()).getY();

            x += V_x;
            y += V_y;

            i++;
        }
        x = make2Decimal(x/segs.size());
        y = make2Decimal(y/segs.size());

        String colorCode = 254 + "," + 0 + "," + 0 + "," + 255;
        Property color = Property.newBuilder().setKey("rgb_color").setValue(colorCode).build();
        Vertex vertex = Vertex.newBuilder().setX(x).setY(y).addProperties(color).build();
        int index = contains(vertex);
        if(index != -1)
            return index;
        vertices.add(vertex);
        return vertices.size()-1;
    }

    public void printPolygons(){
        int i = 0;
        Vertex v1, v2;
        for(Polygon p : polygons){
            System.out.println("P"+i);
            i++;
        }
    }

    public void addCentroids(ArrayList<Point> p){
        double x, y;
        int idx;
        for(int i = 0; i<p.size(); i++){
            x = p.get(i).getX();
            y = p.get(i).getY();
            System.out.println(x + " " + y);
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

    private void getCentroids(){

    }

    private void getCentroid(Polygon p){

    }

    private void getPolygonsNeighbors(){
        IrregularMesh h = new IrregularMesh();
        ArrayList<Polygon> polyNeighbors = new ArrayList<>();
        DelaunayTriangulationBuilder builder = new DelaunayTriangulationBuilder();
        ArrayList<Coordinate[]> coord = h.getVoronoi();
        GeometryFactory geom = new GeometryFactory();
        builder.setSites(coord);
        Geometry tri = builder.getTriangles(geom);

    }
}
