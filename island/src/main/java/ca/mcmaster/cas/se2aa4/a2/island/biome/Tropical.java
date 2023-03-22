package ca.mcmaster.cas.se2aa4.a2.island.biome;

import ca.mcmaster.cas.se2aa4.a2.island.biome.whittaker.TropicalDiagram;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.Polygon;

import java.util.ArrayList;

public class Tropical extends BiomeGen {
    public final double seaLevelTemp = 18;
    Geometry point;
    Polygon rainforest, savanna, desert;

    public Tropical(Map m) { super(m);}

    public double getSeaLevelTemp() { return seaLevelTemp; }

    public BiomeType makeType(Tile t, Geometry point) {
        this.point = point;
        generateWhittaker();
        if (inRainforest()) {
            System.out.println("Rainforest!");
            return BiomeType.RAINFOREST;
        }
        else if (inSavanna()) {
            System.out.println("Savanna!");
            return BiomeType.SAVANNA;
        }
        else if (inDesert()) {
            System.out.println("Desert!");
            return BiomeType.DESERT;
        }
        else {
            System.out.println("Out of bounds!");
            return BiomeType.FIELD;
        }
    }
    public void generateWhittaker() {
        TropicalDiagram diagram = new TropicalDiagram();
        ArrayList<Polygon> biomes = diagram.getAreas();
        rainforest = biomes.get(0);
        savanna = biomes.get(1);
        desert = biomes.get(2);
    }
    public boolean inRainforest() {
        return point.within(rainforest);
    }

    public boolean inSavanna() {
        return point.within(savanna);
    }

    public boolean inDesert() {
        return point.within(desert);
    }
}
