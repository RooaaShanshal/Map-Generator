package ca.mcmaster.cas.se2aa4.a2.generator;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Vertex;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryCollection;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Polygon; //rm maybe
import org.locationtech.jts.triangulate.VoronoiDiagramBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class IrregularMesh {
    int height = 500;
    int width = 500;
//    public IrregularMesh(int numOfPolygons){
//
//    }
    public ArrayList<Vertex> generate(){
        Random bag = new Random();
        ArrayList<Vertex> vertices = new ArrayList<>();
        int i = 0;
        double x,y;
        while(i <= 25){
            x = bag.nextDouble(width);
            y = bag.nextDouble(height);
            Vertex vertex = Vertex.newBuilder().setX(x).setY(y).build();
            if(contains(vertex, vertices) == -1){
                vertices.add(vertex);
                i++;
            }
        }
        return vertices;
    }

    public int contains(Vertex vertex, ArrayList<Vertex> vertices){
        int i = 0;
        for(Vertex v : vertices){
            if(vertex.getY() == v.getY() && vertex.getX() == v.getX())
                return i;
            i++;
        }
        return -1;
    }

    public void getVoronoi(){
        ArrayList<Vertex> coord = generate();
        VoronoiDiagramBuilder voronoi = new VoronoiDiagramBuilder();
        GeometryFactory g = new GeometryFactory();

        voronoi.setSites(coord);
        Geometry polygonCollection = voronoi.getDiagram(g);
        List<Polygon> producedPolygons = new ArrayList<>();
        if(polygonCollection instanceof GeometryCollection){
            GeometryCollection geometryCollection = (GeometryCollection) polygonCollection;
            System.out.println("Produced polygon count: "+geometryCollection.getNumGeometries());
            for(int i = 0; i<geometryCollection.getNumGeometries(); i++){
                Polygon polygon = (Polygon) geometryCollection.getGeometryN(i);
                producedPolygons.add(polygon);
            }
        }


    }
}
