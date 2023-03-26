package ca.mcmaster.cas.se2aa4.a2.island.lake;

import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import ca.mcmaster.cas.se2aa4.a2.island.map.Type;

import java.util.*;

public class Lakes implements Lake {
    int lake;
    final double volume = 150;
    Map map;
    Random random;
    public Lakes(Map m, int lake, Random rd) {
        map = m;
        this.lake = lake;
        random = rd;
    }

    public Map addLakes(){
        while(canAddLake()){
            int i = (int)(random.nextDouble(0.0,1.0) * map.getLands().size() );
            Tile t = map.getLands().get(i);
            boolean b = random.nextBoolean() && i<2;
            if(canAddLake(t)){
                t.setType(Type.LAKE);
                t.setVolume(volume);
                map.addToLakes(t);
                map.getLands().remove(t);
                makeNeighborLake(t);
            }
            if(b){
                break;
            }
        }
        return map;
    }
    public void makeNeighborLake(Tile t){
        Queue<Tile> q = new LinkedList<>();
        Tile t2;
        q.add(t);
        boolean b = random.nextBoolean();
        while(!q.isEmpty() && b){
            t2 = q.remove();
            b = random.nextBoolean();
            for(int i = 0; i<t2.getNeighbors().size() && b; i++){
                Tile t3 = t2.getNeighbors().get(i);
                if(t3 == null){
                    break;
                }
                if(canAddLake(t3) && t2.getElevation() == t3.getElevation()){
                    q.add(t3);
                    t3.setType(Type.LAKE);
                    t3.setVolume(volume);
                    map.addToLakes(t3);
                    map.getLands().remove(t3);
                }
            }
            b = random.nextBoolean();
        }
        lake--;
    }
    public boolean canAddLake(){
        return lake > 0;
    }
    public boolean canAddLake(Tile t){
        return noDiffEleNeighbor(t) && noOceanNeighbor(t);
    }
    public boolean noDiffEleNeighbor(Tile tile){
        for(Tile t : tile.getNeighbors()){
            if(t.getType().equals(Type.LAKE)){
                if(t.getElevation() != tile.getElevation()) {
                    return false;
                }
            }
        }
        return true;
    }
    public boolean noOceanNeighbor(Tile tile){
        for(Tile t : tile.getNeighbors()){
            if(t.getType().equals(Type.OCEAN)){
                return false;
            }
        }
        return true;
    }
}
