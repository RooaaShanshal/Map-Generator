package ca.mcmaster.cas.se2aa4.a2.generator;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Vertex;
import org.locationtech.jts.geom.*;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.triangulate.Segment;
import org.locationtech.jts.triangulate.VoronoiDiagramBuilder;

import java.awt.*;
import java.util.*;
import java.util.List;

public class IrregularMesh {
    int height = 500;
    int width = 500;
//    public IrregularMesh(int numOfPolygons){
//
//    }
    public ArrayList<Coordinate> generate(){
        Random bag = new Random();
        ArrayList<Coordinate> coordinates = new ArrayList<>();
        int i = 0;
        double x,y;
        while(i <= 25){
            x = bag.nextDouble(width);
            y = bag.nextDouble(height);
            Coordinate coordinate = new CoordinateXY(x, y);
            if(contains(coordinate, coordinates) == -1){
                coordinates.add(coordinate);
                i++;
            }
        }
        return coordinates;
    }

    public int contains(Coordinate coordinate, ArrayList<Coordinate> coordinates){
        int i = 0;
        for(Coordinate c : coordinates){
            if(coordinate.getY() == c.getY() && coordinate.getX() == c.getX())
                return i;
            i++;
        }
        return -1;
    }




    public ArrayList<Coordinate[]> getVoronoi(){
        ArrayList<Coordinate> coord = generate();
        VoronoiDiagramBuilder voronoi = new VoronoiDiagramBuilder();
        GeometryFactory g = new GeometryFactory();

        voronoi.setSites(coord);
        Geometry polygonCollection = voronoi.getDiagram(g);

        ArrayList<Coordinate[]> cor = new ArrayList<>();
        List<Polygon> producedPolygons = new ArrayList<>();
        if(polygonCollection instanceof GeometryCollection){
            GeometryCollection geometryCollection = (GeometryCollection) polygonCollection;
            //System.out.println("Produced polygon count: "+geometryCollection.getNumGeometries());
            for(int i = 0; i<geometryCollection.getNumGeometries(); i++){
                Polygon polygon = (Polygon) geometryCollection.getGeometryN(i);
                producedPolygons.add(polygon);
                //System.out.println(producedPolygons.get(i));
                cor.add(producedPolygons.get(i).getCoordinates());
                //System.out.println(Arrays.toString(cor.get(i)));
                //System.out.println(Arrays.toString(geometryCollection.getCoordinates()));
            }
        }
        return cor;
    }


}

