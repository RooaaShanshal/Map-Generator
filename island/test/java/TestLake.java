import ca.mcmaster.cas.se2aa4.a2.io.MeshFactory;
import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.altitude.Altitude;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Configuration;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Specification;
import ca.mcmaster.cas.se2aa4.a2.island.lake.Lake;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import ca.mcmaster.cas.se2aa4.a2.island.map.Type;
import ca.mcmaster.cas.se2aa4.a2.island.random.Randomness;
import ca.mcmaster.cas.se2aa4.a2.island.shape.Shapes;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.Random;

public class TestLake {
    static Map map;
    static Structs.Mesh aMesh;

    @BeforeAll
    public static void testing(){
        String[] args = {"-i", "../island/test/java/irregular.mesh", "-o", "lagoon1.mesh", "-s", "plus", "-a", "volcano", "-l", "20"};
        Configuration c = new Configuration(args);
//        aMesh = Specification.createMap(args, c);
        HashMap<String,String> options = c.export();
        //aMesh = Specification.createMap(args, c);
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
        Altitude t = Specification.createAltitude(options,map,random);
        map = t.makeElevation();
        Lake l = Specification.createLakes(options,map,random);
        map = l.addLakes();

        //map = Specification.getMap();

    }

    @Test
    public void sameElevation(){
        for(Tile t : map.getLakes()){
            for(Tile neighbor : t.getNeighbors()){
                if(neighbor.getType().equals(Type.LAKE)){
                    if(t.getElevation() != neighbor.getElevation()){
                        assert  false;
                    }
                }
            }
        }
        assert true;
    }
    @Test
    public void noOceanNeighbors() {
        for (Tile t : map.getLakes()) {
            for (Tile neighbors : t.getNeighbors()) {
                if (neighbors.getType().equals(Type.OCEAN)) {
                    assert  false;
                }
            }
        }
        assert true;
    }
}
