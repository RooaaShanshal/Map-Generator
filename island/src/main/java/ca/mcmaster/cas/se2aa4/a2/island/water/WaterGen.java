package ca.mcmaster.cas.se2aa4.a2.island.water;

import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import org.locationtech.jts.geom.GeometryFactory;

import java.util.ArrayList;

abstract public class WaterGen {
    Map map;
    ArrayList<Tile> land;
    GeometryFactory geometryFactory = new GeometryFactory();

    public WaterGen(Map m){
        map = m;
        land = map.getLands();
    }


}
