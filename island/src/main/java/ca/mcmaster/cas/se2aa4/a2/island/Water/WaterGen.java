package ca.mcmaster.cas.se2aa4.a2.island.Water;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateXY;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;

import java.util.ArrayList;
import java.util.List;

abstract public class WaterGen implements Humidity{
    Map map;
    ArrayList<Tile> land;
    GeometryFactory geometryFactory = new GeometryFactory();

    public WaterGen(Map m){
        map = m;
        land = map.getLands();
    }

//    public Map makeWater(){
//        for(Tile t : land){
//            double humidity = t.getHumidity();
//            double elevation = t.getElevation();
//            Geometry point = setPoint(humidity,temperature);
//
//        }
//    }
//    public Geometry setPoint(double humidity) {
//        Coordinate coord = new CoordinateXY(humidity);
//        return geometryFactory.createPoint(coord);
//    }
//    public Map setHumidity(){
//        return map;
//    }

}
