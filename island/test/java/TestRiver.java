import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Configuration;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Specification;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import ca.mcmaster.cas.se2aa4.a2.island.map.Type;
import ca.mcmaster.cas.se2aa4.a2.island.water.River;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestRiver {
    static Map map;
    static Structs.Mesh aMesh;
    static ArrayList<Structs.Segment> riverList;

    @BeforeAll
    public static void testing(){
        String[] args = {"-i", "../island/test/java/irregular.mesh", "-o", "lagoon1.mesh", "-s", "plus", "-a", "volcano", "-l", "3", "-r", "20"};
        Configuration c = new Configuration(args);
        aMesh = Specification.createMap(args, c);
        map = Specification.getMap();
        riverList = map.getRivers();
    }

    @Test
    public void checkAddRiver(){
        Random rd = new Random(25);
        int i = 0;
        int num = 0;
        Structs.Segment s = map.getRivers().get(i);
        for(Structs.Segment seg : map.getRivers()){
            int v1 = seg.getV1Idx();
            if(i != 0){
                int v2 = s.getV2Idx();
                if(v2 != v1){
                    num++;
                }
            }
            s = seg;
            i++;
        }
        assert (num<20);

    }

}
