package ca.mcmaster.cas.se2aa4.a2.island.biome;

import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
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
            System.out.println("Humidity: " + humidity);
            System.out.println("Elevation: "+elevation);
            double temperature = calcTemperature(elevation, getAvgTemperature());
            Geometry point = setPoint(temperature,humidity);
            System.out.println("Point:" + point);
            t.setBiome(makeType(t,point));
            map.addToBiomes(t);
        }
        return map;
    }
    public double calcTemperature(double elevation, double avgTemperature){
        return avgTemperature - (2*(elevation/55));
    }
    public Geometry setPoint(double temperature, double humidity) {
        Coordinate coord = new CoordinateXY(temperature,humidity);
        return geometryFactory.createPoint(coord);
    }
    abstract public BiomeType makeType(Tile tile, Geometry point);
}
