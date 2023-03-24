package ca.mcmaster.cas.se2aa4.a2.island.Water;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;

public class Aquifer implements Humidity{
    Tile aquifer;
    Map map;
    Structs.Mesh aMesh;
    double Volume;

    public Aquifer(Map m, int numOfAquifers){
        map = m;
        aMesh = map.getM();
        makeAquifer(numOfAquifers);
    }
    public void makeAquifer(int numOfAquifers){
        for(int i = 0; i<numOfAquifers; i++){
            setAquifer();
        }
        setAquiferVolumes();
       // setHumidity();
    }


    public int getRandomNumber(int min, int max) {
        return (int) ((Math.random() * (max - min)) + min);
    }
    public Structs.Polygon randomPoly(){
        int i = getRandomNumber(0, aMesh.getPolygonsCount());
        return aMesh.getPolygons(i);
    }

    public void setAquifer(){
        aquifer = new Tile(aMesh, randomPoly());
        map.addToAquifers(aquifer);
    }

    public void setAquiferVolumes(){
        for(int i = 0; i<map.getAquifers().size(); i++){
            Tile t = map.getAquifers().get(i);
            setVolume(t);
        }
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
        t.setVolume(t.getVolume());
    }


}
