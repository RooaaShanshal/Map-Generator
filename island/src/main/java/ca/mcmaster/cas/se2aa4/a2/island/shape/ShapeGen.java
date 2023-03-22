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
            System.out.println();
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

    abstract public Type makeTypes(double x, double y);

}
