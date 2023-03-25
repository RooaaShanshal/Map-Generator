package ca.mcmaster.cas.se2aa4.a2.island.map;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import static ca.mcmaster.cas.se2aa4.a2.island.map.Type.*;
import java.util.ArrayList;
import java.util.List;

public class Segment {

    Tile tile;
    Type t;
    Boolean b;
    Structs.Segment segment;
    List<Integer> tileSegmentsIdx = new ArrayList<>();

    double volume;

    public void getTileSegmentsIdx(){
        tileSegmentsIdx.addAll(tile.polygon.getSegmentIdxsList());
    }

    public void setVolume(double v){ volume = v;}
    public double getVolume() { return volume;}



    public Segment(boolean river){
        river = true;
    }


}
