package ca.mcmaster.cas.se2aa4.a2.island.biome;

import ca.mcmaster.cas.se2aa4.a2.island.configuration.Configuration;

import java.util.Map;

public class BiomeGen implements Biomes {
    private final String zone;
    //Map map

    public BiomeGen(String zone) {
        this.zone = zone;
    }
    BiomeGen(Map<String, String> options) {
        this(options.getOrDefault(Configuration.BIOMES, "polar"));
    }
    public double calcTemperature(double elevation, double tempSeaLevel){
        return tempSeaLevel - (3*(elevation/50));
    }
    public int generate() {
        return 1;
    }
}
