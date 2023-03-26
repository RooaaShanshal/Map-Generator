package ca.mcmaster.cas.se2aa4.a2.island.water;

import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import java.util.Random;

public class River {
    int num;
    Map m;
    Random random;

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
