package ca.mcmaster.cas.se2aa4.a2.island.Water;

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
        return m;
    }
    public void Merging(){
        aMesh = m.getM();
        rivers = m.getSegRivers();
        for(int i = 0; i<rivers.size()-2; i++){
            RiverFlow f = new RiverFlow(aMesh,m);
            f.mergeVolume(rivers.get(i), rivers.get(i+1));
        }
        checkVolume();
    }

    public void checkVolume(){
        rivers = m.getMergedRivers();
        for(Segment s : rivers){
            if(s.getVolume()>100){
                System.out.println("Merged Successfully");
            }else{
                System.out.println("Did not merge volumes");
            }
        }
    }
}
