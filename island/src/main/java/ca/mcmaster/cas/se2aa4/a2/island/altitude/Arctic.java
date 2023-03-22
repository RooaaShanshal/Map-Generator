package ca.mcmaster.cas.se2aa4.a2.island.altitude;

import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;

public class Arctic implements Altitude {
    Map map;

    public Arctic(Map m){
        map = m;
    }

    public Map makeElevation(){
        for(int i = 0; i < map.getLands().size(); i++){
            Tile t = map.getLands().get(i);
            t.setElevation(100);
        }
        for(int i = 0; i < map.getSandsL().size(); i++){
            Tile t = map.getSandsL().get(i);
            t.setElevation(100);
        }
        for(int i = 0; i < map.getSandsO().size(); i++){
            Tile t = map.getSandsO().get(i);
            t.setElevation(50);
        }
        for(int i = 0; i < map.getLakes().size(); i++){
            Tile t = map.getLakes().get(i);
            t.setElevation(100);
        }
        return map;
    }
}
