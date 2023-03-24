package ca.mcmaster.cas.se2aa4.a2.island.configuration;


import ca.mcmaster.cas.se2aa4.a2.island.Water.Aquifer;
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
import ca.mcmaster.cas.se2aa4.a2.island.shape.*;
//import ca.mcmaster.cas.se2aa4.a2.island.soil.Soil;

import java.util.HashMap;


public class Specification {

    Map map;
    Configuration configuration;
    public Specification(Map m, Configuration c){
        map = m;
        configuration = c;
    }

    public Lake getLake(){
        int i = Integer.parseInt(configuration.lake());
        return new Lakes(map, i);
    }

    public Shapes createShape() {
        if(configuration.shape().equals("circle")){
            return new Circle(map);
        }
        if(configuration.shape().equals("rectangle")) {
            return new Rectangle(map);
        }
        if(configuration.shape().equals("triangle")){
            return new Triangle(map);
        }
        if(configuration.shape().equals("plus")){
            return new Plus(map);
        }
        return new Mvp(map);
    }

    public Altitude createAltitude() {
        if(configuration.altitude().equals("volcano")){
            return new Volcano(map);
        }
        else {
            return new Arctic(map);
        }
    }

    private static final HashMap<String,Class> bindings = new HashMap<>();
    static {
        bindings.put("polar", Polar.class);
        bindings.put("temperate", Temperate.class);
        bindings.put("tropical", Tropical.class);
    }

    public static Biomes create(Configuration configuration, Map map) {
        HashMap<String,String> options = configuration.export();
        try {
            Class klass = bindings.get(options.get(Configuration.BIOMES));
            return (Biomes) klass.getDeclaredConstructor(Map.class).newInstance(map);
        } catch (Exception e) {
            return new Polar(map);
        }
    }

    public static void createRiver(Configuration configuration, Map map){

    }

    public static Aquifer createAquifer(Configuration configuration, Map map){
        if(configuration.aquifer() != 0){
            return new Aquifer(map, configuration.aquifer());
        }
        return null;
    }

//    public static Soil implementSoil(Configuration configuration, Map map) {
//        HashMap<String,String> options = configuration.export();
//        String profile = options.getOrDefault(Configuration.SOIL,"mild");
//        return new Soil(map,profile);
//    }
}
