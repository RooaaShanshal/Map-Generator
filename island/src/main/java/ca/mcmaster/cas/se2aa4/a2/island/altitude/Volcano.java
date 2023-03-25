package ca.mcmaster.cas.se2aa4.a2.island.altitude;

import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import ca.mcmaster.cas.se2aa4.a2.island.random.Randomness;

import java.util.Random;

public class Volcano implements Altitude {
    Map map;
    Tile t1;
    double elevation = 150;
    Randomness rd;

    public Volcano(Map m, Randomness rd){
        map = m;
        t1 = makeVolcano();
        this.rd = rd;
    }

    public Map makeElevation(){
        double min = getRadius();
        double d;
        for(int i = 0; i < map.tiles.size(); i++){
            Tile t = map.tiles.get(i);
            d = getDistance(t1, t);
            if(d < min){
                double e = elevation - elevation* d/min;
                t.setElevation(e);
            }
        }
        return map;
    }

    public double getRadius(){
        double d;
        double min = 0;
        for(Tile ocean : map.getOceans()) {
            d = getDistance(t1, ocean);
            if(min == 0 || d<min){
                min = d;
            }
        }
        return min;
    }

    public double getDistance(Tile t1, Tile t2){
        double x = t1.getX();
        double y = t1.getY();
        double x1 = t2.getX();
        double y1 = t2.getY();
        return Math.sqrt(Math.pow((y1 - y), 2) + Math.pow((x1 - x), 2));
    }

    public double getDistance(double x1, double y1, double x2, double y2){
        return Math.sqrt(Math.pow((y1 - y2), 2) + Math.pow((x1 - x2), 2));
    }

    public Tile makeVolcano(){
        int i = (int)(rd.randomDoubleMath() * map.getLands().size() );
        Tile t = map.getLands().get(i);
        t.setElevation(elevation);
        return t;
//        double d = 1000000000;
//        Tile result = map.tiles.get(0);
//        for(int i = 0; i < map.tiles.size(); i++){
//            Tile t = map.tiles.get(i);
//            if (d > getDistance(map.getMax_x(), map.getMax_y(), t.getX(), t.getY())){
//                result = t;
//            }
//        }
//        return result;
    }
}
