package ca.mcmaster.cas.se2aa4.a2.island.biome.whittaker;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateXY;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Polygon;

import java.util.ArrayList;

public class PolarDiagram {
    Coordinate[] iceCapCoords = new Coordinate[10];
    Coordinate[] tundraCoords = new Coordinate[10];
    Coordinate[] taigaCoords = new Coordinate[10];
    Polygon iceCapArea, tundraArea, taigaArea;

    public PolarDiagram() {
        setCoords();
        GeometryFactory geometryFactory = new GeometryFactory();
        iceCapArea = geometryFactory.createPolygon(iceCapCoords);
        tundraArea = geometryFactory.createPolygon(tundraCoords);
        taigaArea = geometryFactory.createPolygon(taigaCoords);
        //System.out.println("Ice caps:" + iceCapArea.getExteriorRing());
       // System.out.println("Tundra:" + tundraArea.getExteriorRing());
       // System.out.println("Taiga:" + taigaArea.getExteriorRing());
    }

    public void setCoords() {
        double[][] yCoords = {{50,45,35,25,15,10,5},{1,2.5,7.5,25,45,70,75},{2.5,7.5,15.5,40,68,85.5,95}};
        double[] xCoords = {0,20,40,60,70,80,100}; //{-80,-60,-40,-20,-10,0,20}
        Coordinate origin = new CoordinateXY(0,0);
        Coordinate ending = new CoordinateXY(100,0);
        iceCapCoords[0] = origin;
        tundraCoords[0] = origin;
        taigaCoords[0] = origin;
        int i = 0;
        for (double x: xCoords) {
            Coordinate icCoord = new CoordinateXY(x,yCoords[0][i]);
            Coordinate trCoord = new CoordinateXY(x,yCoords[1][i]);
            Coordinate taCoord = new CoordinateXY(x,yCoords[2][i]);

            iceCapCoords[i+1] = icCoord;
            tundraCoords[i+1] = trCoord;
            taigaCoords[i+1] = taCoord;

            i++;
        }
        iceCapCoords[8] = ending;
        tundraCoords[8] = ending;
        taigaCoords[8] = ending;
        iceCapCoords[9] = origin;
        tundraCoords[9] = origin;
        taigaCoords[9] = origin;
    }

    public ArrayList<Polygon> getAreas() {
        ArrayList<Polygon> areas = new ArrayList<>();
        areas.add(iceCapArea);
        areas.add(tundraArea);
        areas.add(taigaArea);
        return areas;
    }
}
