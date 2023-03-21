package ca.mcmaster.cas.se2aa4.a2.island.shape;

import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import ca.mcmaster.cas.se2aa4.a2.island.map.Type;

import java.util.ArrayList;

abstract public class ShapeGen implements Shapes {
    Map map;
    public ShapeGen(Map m){
        map = m;
    }
    public Map makeIsland(){
        for(int i = 0; i < map.tiles.size(); i++){
            Tile t = map.tiles.get(i);
            double x = t.getX();
            double y = t.getY();
            t.setType(makeTypes(x, y));
            addToList(t);
        }
        makeElevation();
        return map;
    }

    public void addToList(Tile t){
        if(t.getType().equals(Type.OCEAN)){
            map.addToOceans(t);
        }
        else if(t.getType().equals(Type.LAND)){
            map.addToLands(t);
        }
    }

    public void makeElevation(){
        Tile mountain = makeMountain();
        Tile t2;
        double d;
        double min = 0;
        for(Tile ocean : map.getOceans()) {
            d = getDistance(mountain, ocean);
            if(min == 0 || d<min){
                t2 = ocean;
                min = d;
            }
        }

    }

    public double getDistance(Tile t1, Tile t2){
        double x = t1.getX();
        double y = t1.getY();
        double x1 = t2.getX();
        double y1 = t2.getY();
        return Math.sqrt((y1 - y) * (y1 - y) + (x1 - x) * (x1 - x));
    }

    public Tile makeMountain(){
        int i = (int)(Math.random() * map.getLands().size());
        Tile t = map.getLands().get(i);
        t.setElevation(100);
        map.getLands().set(i, t);
        return t;
    }

    abstract public Type makeTypes(double x, double y);

}
