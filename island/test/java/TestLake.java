import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Configuration;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Specification;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import ca.mcmaster.cas.se2aa4.a2.island.map.Type;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class TestLake {
    static Map map;
    static Structs.Mesh aMesh;

    @BeforeAll
    public static void testing(){
        String[] args = {"-i", "../island/test/java/irregular.mesh", "-o", "lagoon1.mesh", "-s", "plus", "-a", "volcano", "-l", "20", "-r", "20", "-t"};
        Configuration c = new Configuration(args);
        aMesh = Specification.createMap(args, c);
        map = Specification.getMap();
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
