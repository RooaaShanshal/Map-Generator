package ca.mcmaster.cas.se2aa4.a2.island.Water;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Segment;

import java.util.ArrayList;
import java.util.List;

public class RiverFlow {
    Structs.Mesh aMesh;
    Map map;
    Segment seg;
    ArrayList<Structs.Segment> rivers;

    int v1_id;

    public RiverFlow(Structs.Mesh m, Structs.Polygon p, Map map){
        this.map = map;
        aMesh = map.getM();
        rivers = map.getRivers();

    }

    public Boolean mergeRivers(Structs.Segment r1, Structs.Segment r2){
        Structs.Vertex r1_v2 = aMesh.getVertices(r1.getV2Idx());
        Structs.Vertex r2_v2 = aMesh.getVertices(r2.getV2Idx());
        return r1_v2 == r2_v2;
    }

    public void setVolume(){

    }

    public void mergeVolume(Structs.Segment r1, Structs.Segment r2){
        if(mergeRivers(r1, r2)){

        }
    }


}
