package ca.mcmaster.cas.se2aa4.a2.island.water;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Segment;
import ca.mcmaster.cas.se2aa4.a2.island.random.Randomness;

import java.util.ArrayList;

public class River {
    int num;
    Map m;
    Randomness rd;

    Structs.Mesh aMesh;
    ArrayList<Segment> rivers;
    ArrayList<Segment> mergedRivers;
    public River(Map m, int n, Randomness rd){
        num = n;
        this.m = m;
        this.rd = rd;
    }

    public Map createRivers(){
        for(int i = 0; i<num; i++){
            RiverGen r = new RiverGen(m,rd);
            m = r.createRiver();
        }
        Merging();
        System.out.println("Made it after Merging()");
        return m;
    }

    public void Merging(){
        aMesh = m.getM();
        rivers = m.getSegRivers();
        System.out.println("in merging()");
        for(int i = 0; i<rivers.size()-1; i++){
            for(int j = 0; j<rivers.size()-1; j++){
                RiverFlow f = new RiverFlow(aMesh,m);
                f.mergeVolume(rivers.get(i), rivers.get(j));
            }
        }
        System.out.println("finished loop in merging()");
        addingToMerged();
        checkVolume();
    }

    public void checkVolume(){
        mergedRivers = m.getMergedRivers();
        for(Segment s : rivers){
            if(s.getVolume()>100){
                System.out.println("Merged Successfully");
            }else{
                System.out.println("Did not merge volumes");
            }
        }
    }

    public void addingToMerged(){
        rivers = m.getSegRivers();
        for(Segment s : rivers){
            if(s.getVolume()>100){
                System.out.println("seg >100 added had v:"+s.getVolume());
                m.addToMerged(s);
            }else{
                System.out.println("Seg !>100 has v:" + s.getVolume());
            }
        }
    }
}
