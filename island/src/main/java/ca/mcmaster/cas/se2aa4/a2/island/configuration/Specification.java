package ca.mcmaster.cas.se2aa4.a2.island.configuration;


import ca.mcmaster.cas.se2aa4.a2.island.altitude.Altitude;
import ca.mcmaster.cas.se2aa4.a2.island.altitude.Arctic;
import ca.mcmaster.cas.se2aa4.a2.island.altitude.Volcano;
import ca.mcmaster.cas.se2aa4.a2.island.lake.Lake;
import ca.mcmaster.cas.se2aa4.a2.island.lake.Lakes;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.shape.*;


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
}
