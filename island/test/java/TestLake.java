import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import ca.mcmaster.cas.se2aa4.a2.island.map.Type;
import org.junit.jupiter.api.Test;

public class TestLake {
    Map map;
    public TestLake(Map m){
        map = m;
    }

    @Test
    public void sameElevation(){
        for(Tile t : map.getLakes()){
            for(Tile neighbor : t.getNeighbors()){
                if(neighbor.getType().equals(Type.LAKE)){
                    if(t.getElevation() != neighbor.getElevation()){
                        assert false;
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
                    assert false;
                }
            }
        }
        assert false;
    }
}
