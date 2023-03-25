package ca.mcmaster.cas.se2aa4.a2.island.Water;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import ca.mcmaster.cas.se2aa4.a2.island.map.Type;

import java.util.ArrayList;

public class Aquifer {
    Tile aquifer;
    Map map;
    Structs.Mesh aMesh;
    double volume = 100.0;
    int numAq;

    public Aquifer(Map m, int numOfAquifers){
        map = m;
        aMesh = map.getM();
        this.numAq = numOfAquifers;
        makeAquifer(numAq);
        //checkNumAquifers();
        setAquiferVolumes();
        //checkArrayList();
    }
    public void makeAquifer(int numOfAquifers){
        for(int i = 0; i<numOfAquifers; i++){
            Tile t = map.getLands().get(i);
            //System.out.println(t.getType());
            //System.out.println(t.getElevation());
            setAquifer(t);
        }
    }

    public Boolean checkElevation(Tile t){
        return t.getElevation() == 0;
    }


    public void setAquifer(Tile t){
        int i = 0;
        do{
            aquifer = t;
            if(aquifer.getType().equals(Type.LAND)){
                map.addToAquifers(aquifer);
                aquifer.setType(Type.AQUIFER);
                i += 1;
            }
        } while (i != 1);
    }

    public void checkNumAquifers(){
        ArrayList<Tile> aq = map.getAquifers();
        if(aq.size()<numAq){
            int left = numAq - aq.size();
            makeAquifer(left);
        }
    }

    public Map setAquiferVolumes(){
        for(int i = 0; i<map.getAquifers().size(); i++){
            Tile t = map.getAquifers().get(i);
            t.setVolume(volume);
        }
        return map;
    }

    public void checkAquifer(Tile t){
        if (t.getType().equals(Type.AQUIFER)){
            System.out.println("TILE IS AQUIFER");
            System.out.println(t.getVolume());
        }else{
            System.out.println("Not an aquifer :(");
            System.out.println(t.getType());
        }
    }

    public void checkArrayList(){
        ArrayList<Tile> aq = map.getAquifers();
        for( Tile t : aq){
            checkAquifer(t);
        }

        System.out.println(aq.size());
    }



//    @Override
//    public Map setHumidity() {
//        for(int i = 0; i < map.getAquifers().size(); i++){
//            Tile t = map.getAquifers().get(i);
//            t.setVolume(t.getVolume());
//        }
//        return map;
//    }

//    @Override
//    public void setVolume(Tile t) {
//        t.setVolume(Volume);
//    }


}
