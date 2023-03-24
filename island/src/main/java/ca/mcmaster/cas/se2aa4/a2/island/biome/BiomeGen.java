package ca.mcmaster.cas.se2aa4.a2.island.biome;

import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import ca.mcmaster.cas.se2aa4.a2.island.map.Type;
import org.locationtech.jts.geom.*;

import java.util.ArrayList;

abstract public class BiomeGen implements Biomes {
    Map map;
    ArrayList<Tile> land;
    GeometryFactory geometryFactory = new GeometryFactory();
    public BiomeGen(Map m) {
        map = m;
        land = map.getLands();
    }
    public Map makeBiomes() {
        for (Tile t : land) {
            double humidity = t.getHumidity();
            double elevation = t.getElevation();
            double temperature = calcTemperature(elevation, getSeaLevelTemp());
            Geometry point = setPoint(temperature,humidity);
            t.setBiome(makeType(t,point));
            //System.out.println("Point:" + point);
            map.addToBiomes(t);
        }
        return map;
    }
    public double calcTemperature(double elevation, double tempSeaLevel){
        return tempSeaLevel - (3*(elevation/1000));
    }
    public Geometry setPoint(double humidity, double temperature) {
        Coordinate coord = new CoordinateXY(temperature,humidity);
        return geometryFactory.createPoint(coord);
    }
    abstract public BiomeType makeType(Tile tile, Geometry point);
}
