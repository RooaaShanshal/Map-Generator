package ca.mcmaster.cas.se2aa4.a2.island.configuration;


import ca.mcmaster.cas.se2aa4.a2.io.MeshFactory;
import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.altitude.Altitude;
import ca.mcmaster.cas.se2aa4.a2.island.altitude.Arctic;
import ca.mcmaster.cas.se2aa4.a2.island.altitude.Hill;
import ca.mcmaster.cas.se2aa4.a2.island.altitude.Volcano;
import ca.mcmaster.cas.se2aa4.a2.island.color.Color;
import ca.mcmaster.cas.se2aa4.a2.island.color.Colors;
import ca.mcmaster.cas.se2aa4.a2.island.color.Debug;
import ca.mcmaster.cas.se2aa4.a2.island.color.Elevation;
import ca.mcmaster.cas.se2aa4.a2.island.export.Construct;
import ca.mcmaster.cas.se2aa4.a2.island.lake.Lake;
import ca.mcmaster.cas.se2aa4.a2.island.lake.Lakes;
import ca.mcmaster.cas.se2aa4.a2.island.biome.Biomes;
import ca.mcmaster.cas.se2aa4.a2.island.biome.Polar;
import ca.mcmaster.cas.se2aa4.a2.island.biome.Temperate;
import ca.mcmaster.cas.se2aa4.a2.island.biome.Tropical;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.random.Randomness;
import ca.mcmaster.cas.se2aa4.a2.island.shape.*;
import ca.mcmaster.cas.se2aa4.a2.island.shape.Rectangle;
import ca.mcmaster.cas.se2aa4.a2.island.soil.Soil;
import ca.mcmaster.cas.se2aa4.a2.island.water.Aquifer;
import ca.mcmaster.cas.se2aa4.a2.island.water.River;

import java.io.IOException;
import java.util.HashMap;
import java.util.Random;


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
        bindings.put("arctic", Arctic.class);
        bindings.put("hill", Hill.class);
        bindings.put("debug", Debug.class);
        bindings.put("elevation", Elevation.class);
        bindings.put("biomes", Biomes.class);
    }

    public static Structs.Mesh createMap(String[] args){
        Configuration c = new Configuration(args);
        HashMap<String,String> options = c.export();
        Structs.Mesh aMesh = null;
        try {
            aMesh = new MeshFactory().read(c.export(Configuration.INPUT));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Map map = new Map(aMesh);
        Randomness rd = Specification.getRandom(options);
        Random random = rd.getRd();
        Shapes s = Specification.createShapes(options,map);
        map = s.makeIsland();
        Altitude t = Specification.createAltitude(options,map,random);
        map = t.makeElevation();
        Lake l = Specification.createLakes(options,map,random);
        map = l.addLakes();
        River r = Specification.createRiver(options,map,random);
        map = r.createRivers();
        Aquifer a = Specification.createAquifer(options, map);
        map = a.setAquiferVolumes();
        Soil soil = Specification.implementSoil(options,map);
        soil.calcHumidity();
        Biomes b = Specification.createBiomes(options,map);
        map = b.makeBiomes();
        Structs.Mesh constructed = new Construct().process(map, aMesh, Specification.createColor(options, map));
        return constructed;
    }

    public static Biomes createBiomes(HashMap<String,String> options, Map map) {
        try {
            Class klass = bindings.get(options.get(Configuration.BIOMES));
            return (Biomes) klass.getDeclaredConstructor(Map.class).newInstance(map);
        } catch (Exception e) {
            return new Polar(map);
        }
    }

    public static Colors createColor(HashMap<String,String> options, Map map) {
        try {
            Class klass = bindings.get(options.get(Configuration.COLOR));
            return (Colors) klass.getDeclaredConstructor(Map.class).newInstance(map);
        } catch (Exception e) {
            return new Color();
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

    public static Altitude createAltitude(HashMap<String,String> options, Map map, Random r) {
//        try {
//            if (options.get(Configuration.ALTITUDE).equals("volcano"))
//                return new Volcano(map,r);
//            else if (options.get(Configuration.ALTITUDE).equals("hill"))
//                return new Hill(map, r);
//            else
//                return new Arctic(map);
//        } catch (Exception e) {
//            return new Arctic(map);
//        }
        try {
            Class klass = bindings.get(options.get(Configuration.ALTITUDE));
            return (Altitude) klass.getDeclaredConstructor(Map.class).newInstance(map);
        } catch (Exception e) {
            return new Arctic(map);
        }
    }

    public static Lake createLakes(HashMap<String,String> options, Map map, Random r) {
        int i = Integer.parseInt(options.getOrDefault(Configuration.LAKE,"0"));
        return new Lakes(map,i,r);
    }

    public static River createRiver(HashMap<String,String> options, Map map, Random r){
        int i = Integer.parseInt(options.getOrDefault(Configuration.RIVER,"0"));
        return new River(map,i,r);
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
