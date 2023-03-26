package ca.mcmaster.cas.se2aa4.a2.island.biome;

import ca.mcmaster.cas.se2aa4.a2.island.biome.whittaker.PolarDiagram;
import ca.mcmaster.cas.se2aa4.a2.island.biome.whittaker.TemperateDiagram;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Segment;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.Polygon;

import java.util.ArrayList;

public class Temperate extends BiomeGen {
    public final double avgTemperature = 40;
    Geometry point;
    Polygon forest, woodland, grassland;

    public Temperate(Map m) { super(m);}

    public double getAvgTemperature() { return avgTemperature; }

    public BiomeType makeType(Tile t, Geometry point) {
        this.point = point;
        generateWhittaker();
        if (inGrassland()) {
            System.out.println("GRASSLAND!");
            return BiomeType.GRASSLAND;
        }
        else if (inWoodland()) {
            System.out.println("WOODLAND!");
            return BiomeType.WOODLAND;
        }
        else if (inForest()) {
            System.out.println("FOREST!");
            return BiomeType.FOREST;
        }
        else {
            System.out.println("Out of bounds!");
            return BiomeType.FOREST;
        }
    }
    public void generateWhittaker() {
        TemperateDiagram diagram = new TemperateDiagram();
        ArrayList<Polygon> biomes = diagram.getAreas();
        forest = biomes.get(0);
        woodland = biomes.get(1);
        grassland = biomes.get(2);
    }
    public boolean inForest() {
        return point.within(forest);
    }

    public boolean inWoodland() {
        return point.within(woodland);
    }

    public boolean inGrassland() {
        return point.within(grassland);
    }
}
