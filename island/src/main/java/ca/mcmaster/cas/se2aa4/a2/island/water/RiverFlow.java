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
            System.out.println("in checkMergeRivers");
            Segment next = checkNextRiverSeg(r1);
            if(!next.equals(r1)){
                System.out.println("found a next segment" );
                next.setVolume(r1.getVolume() + r2.getVolume());
                System.out.println("next volume: " + next.getVolume());
                mergedRivers.add(next);
            }
        }else{
            System.out.println("don't have same second vertex");
            System.out.println(r1.getVolume());
            System.out.println(r2.getVolume());
        }
    }

    public Map Merging(){
        rivers = map.getSegRivers();
        System.out.println("in merging()");
        for(int i = 0; i<rivers.size()-1; i++){
            for(int j = i+1; j<rivers.size()-1; j++){
                mergeVolume(rivers.get(i), rivers.get(j));
            }
        }
        System.out.println("finished loop in merging()");
        map.setMergedRivers(mergedRivers);
        checkVolume();
        return map;
    }

    public void checkVolume(){
        System.out.println("river size is " + rivers.size());
        mergedRivers = map.getMergedRivers();
        for(Segment s : mergedRivers){
            if(s.getVolume()>100){
                System.out.println("Merged Successfully");
            }else{
                System.out.println("Did not merge volumes");
            }
        }
    }

//    public void addingToMerged(){
//        for(Segment s : rivers){
//            if(s.getVolume()>100){
//                System.out.println("seg >100 added had v:"+s.getVolume());
//                mergedRivers.add(s);
//            }else{
//                System.out.println("Seg !>100 has v:" + s.getVolume());
//            }
//        }
//        printingMerged();
//    }

//    public void printingMerged(){
//        for(Segment seg : map.getMergedRivers()){
//            System.out.println("merged seg:" + seg.getVolume());
//        }
//    }
}
