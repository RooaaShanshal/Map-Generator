package ca.mcmaster.cas.se2aa4.a2.island.map;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import static ca.mcmaster.cas.se2aa4.a2.island.map.Type.*;
import java.util.ArrayList;
import java.util.List;

public class Segment {

    Tile tile;
    Type type;
    int V1Idx;
    int V2Idx;
    double volume;
    Boolean river;
    public Segment(Structs.Segment segment){
        V1Idx = segment.getV1Idx();
        V2Idx = segment.getV2Idx();
        volume = 100;
        river = false;
    }

    public void setVolume(double v){volume = v;}
    public double getVolume() {return volume;}

    public Boolean isRiver(Segment seg){
        return river;
    }

    public int getV1Idx(){
        return V1Idx;
    }

    public int getV2Idx(){
        return V2Idx;
    }

    public void setType(Type type){
        this.type = type;
        river = true;
    }

    public Type getType(){
        return type;
    }


}
