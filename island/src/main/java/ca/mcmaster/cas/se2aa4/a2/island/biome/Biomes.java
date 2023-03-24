package ca.mcmaster.cas.se2aa4.a2.island.biome;

import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import org.locationtech.jts.geom.Geometry;

public interface Biomes {
    Map makeBiomes();
    double getAvgTemperature();
    BiomeType makeType(Tile tile, Geometry point);
}
