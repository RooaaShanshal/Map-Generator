package ca.mcmaster.cas.se2aa4.a2.island.biome.whittaker;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateXY;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Polygon;

import java.util.ArrayList;

public class TemperateDiagram {
    Coordinate[] forestCoords = new Coordinate[9];
    Coordinate[] woodlandCoords = new Coordinate[9];
    Coordinate[] grasslandCoords = new Coordinate[9];
    Polygon forestArea, woodlandArea, grasslandArea;

    public TemperateDiagram() {
        setCoords();
        GeometryFactory geometryFactory = new GeometryFactory();
        forestArea = geometryFactory.createPolygon(forestCoords);
        woodlandArea = geometryFactory.createPolygon(woodlandCoords);
        grasslandArea = geometryFactory.createPolygon(grasslandCoords);
    }

    public void setCoords() {
        double[][] yCoords = {{20,75,115,150,185,210},{130,137.5,155,95,45,5},{10,15,45,60,75,85}};
        double[] xCoords = {0,10,20,30,40,50}; //{-20,-10,0,10,20,30
        Coordinate origin = new CoordinateXY(0,0);
        Coordinate ending = new CoordinateXY(50,0);
        forestCoords[0] = origin;
        woodlandCoords[0] = origin;
        grasslandCoords[0] = origin;
        int i = 0;
        for (double x: xCoords) {
            Coordinate fCoord = new CoordinateXY(x,yCoords[0][i]);
            Coordinate wCoord = new CoordinateXY(x,yCoords[1][i]);
            Coordinate gCoord = new CoordinateXY(x,yCoords[2][i]);

            forestCoords[i+1] = fCoord;
            woodlandCoords[i+1] = wCoord;
            grasslandCoords[i+1] = gCoord;

            i++;
        }
        forestCoords[7] = ending;
        woodlandCoords[7] = ending;
        grasslandCoords[7] = ending;
        forestCoords[8] = origin;
        woodlandCoords[8] = origin;
        grasslandCoords[8] = origin;
    }

    public ArrayList<Polygon> getAreas() {
        ArrayList<Polygon> areas = new ArrayList<>();
        areas.add(forestArea);
        areas.add(woodlandArea);
        areas.add(grasslandArea);
        return areas;
    }
}
