package ca.mcmaster.cas.se2aa4.a2.island.water;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Segment;
import java.util.ArrayList;

public class RiverFlow {
    Structs.Mesh aMesh;
    Map map;
    ArrayList<Segment> rivers, mergedRivers;

    public RiverFlow(Map map){
        this.map = map;
        aMesh = map.getM();
        rivers = map.getSegRivers();
        mergedRivers = new ArrayList<>();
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

    public void mergeVolume(Segment r1, Segment r2){
        if(checkMergeRivers(r1, r2)){
            Segment next = checkNextRiverSeg(r1);
            if(!next.equals(r1)){
                next.setVolume(r1.getVolume() + r2.getVolume());
                mergedRivers.add(next);
            }
        }
    }

    public Map Merging(){
        rivers = map.getSegRivers();
        for(int i = 0; i<rivers.size()-1; i++){
            for(int j = i+1; j<rivers.size()-1; j++){
                mergeVolume(rivers.get(i), rivers.get(j));
            }
        }
        map.setMergedRivers(mergedRivers);
        map.setAllRivers(rivers);
        checkRivers();
        return map;
    }


    public void checkRivers(){
        for(Segment seg : rivers){
            System.out.println("Volume: " + seg.getVolume());
        }
        System.out.println(map.getRivers().size() + ", " + map.getIslandRivers().size());
    }

}
