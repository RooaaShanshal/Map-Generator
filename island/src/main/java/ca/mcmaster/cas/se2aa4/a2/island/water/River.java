package ca.mcmaster.cas.se2aa4.a2.island.water;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Segment;

import java.util.ArrayList;
import java.util.Random;

public class River {
    int num;
    Map m;
    Random random;

    Structs.Mesh aMesh;
    ArrayList<Segment> rivers;
    ArrayList<Segment> mergedRivers;
    public River(Map m, int n, Random rd){
        num = n;
        this.m = m;
        random = rd;
    }

    public Map createRivers(){
        for(int i = 0; i<num; i++){
            RiverGen r = new RiverGen(m,random);
            m = r.createRiver();
        }
        RiverFlow f = new RiverFlow(m);
        m = f.Merging();
        return m;
    }

}
