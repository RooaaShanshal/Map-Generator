package ca.mcmaster.cas.se2aa4.a2.island.biome.whittaker;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateXY;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Polygon;

import java.util.ArrayList;

public class TropicalDiagram {
    Coordinate[] rainforestCoords = new Coordinate[9];
    Coordinate[] savannaCoords = new Coordinate[9];
    Coordinate[] desertCoords = new Coordinate[9];
    Polygon rainforestArea, savannaArea, desertArea;

    public TropicalDiagram() {
        setCoords();
        GeometryFactory geometryFactory = new GeometryFactory();
        rainforestArea = geometryFactory.createPolygon(rainforestCoords);
        savannaArea = geometryFactory.createPolygon(savannaCoords);
        desertArea = geometryFactory.createPolygon(desertCoords);
    }

    public void setCoords() {
        double[][] yCoords = {{5,25,100,155,205,255},{205,150,115,100,85,50},{100,85,65,50,25,5}};
        double[] xCoords = {0,10,20,30,40,50};
        Coordinate origin = new CoordinateXY(0,0);
        Coordinate ending = new CoordinateXY(50,0);
        rainforestCoords[0] = origin;
        savannaCoords[0] = origin;
        desertCoords[0] = origin;
        int i = 0;
        for (double x: xCoords) {
            Coordinate rCoord = new CoordinateXY(x,yCoords[0][i]);
            Coordinate sCoord = new CoordinateXY(x,yCoords[1][i]);
            Coordinate dCoord = new CoordinateXY(x,yCoords[2][i]);

            rainforestCoords[i+1] = rCoord;
            savannaCoords[i+1] = sCoord;
            desertCoords[i+1] = dCoord;

            i++;
        }
        rainforestCoords[7] = ending;
        savannaCoords[7] = ending;
        desertCoords[7] = ending;
        rainforestCoords[8] = origin;
        savannaCoords[8] = origin;
        desertCoords[8] = origin;
    }

    public ArrayList<Polygon> getAreas() {
        ArrayList<Polygon> areas = new ArrayList<>();
        areas.add(rainforestArea);
        areas.add(savannaArea);
        areas.add(desertArea);
        return areas;
    }
}
