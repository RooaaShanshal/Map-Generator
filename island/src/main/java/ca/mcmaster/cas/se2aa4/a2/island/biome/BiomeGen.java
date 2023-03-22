package ca.mcmaster.cas.se2aa4.a2.island.biome;

import ca.mcmaster.cas.se2aa4.a2.island.map.Map;

public class BiomeGen implements Biomes {
    Map map;
    public double calcTemperature(double elevation, double tempSeaLevel){
        return tempSeaLevel - (3*(elevation/50));
    }
    public int generate() {
        return 1;
    }
}
