
import ca.mcmaster.cas.se2aa4.a2.io.MeshFactory;
import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.altitude.Altitude;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Configuration;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Specification;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import ca.mcmaster.cas.se2aa4.a2.island.map.Type;
import ca.mcmaster.cas.se2aa4.a2.island.random.Randomness;
import ca.mcmaster.cas.se2aa4.a2.island.shape.Shapes;
import ca.mcmaster.cas.se2aa4.a2.island.water.Aquifer;
import org.junit.jupiter.api.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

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
        String[] args = {"-s", "circle",  "-a",  "volcano", "-aq", "20", "-h", "wet", "-seed", "35", "-i", "../island/test/java/irregular.mesh", "-o", "img/island.mesh"};
        Configuration c = new Configuration(args);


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
        Aquifer a = Specification.createAquifer(options, map);
        map = a.setAquiferVolumes();
        //map = Specification.getMap();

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
