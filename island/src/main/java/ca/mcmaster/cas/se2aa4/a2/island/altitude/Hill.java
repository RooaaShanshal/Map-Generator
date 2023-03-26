package ca.mcmaster.cas.se2aa4.a2.island.altitude;

import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;

import java.util.Random;

public class Hill implements Altitude{
    Map map;
    Random rd;
    double min = 15, max = 25;
    public Hill(Map m, Random random){
        map = m;
        rd = random;
    }

    public Map makeElevation(){
        for(int i = 0; i < map.getLands().size(); i++){
            Tile t = map.getLands().get(i);
            t.setElevation(rd.nextDouble(max - min + 1) + min);
        }
        return map;
    }
}
