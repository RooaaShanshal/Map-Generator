
import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Configuration;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Specification;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import ca.mcmaster.cas.se2aa4.a2.island.map.Type;
import ca.mcmaster.cas.se2aa4.a2.island.water.Aquifer;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class AquiferTest {
    String[] args = {"-s circle -a volcano -l 10 -r 40  -aq 20 -c debug -i img/irregular.mesh -o img/island.mesh"};
    Configuration c = new Configuration(args);
    Structs.Mesh mesh = Specification.createMap(args, c);
    Structs.Polygon p = Structs.Polygon.newBuilder().build();
    Map map = new Map(mesh);
    int numOfAquifers = 2;
    Aquifer aq = new Aquifer(map, numOfAquifers);

    @Test
    public void notNull(){
        assertNotNull(aq);
    }
    @Test
    public void checkType(){
        for(Tile t : map.getAquifers()){
            if(t.getType().equals(Type.AQUIFER)){
                assert true;
            }
            else{
                assert false;
            }
        }
    }
    @Test
    public void checkVolume(){
        for(Tile t : map.getAquifers()){
            if(t.getVolume() == 100){
                assert true;
            }else{
                assert false;
            }
        }
    }
    @Test
    public void checkAddToAquifers(){
        Tile t = new Tile(mesh, p);
        map.addToAquifers(t);
        assertEquals(1, map.getAquifers().size());
    }
    @Test
    public void checkSetAquifer(){
        Tile t = new Tile(mesh, p);
        aq.setAquifer(t);
        assertEquals(Type.AQUIFER, t.getType());
    }
}
