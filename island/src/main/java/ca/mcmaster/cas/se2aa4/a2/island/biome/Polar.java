package ca.mcmaster.cas.se2aa4.a2.island.biome;

import ca.mcmaster.cas.se2aa4.a2.island.biome.whittaker.PolarDiagram;
import org.locationtech.jts.geom.*;

import java.util.ArrayList;

public class Polar {
    Geometry point;
    Polygon iceCap, tundra, taiga;
    GeometryFactory geometryFactory = new GeometryFactory();

    public Polar(double humidity, double temperature) {
        Coordinate coord = new CoordinateXY(temperature,humidity);
        Point coordPoint = geometryFactory.createPoint(coord);
        point = coordPoint.getBoundary();
    }

    public void generate() {
        generateWhittaker();
        if (inPolarCap()) {

        }
    }
    public void generateWhittaker() {
        PolarDiagram diagram = new PolarDiagram();
        ArrayList<Polygon> biomes = diagram.getAreas();
        iceCap = biomes.get(0);
        tundra = biomes.get(1);
        taiga = biomes.get(2);
    }
    public boolean inPolarCap() {
        Geometry area = iceCap.getBoundary();
        return point.coveredBy(area);
    }

    public boolean inTaiga() {
        Geometry area = taiga.getBoundary();
        return point.coveredBy(area);
    }

    public boolean inTundra() {
        Geometry area = tundra.getBoundary();
        return point.coveredBy(area);
    }
}
