package ca.mcmaster.cas.se2aa4.a2.island.biome;

import ca.mcmaster.cas.se2aa4.a2.island.biome.whittaker.PolarDiagram;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import org.locationtech.jts.geom.*;

import java.util.ArrayList;

public class Polar extends BiomeGen {
    public final double seaLevelTemp = 20; //0
    Geometry point;
    Polygon iceCap, tundra, taiga;

    public Polar(Map m) { super(m);}

    public double getSeaLevelTemp() { return seaLevelTemp; }

    public BiomeType makeType(Tile t, Geometry point) {
        this.point = point;
        generateWhittaker();
        if (inPolarCap()) {
            //System.out.println("Polar caps!");
            return BiomeType.ICE_CAP;
        }
        else if (inTaiga()) {
            //System.out.println("Taiga!");
            return BiomeType.TAIGA;
        }
        else if (inTundra()) {
            //System.out.println("Tundra!");
            return BiomeType.TUNDRA;
        }
        else {
            //System.out.println("Out of bounds!");
            return BiomeType.FIELD;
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
        return point.within(iceCap);
    }

    public boolean inTaiga() {
        return point.within(taiga);
    }

    public boolean inTundra() {
        return point.within(tundra);
    }
}
