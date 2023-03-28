package ca.mcmaster.cas.se2aa4.a2.island.biome.whittaker;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateXY;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Polygon;

import java.util.ArrayList;

public class PolarDiagram {
    final String dataFile = "../island/src/main/java/ca/mcmaster/cas/se2aa4/a2/island/biome/whittaker/PolarData.txt";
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
    }

    public void setCoords() {
        try {
            Read r = new Read(dataFile);
            double[] xCoords = r.readData(0);
            double[] IcCoords = r.readData(1);
            double[] TrCoords = r.readData(2);
            double[] TaCoords = r.readData(3);
            int i = 0;
            for (double x: xCoords) {
                Coordinate icCoord = new CoordinateXY(x,IcCoords[i]);
                Coordinate trCoord = new CoordinateXY(x,TrCoords[i]);
                Coordinate taCoord = new CoordinateXY(x,TaCoords[i]);

                iceCapCoords[i] = icCoord;
                tundraCoords[i] = trCoord;
                taigaCoords[i] = taCoord;

                i++;
            }
        } catch (Exception e) {}
    }

    public ArrayList<Polygon> getAreas() {
        ArrayList<Polygon> areas = new ArrayList<>();
        areas.add(iceCapArea);
        areas.add(tundraArea);
        areas.add(taigaArea);
        return areas;
    }
}
