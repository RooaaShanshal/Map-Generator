package ca.mcmaster.cas.se2aa4.a2.island.water;

import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.random.Randomness;

public class River {
    int num;
    Map m;
    Randomness rd;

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
        RiverFlow f = new RiverFlow(m);
        m = f.Merging();
        return m;
    }

}
