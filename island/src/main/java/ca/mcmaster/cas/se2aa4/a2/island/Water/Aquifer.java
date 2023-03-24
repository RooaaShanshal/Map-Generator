package ca.mcmaster.cas.se2aa4.a2.island.Water;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import ca.mcmaster.cas.se2aa4.a2.island.map.Type;

public class Aquifer implements Humidity{
    Tile aquifer;
    Map map;
    Structs.Mesh aMesh;
    double Volume = 100;

    public Aquifer(Map m, int numOfAquifers){
        map = m;
        aMesh = map.getM();
        makeAquifer(numOfAquifers);
    }
    public void makeAquifer(int numOfAquifers){
        for(int i = 0; i<numOfAquifers; i++){
            int num = getRandomNumber(0, map.getLands().size());
            Tile t = map.getLands().get(num);
            setAquifer(t);
        }
       // setHumidity();
    }


    public int getRandomNumber(int min, int max) {
        return (int) ((Math.random() * (max - min)) + min);
    }
    public Structs.Polygon randomPoly(){
        int i = getRandomNumber(0, aMesh.getPolygonsCount());
        return aMesh.getPolygons(i);
    }

    public void setAquifer(Tile t){
        int i = 0;
        do{
            aquifer = t;
            if(aquifer.getType() != Type.AQUIFER && aquifer.getType() != Type.OCEAN){
                map.addToAquifers(aquifer);
                aquifer.setType(Type.AQUIFER);
                i += 1;
            }
        } while (i != 1);
    }

    public Map setAquiferVolumes(){
        for(int i = 0; i<map.getAquifers().size(); i++){
            Tile t = map.getAquifers().get(i);
            setVolume(t);
        }
        return map;
    }



//    @Override
//    public Map setHumidity() {
//        for(int i = 0; i < map.getAquifers().size(); i++){
//            Tile t = map.getAquifers().get(i);
//            t.setVolume(t.getVolume());
//        }
//        return map;
//    }

    @Override
    public void setVolume(Tile t) {
        t.setVolume(Volume);
    }


}
