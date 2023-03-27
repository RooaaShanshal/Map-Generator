
import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Configuration;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Specification;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import ca.mcmaster.cas.se2aa4.a2.island.map.Type;
import ca.mcmaster.cas.se2aa4.a2.island.water.Aquifer;
import org.junit.jupiter.api.*;
import org.mockito.Mock;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class AquiferTest {

    int numOfAquifers = 20;
    Structs.Mesh aMesh;
    Map map;
    Aquifer aq;
    Structs.Polygon poly;

    public AquiferTest(Map m, Structs.Mesh mesh){
        map = m;
        aMesh = mesh;
        aq = map.getAquifers()
        poly = aMesh.getPolygons(2);

    }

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
        Tile t = new Tile(aMesh, poly);
        map.addToAquifers(t);
        assertEquals(1, map.getAquifers().size());
    }
    @Test
    public void checkSetAquifer(){
        Tile t = new Tile(aMesh, poly);
        aq.setAquifer(t);
        assertEquals(Type.AQUIFER, t.getType());
    }
}
