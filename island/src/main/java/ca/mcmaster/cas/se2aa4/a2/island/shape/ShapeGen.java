package ca.mcmaster.cas.se2aa4.a2.island.shape;

import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import ca.mcmaster.cas.se2aa4.a2.island.map.Type;

abstract public class ShapeGen implements Shapes {
    public Map makeIsland(Map map){
        for(int i = 0; i < map.tiles.size(); i++){
            Tile t = map.tiles.get(i);
            double x = t.getCentroid().getX();
            double y = t.getCentroid().getY();
            t.setType(makeTypes(x, y));
            addToList(t, map);
        }
        return map;
    }

    public void addToList(Tile t, Map m){
        if(t.getType().equals(Type.OCEAN)){
            m.addToOceans(t);
        }
    }
    abstract public Type makeTypes(double x, double y);

}
