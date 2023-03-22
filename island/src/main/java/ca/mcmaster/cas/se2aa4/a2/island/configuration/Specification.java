package ca.mcmaster.cas.se2aa4.a2.island.configuration;


import ca.mcmaster.cas.se2aa4.a2.island.altitude.Altitude;
import ca.mcmaster.cas.se2aa4.a2.island.altitude.Arctic;
import ca.mcmaster.cas.se2aa4.a2.island.altitude.Volcano;
import ca.mcmaster.cas.se2aa4.a2.island.biome.Polar;
import ca.mcmaster.cas.se2aa4.a2.island.biome.Temperate;
import ca.mcmaster.cas.se2aa4.a2.island.biome.Tropical;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.shape.Circle;
import ca.mcmaster.cas.se2aa4.a2.island.shape.Shapes;


public class Specification {

    public static Shapes createShape(Configuration configuration, Map map) {
        if(configuration.shape().equals("circle")){
            return new Circle(map);
        }
        return new Circle(map);
    }

    public static Altitude createAltitude(Configuration configuration, Map map) {
        if(configuration.altitude().equals("volcano")){
            return new Volcano(map);
        }
        else {
            return new Arctic(map);
        }
    }
}
