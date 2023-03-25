package ca.mcmaster.cas.se2aa4.a2.island.configuration;


import ca.mcmaster.cas.se2aa4.a2.island.Water.Aquifer;
import ca.mcmaster.cas.se2aa4.a2.island.Water.River;
import ca.mcmaster.cas.se2aa4.a2.island.Water.RiverGen;
import ca.mcmaster.cas.se2aa4.a2.island.altitude.Altitude;
import ca.mcmaster.cas.se2aa4.a2.island.altitude.Arctic;
import ca.mcmaster.cas.se2aa4.a2.island.altitude.Volcano;
import ca.mcmaster.cas.se2aa4.a2.island.lake.Lake;
import ca.mcmaster.cas.se2aa4.a2.island.lake.Lakes;
import ca.mcmaster.cas.se2aa4.a2.island.biome.Biomes;
import ca.mcmaster.cas.se2aa4.a2.island.biome.Polar;
import ca.mcmaster.cas.se2aa4.a2.island.biome.Temperate;
import ca.mcmaster.cas.se2aa4.a2.island.biome.Tropical;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.random.Randomness;
import ca.mcmaster.cas.se2aa4.a2.island.shape.*;
import ca.mcmaster.cas.se2aa4.a2.island.soil.Soil;

import java.util.HashMap;


public class Specification {

    Map map;
    Configuration configuration;
    public Specification(Map m, Configuration c){
        map = m;
        configuration = c;
    }

    private static final HashMap<String,Class> bindings = new HashMap<>();
    static {
        bindings.put("polar", Polar.class);
        bindings.put("temperate", Temperate.class);
        bindings.put("tropical", Tropical.class);
        bindings.put("circle", Circle.class);
        bindings.put("rectangle", Rectangle.class);
        bindings.put("triangle", Triangle.class);
        bindings.put("plus", Plus.class);
        bindings.put("volcano", Volcano.class);
        bindings.put("arctic", Aquifer.class);
    }

    public static Biomes createBiomes(HashMap<String,String> options, Map map) {
        try {
            Class klass = bindings.get(options.get(Configuration.BIOMES));
            return (Biomes) klass.getDeclaredConstructor(Map.class).newInstance(map);
        } catch (Exception e) {
            return new Polar(map);
        }
    }

    public static Shapes createShapes(HashMap<String,String> options, Map map) {
        try {
            Class klass = bindings.get(options.get(Configuration.SHAPE));
            return (Shapes) klass.getDeclaredConstructor(Map.class).newInstance(map);
        } catch (Exception e) {
            return new Circle(map);
        }
    }

    public static Altitude createAltitude(HashMap<String,String> options, Map map, Randomness rd) {
        try {
            Class klass = bindings.get(options.get(Configuration.ALTITUDE));
            return (Altitude) klass.getDeclaredConstructor(Map.class,Randomness.class).newInstance(map,rd);
        } catch (Exception e) {
            return new Arctic(map);
        }
    }

    public static Lake createLakes(HashMap<String,String> options, Map map, Randomness rd) {
        int i = Integer.parseInt(options.getOrDefault(Configuration.LAKE,"0"));
        return new Lakes(map,i,rd);
    }

    public static River createRiver(HashMap<String,String> options, Map map, Randomness rd){
        int i = Integer.parseInt(options.getOrDefault(Configuration.RIVER,"0"));
        return new River(map,i,rd);
    }

    public static Aquifer createAquifer(HashMap<String,String> options, Map map) {
        int i = Integer.parseInt(options.getOrDefault(Configuration.AQUIFER,"0"));
        return new Aquifer(map,i);
    }

    public static Soil implementSoil(HashMap<String,String> options, Map map) {
        String profile = options.getOrDefault(Configuration.SOIL,"mild");
        return new Soil(map,profile);
    }

    public static Randomness getRandom(HashMap<String,String> options) {
        String seed = options.getOrDefault(Configuration.SEED,"");
        return new Randomness(seed);
    }
}
