package ca.mcmaster.cas.se2aa4.a2.island.Water;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Segment;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;

import java.util.ArrayList;
import java.util.List;

public class RiverFlow {
    Structs.Mesh aMesh;
    Map map;
    ArrayList<Segment> rivers;

    public RiverFlow(Structs.Mesh m, Map map, Segment r1, Segment r2){
        this.map = map;
        aMesh = map.getM();
        rivers = map.getSegRivers();
        mergeVolume(r1, r2);

    }

    public Boolean checkMergeRivers(Segment r1, Segment r2){
        Structs.Vertex r1_v2 = aMesh.getVertices(r1.getV2Idx());
        Structs.Vertex r2_v2 = aMesh.getVertices(r2.getV2Idx());
        return r1_v2 == r2_v2;
    }

    public Segment checkNextRiverSeg(Segment r1){
        int v2Idx = r1.getV2Idx();
        for(Segment seg : rivers){
            if(seg.getV1Idx() == v2Idx){
                return seg;
            }
        }
        return r1;
    }

//    public Segment makeSeg(Structs.Segment segment){
//        return new Segment(segment);
//    }

    public void mergeVolume(Segment r1, Segment r2){
        if(checkMergeRivers(r1, r2)){
            Segment next = checkNextRiverSeg(r1);
            if(next != r1){
                next.setVolume(r1.getVolume() + r2.getVolume());
            }
        }
    }


}
