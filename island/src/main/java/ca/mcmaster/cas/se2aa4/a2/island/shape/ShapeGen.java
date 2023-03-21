package ca.mcmaster.cas.se2aa4.a2.island.shape;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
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
        double d, height;
        Tile t1 = makeMountain();
        height = t1.getElevation();
        double min = 0;
        for(Tile ocean : map.getOceans()) {
            d = getDistance(t1, ocean);
            if(min == 0 || d<min){
                min = d;
            }
        }
        for(int i = 0; i < map.tiles.size(); i++){
            Tile t = map.tiles.get(i);
            d = getDistance(t1, t);
            if(d < min){
                double e = height - height*d/min;
                t.setElevation(e);
            }
        }
        printElevation();
    }

    public void printElevation(){
        for(int i = 0; i < map.tiles.size(); i++){
            Tile t = map.tiles.get(i);
            System.out.println("Tile " + i + " has an elevation of " + t.getElevation());
        }
    }

    public double getDistance(Tile t1, Tile t2){
        double x = t1.getX();
        double y = t1.getY();
        double x1 = t2.getX();
        double y1 = t2.getY();
        return Math.sqrt(Math.pow((y1 - y), 2) + Math.pow((x1 - x), 2));
    }

    public Tile makeMountain(){
        int i = (int)(Math.random() * map.getLands().size());
        Tile t = map.getLands().get(i);
        t.setElevation(100);
        return t;
    }

    abstract public Type makeTypes(double x, double y);

}
