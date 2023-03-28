
import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Configuration;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Specification;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import ca.mcmaster.cas.se2aa4.a2.island.map.Type;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class AquiferTest {

    int numOfAquifers = 20;
    static Structs.Mesh aMesh;
    static Map map;

    static Tile aq;
    static ArrayList<Tile> aquiferList;
    static Structs.Polygon poly;

    @BeforeAll
    public static void testing(){
        String[] args = {"-s", "circle",  "-a",  "volcano",  "-l", "15", "-r", "10", "-aq", "20", "-h", "wet", "-b", "tropical", "-seed", "35", "-i", "../island/test/java/irregular.mesh", "-o", "img/island.mesh"};
        Configuration c = new Configuration(args);
        aMesh = Specification.createMap(args, c);
        map = Specification.getMap();
        aquiferList = map.getAquifers();
        aq = aquiferList.get(2);
        poly = aMesh.getPolygons(2);
    }
    @Test
    public void notNull(){
        System.out.println("not null");
        assertNotNull(aq);
    }
    @Test
    public void checkType(){
        for(Tile t : aquiferList){
            if(t.getType().equals(Type.AQUIFER)){

                assert true;
            }else assert false;
        }
    }
    @Test
    public void checkVolume(){
        for(Tile t : aquiferList){
            if(t.getVolume() == 100){
                System.out.println("volume is 100");
                assert true;
            }else{
                System.out.println("volume is not 100 :(");
                assert false;
            }
        }
    }
    @Test
    public void checkAddToAquifers(){
        System.out.println("Before adding a tile: " + aquiferList.size());
        Tile t = new Tile(aMesh, poly);
        t.setType(Type.AQUIFER);
        t.setVolume(100);
        map.addToAquifers(t);
        System.out.println("After adding a tile: " + aquiferList.size());
        assertEquals(21, map.getAquifers().size());
    }

}
