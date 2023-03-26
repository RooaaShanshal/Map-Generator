
import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Configuration;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Specification;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import ca.mcmaster.cas.se2aa4.a2.island.map.Type;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class AquiferTest {

//    String[] args = {"-s","circle","-a","volcano","-aq", "2",  "-i",  "img/irregular.mesh", "-o", "img/island.mesh"};
//    Configuration c = new Configuration(args);
//    Structs.Mesh mesh = Specification.createMap(args);
//    new MeshFactory().write(mesh, c.export(Configuration.OUTPUT));
    Structs.Mesh myMesh = Structs.Mesh.newBuilder().getDefaultInstanceForType();
    Map map = new Map(myMesh);

    Structs.Polygon p = Structs.Polygon.newBuilder().build().getDefaultInstanceForType();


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
        //Tile t = new Tile(myMesh, p);
        Tile t = null;
        map.addToAquifers(t);
        assertEquals(1, map.getAquifers().size());
    }

}
