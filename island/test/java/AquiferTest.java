
import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import ca.mcmaster.cas.se2aa4.a2.island.map.Type;
import ca.mcmaster.cas.se2aa4.a2.island.water.Aquifer;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AquiferTest {
    Structs.Mesh mesh = Structs.Mesh.newBuilder().build();
    Map map = new Map(mesh);
    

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
            }else {
                assert false;
            }
        }
    }

    @Test
    public void checkNum(){
        assertEquals(2, map.getAquifers().size());
    }

}
