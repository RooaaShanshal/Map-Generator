package ca.mcmaster.cas.se2aa4.a2.island.biome.whittaker;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateXY;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Polygon;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Random;

public class TropicalDiagram {
    final String dataFile = "../island/src/main/java/ca/mcmaster/cas/se2aa4/a2/island/biome/whittaker/TropicalData.txt";
    Coordinate[] rainforestCoords = new Coordinate[11];
    Coordinate[] savannaCoords = new Coordinate[11];
    Coordinate[] desertCoords = new Coordinate[11];
    Polygon rainforestArea, savannaArea, desertArea;

    public TropicalDiagram() {
        setCoords();
        GeometryFactory geometryFactory = new GeometryFactory();
        rainforestArea = geometryFactory.createPolygon(rainforestCoords);
        savannaArea = geometryFactory.createPolygon(savannaCoords);
        desertArea = geometryFactory.createPolygon(desertCoords);
    }

    public void setCoords() {
        try {
            Read r = new Read(dataFile);
            double[] xCoords = r.readData(0);
            double[] rCoords = r.readData(1);
            double[] sCoords = r.readData(2);
            double[] dCoords = r.readData(3);
            int i = 0;
            for (double x: xCoords) {
                Coordinate rCoord = new CoordinateXY(x,rCoords[i]);
                Coordinate sCoord = new CoordinateXY(x,sCoords[i]);
                Coordinate dCoord = new CoordinateXY(x,dCoords[i]);

                rainforestCoords[i] = rCoord;
                savannaCoords[i] = sCoord;
                desertCoords[i] = dCoord;

                i++;
            }
        } catch (Exception e) {}
    }

    public ArrayList<Polygon> getAreas() {
        ArrayList<Polygon> areas = new ArrayList<>();
        areas.add(rainforestArea);
        areas.add(savannaArea);
        areas.add(desertArea);
        return areas;
    }
}
