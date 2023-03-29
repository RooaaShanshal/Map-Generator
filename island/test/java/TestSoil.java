import ca.mcmaster.cas.se2aa4.a2.io.MeshFactory;
import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.altitude.Altitude;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Configuration;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Specification;
import ca.mcmaster.cas.se2aa4.a2.island.lake.Lake;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import ca.mcmaster.cas.se2aa4.a2.island.random.Randomness;
import ca.mcmaster.cas.se2aa4.a2.island.shape.Shapes;
import ca.mcmaster.cas.se2aa4.a2.island.soil.Soil;
import ca.mcmaster.cas.se2aa4.a2.island.water.Aquifer;
import ca.mcmaster.cas.se2aa4.a2.island.water.River;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestSoil {
    static Map map;
    static Structs.Mesh aMesh;

    static Soil soil;
    static Lake lake;

    @BeforeAll
    public static void testing(){
        String[] args = {"-i", "../island/test/java/irregular.mesh", "-o", "irregular.mesh", "-s", "plus", "-a", "volcano", "-l", "3", "-r", "20", "-h", "mild"};
        Configuration c = new Configuration(args);
        HashMap<String,String> options = c.export();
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
        lake = Specification.createLakes(options,map,random);
        map = lake.addLakes();
        soil = Specification.implementSoil(options,map);
        soil.calcHumidity();
    }

    @Test
    public void checkCalcSoilAbs(){
        double value = soil.calcSoilAbsorption(0, 100);
        assertEquals(13.5, value);
    }

    @Test
    public void checkGetAbsorptionLake(){
        Tile t = map.getLands().get(2);
        double abs = soil.getAbsorptionLake(t);
        assert(abs< 60.75);
    }

}
