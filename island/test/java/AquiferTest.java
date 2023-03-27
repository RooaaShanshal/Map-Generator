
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

    Tile aq;
    ArrayList<Tile> aquiferList;
    Structs.Polygon poly;

    public AquiferTest(Map m, Structs.Mesh mesh){
        map = m;
        aMesh = mesh;
        aquiferList = map.getAquifers();
        poly = aMesh.getPolygons(2);
        aq = aquiferList.get(2);
    }
    @Test
    public void notNull(){
        assertNotNull(aq);
    }
    @Test
    public void checkType(){
        for(Tile t : aquiferList){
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
        for(Tile t : aquiferList){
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
        assertEquals(21, map.getAquifers().size());
    }

}
