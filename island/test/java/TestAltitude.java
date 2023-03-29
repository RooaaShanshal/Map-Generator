import ca.mcmaster.cas.se2aa4.a2.io.MeshFactory;
import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.altitude.Altitude;
import ca.mcmaster.cas.se2aa4.a2.island.altitude.Volcano;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Configuration;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Specification;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import ca.mcmaster.cas.se2aa4.a2.island.random.Randomness;
import ca.mcmaster.cas.se2aa4.a2.island.shape.Shapes;
import ca.mcmaster.cas.se2aa4.a2.island.water.Aquifer;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;

public class TestAltitude {

    static Structs.Mesh aMesh;
    static Map map;

    static Tile aq;
    static Altitude t;

    @BeforeAll
    public static void testing(){
        String[] args = {"-s", "circle",  "-a",  "volcano", "-seed", "35", "-i", "../island/test/java/irregular.mesh", "-o", "img/island.mesh"};
        Configuration c = new Configuration(args);
        HashMap<String,String> options = c.export();
        try {
            aMesh = new MeshFactory().read(c.export(Configuration.INPUT));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        map = new Map(aMesh);
        Randomness rd = Specification.getRandom(options);
        Random random = rd.getRd();
        Shapes s = Specification.createShapes(options,map);
        map = s.makeIsland();
        t = Specification.createAltitude(options,map,random);
        map = t.makeElevation();
    }

    @Test
    public void testVolcano(){
        for(Tile t : map.getLands()){
            double elev = t.getElevation();
            if(elev > 150 || elev <20){
                assert false;
            }
        }
        assert true;
    }

    @Test
    public void checkVolcano(){
        int index = 0;
        for(int i = 0; i<map.getLands().size(); i++){
            if(map.getLands().get(i).getElevation() == 150){
                index = i;
                break;
            }
        }
        int i = 0;
        for(Tile check : map.getLands()){
            if(check.getElevation() >= 150 && index != i){
                assert false;
            }
            i++;
        }
        assert true;
    }
}
