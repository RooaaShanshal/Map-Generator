import ca.mcmaster.cas.se2aa4.a2.io.MeshFactory;
import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.altitude.Altitude;
import ca.mcmaster.cas.se2aa4.a2.island.biome.BiomeGen;
import ca.mcmaster.cas.se2aa4.a2.island.biome.Biomes;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Configuration;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Specification;
import ca.mcmaster.cas.se2aa4.a2.island.lake.Lake;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.random.Randomness;
import ca.mcmaster.cas.se2aa4.a2.island.shape.Shapes;
import ca.mcmaster.cas.se2aa4.a2.island.soil.Soil;
import ca.mcmaster.cas.se2aa4.a2.island.water.Aquifer;
import ca.mcmaster.cas.se2aa4.a2.island.water.River;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestBiome {
    static Structs.Mesh aMesh;
    static Map map;

    static Biomes b;
    @BeforeAll
    public static void testing(){
        String[] args = {"-s", "circle",  "-a",  "volcano","-l", "10", "-r", "10", "-aq", "20", "-h", "mild", "-b", "tropical", "-seed", "35", "-i", "../island/test/java/irregular.mesh", "-o", "img/island.mesh"};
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
        Lake l = Specification.createLakes(options,map,random);
        map = l.addLakes();
        River r = Specification.createRiver(options,map,random);
        map = r.createRivers();
        Aquifer a = Specification.createAquifer(options, map);
        map = a.setAquiferVolumes();
        Soil soil = Specification.implementSoil(options,map);
        soil.calcHumidity();
        b = Specification.createBiomes(options,map);
    }

    @Test
    public void checkCalcTemp(){
        BiomeGen gen = (BiomeGen) b;
        double check = gen.calcTemperature(55, 35);
        assertEquals(33, check);
    }
}
