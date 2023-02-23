package ca.mcmaster.cas.se2aa4.a2.generator;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Vertex;
import org.locationtech.jts.geom.*;
import org.locationtech.jts.geom.Polygon;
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

    public void getVoronoi(){
        ArrayList<Coordinate> coord = generate();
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
                System.out.println(producedPolygons.get(i));
                //System.out.println(Arrays.toString(geometryCollection.getCoordinates()));
            }

        }
    }

//    public void doDrawing(Graphics g, List<Polygon> p) {
//
//        for (Polygon poligon : p) {
//
//            Coordinate[] coords = poligon.getCoordinates();
//
//            int[] xler = new int[coords.length];
//            int[] yler = new int[coords.length];
//
//            for (int i = 0; i < coords.length; i++) {
//                xler[i] = (int) coords[i].getX();
//                yler[i] = (int) coords[i].getY();
//            }
//
//            g.setColor(Color.RED);
//
//            g.drawPolygon(xler, yler, coords.length);
//        }
//
//        for (int i = 0; i < coords.size(); i++) {
//
//            g.setColor(Color.white);
//
//            g.fillOval((int) coords.get(i).getX(), (int) coords.get(i).getY(), 3, 3);
//        }
//    }
}
