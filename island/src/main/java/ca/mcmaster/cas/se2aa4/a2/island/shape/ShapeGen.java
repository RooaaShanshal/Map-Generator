package ca.mcmaster.cas.se2aa4.a2.island.shape;

import ca.mcmaster.cas.se2aa4.a2.island.Map;
import ca.mcmaster.cas.se2aa4.a2.island.Tile;
import ca.mcmaster.cas.se2aa4.a2.island.Type;
import ca.mcmaster.cas.se2aa4.a2.island.shape.Shapes;

abstract public class ShapeGen implements Shapes {
    public Map makeIsland(Map map){
        for(int i = 0; i < map.tiles.size(); i++){
            Tile t = map.tiles.get(i);
            double x = t.getCentroid().getX();
            double y = t.getCentroid().getY();
            t.setType(makeTypes(x, y));
        }
        return map;
    }
    abstract public Type makeTypes(double x, double y);
}
