package ca.mcmaster.cas.se2aa4.a2.island.biome.whittaker;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateXY;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Polygon;

import java.util.ArrayList;

public class TemperateDiagram {
    final String dataFile = "../island/src/main/java/ca/mcmaster/cas/se2aa4/a2/island/biome/whittaker/TemperateData.txt";
    Coordinate[] forestCoords = new Coordinate[12];
    Coordinate[] woodlandCoords = new Coordinate[12];
    Coordinate[] grasslandCoords = new Coordinate[12];
    Polygon forestArea, woodlandArea, grasslandArea;

    public TemperateDiagram() {
        setCoords();
        GeometryFactory geometryFactory = new GeometryFactory();
        forestArea = geometryFactory.createPolygon(forestCoords);
        woodlandArea = geometryFactory.createPolygon(woodlandCoords);
        grasslandArea = geometryFactory.createPolygon(grasslandCoords);
    }

    public void setCoords() {
        try {
            Read r = new Read(dataFile);
            double[] xCoords = r.readData(0);
            double[] fCoords = r.readData(1);
            double[] wCoords = r.readData(2);
            double[] gCoords = r.readData(3);
            int i = 0;
            for (double x: xCoords) {
                Coordinate fCoord = new CoordinateXY(x,fCoords[i]);
                Coordinate wCoord = new CoordinateXY(x,wCoords[i]);
                Coordinate gCoord = new CoordinateXY(x,gCoords[i]);

                forestCoords[i] = fCoord;
                woodlandCoords[i] = wCoord;
                grasslandCoords[i] = gCoord;

                i++;
            }
        } catch (Exception e) {}
    }

    public ArrayList<Polygon> getAreas() {
        ArrayList<Polygon> areas = new ArrayList<>();
        areas.add(forestArea);
        areas.add(woodlandArea);
        areas.add(grasslandArea);
        return areas;
    }
}
