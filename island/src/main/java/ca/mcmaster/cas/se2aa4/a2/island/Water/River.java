package ca.mcmaster.cas.se2aa4.a2.island.Water;

import ca.mcmaster.cas.se2aa4.a2.island.map.Map;

public class River {
    int num;
    public River(int n){
        num = n;
    }

    public Map createRivers(Map m){
        for(int i = 0; i<num; i++){
            RiverGen r = new RiverGen(m);
            m = r.createRiver();
        }
        return m;
    }
}
