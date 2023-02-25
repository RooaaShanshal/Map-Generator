package ca.mcmaster.cas.se2aa4.a2.generator;

import ca.mcmaster.cas.se2aa4.a2.io.Structs.Vertex;
import org.locationtech.jts.geom.*;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.triangulate.DelaunayTriangulationBuilder;
import org.locationtech.jts.triangulate.VoronoiDiagramBuilder;

import java.util.*;
import java.util.List;

class IrregularMesh {
    Geometry polygonCollection;
    ArrayList<Coordinate> coord;

    void generate(int width, int height, int num) {
        Random bag = new Random();
        ArrayList<Coordinate> coordinates = new ArrayList<>();
        int i = 0;
        double x, y;
        while (i < num) {
            x = bag.nextDouble(width);
            y = bag.nextDouble(height);
            Coordinate coordinate = new CoordinateXY(x, y);
            if (contains(coordinate, coordinates) == -1) {
                coordinates.add(coordinate);
                i++;
            }
        }
        coord = coordinates;
    }

    void setCoord(List<Vertex> v) {
        ArrayList<Coordinate> c = new ArrayList<>();
        double x, y;
        for (Vertex vertex : v) {
            x = vertex.getX();
            y = vertex.getY();
            Coordinate coordinate = new Coordinate(x, y);
            c.add(coordinate);
        }
        coord = c;
    }


    int contains(Coordinate coordinate, ArrayList<Coordinate> coordinates) {
        int i = 0;
        for (Coordinate c : coordinates) {
            if (coordinate.getY() == c.getY() && coordinate.getX() == c.getX())
                return i;
            i++;
        }
        return -1;
    }

    //Used the following source to determine how to use voronoi builder.
    //https://www.smartycoder.com/2021/04/delaunay-triangulation-voronoi-diagram-jts.html
    ArrayList<Coordinate[]> getVoronoi() {
        VoronoiDiagramBuilder voronoi = new VoronoiDiagramBuilder();
        GeometryFactory g = new GeometryFactory();
        voronoi.setTolerance(0.01);
        voronoi.setSites(coord);
        polygonCollection = voronoi.getDiagram(g);

        ArrayList<Coordinate[]> cor = new ArrayList<>();
        List<Polygon> producedPolygons = new ArrayList<>();
        if (polygonCollection instanceof GeometryCollection geometryCollection) {
            for (int i = 0; i < geometryCollection.getNumGeometries(); i++) {
                Polygon polygon = (Polygon) geometryCollection.getGeometryN(i);
                producedPolygons.add(polygon);
                cor.add(producedPolygons.get(i).getCoordinates());
            }
        }
        return cor;
    }

    ArrayList<Point> getCentroids() {
        ArrayList<Point> c = new ArrayList<>();
        for (int i = 0; i < polygonCollection.getNumGeometries(); i++) {
            c.add(polygonCollection.getGeometryN(i).getCentroid());
        }
        return c;
    }

    List<Coordinate> pointToCoordinate(Collection<Point> p) {
        double x, y;
        List<Coordinate> co = new ArrayList<>();
        for (Point point : p) {
            x = point.getX();
            y = point.getY();
            Coordinate c = new Coordinate(x, y);
            co.add(c);
        }
        return co;
    }

    //Used the following source to determine how to use Delaunay builder.
    //https://www.smartycoder.com/2021/04/delaunay-triangulation-voronoi-diagram-jts.html
    List<Polygon> delaunay() {
        DelaunayTriangulationBuilder builder = new DelaunayTriangulationBuilder();
        GeometryFactory g = new GeometryFactory();
        List<Point> coord = getCentroids();
        List<Coordinate> newCoord = pointToCoordinate(coord);
        builder.setSites(newCoord);
        Geometry tri = builder.getTriangles(g);

        List<Polygon> triangle = new ArrayList<>();
        if (tri instanceof GeometryCollection geometryCollection) {
            for (int i = 0; i < geometryCollection.getNumGeometries(); i++) {
                Polygon triang = (Polygon) geometryCollection.getGeometryN(i);
                triangle.add(triang);
            }
        }
        return triangle;
    }

}

