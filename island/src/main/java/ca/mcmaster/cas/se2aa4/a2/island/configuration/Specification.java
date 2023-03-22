package ca.mcmaster.cas.se2aa4.a2.island.configuration;


import ca.mcmaster.cas.se2aa4.a2.island.Water.Aquifer;
import ca.mcmaster.cas.se2aa4.a2.island.altitude.Altitude;
import ca.mcmaster.cas.se2aa4.a2.island.altitude.Arctic;
import ca.mcmaster.cas.se2aa4.a2.island.altitude.Volcano;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.shape.*;


public class Specification {

    public static Shapes createShape(Configuration configuration, Map map) {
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

    public static Altitude createAltitude(Configuration configuration, Map map) {
        if(configuration.altitude().equals("volcano")){
            return new Volcano(map);
        }
        else {
            return new Arctic(map);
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
}
