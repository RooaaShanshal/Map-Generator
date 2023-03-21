package ca.mcmaster.cas.se2aa4.a2.island.shape;

import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import ca.mcmaster.cas.se2aa4.a2.island.map.Type;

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
        finish();
        return map;
    }

    public void addToList(Tile t){
        if(t.getType().equals(Type.OCEAN)){
            map.addToOceans(t);
        }
        else if(t.getType().equals(Type.LAND)){
            map.addToLands(t);
        }
        else if(t.getType().equals(Type.LAKE)){
            map.addToLakes(t);
        }
    }

    public void waterNeighbour(Tile tile){
        Type type = tile.getType();
        if(!type.equals(Type.LAND)){
            return;
        }
        for(Tile t : tile.getNeighbors()){
            Type type1 = t.getType();
            if(type1.equals(Type.OCEAN)){
                tile.setType(Type.SAND);
                map.getLands().remove(tile);
                map.getSandsO().add(tile);
                return;
            }
            else if(type1.equals(Type.LAKE)){
                tile.setType(Type.SAND);
                map.getLands().remove(tile);
                map.getSandsL().add(tile);
                return;
            }
        }
    }

    public void finish(){
        for(Tile t : map.tiles.values()){
            waterNeighbour(t);
        }
    }

    public void makeElevationA(){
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
    }

    public void makeElevationV(){
        double d, height;
        Tile t1 = makeVolcano();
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
    }

    public double getDistance(Tile t1, Tile t2){
        double x = t1.getX();
        double y = t1.getY();
        double x1 = t2.getX();
        double y1 = t2.getY();
        return Math.sqrt(Math.pow((y1 - y), 2) + Math.pow((x1 - x), 2));
    }

    public Tile makeVolcano(){
        int i = (int)(Math.random() * map.getLands().size());
        Tile t = map.getLands().get(i);
        t.setElevation(150);
        return t;
    }

    abstract public Type makeTypes(double x, double y);

}
