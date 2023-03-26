import ca.mcmaster.cas.se2aa4.a2.io.MeshFactory;
import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.water.River;
import ca.mcmaster.cas.se2aa4.a2.island.biome.Biomes;
import ca.mcmaster.cas.se2aa4.a2.island.water.Aquifer;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Specification;
import ca.mcmaster.cas.se2aa4.a2.island.export.Construct;
import ca.mcmaster.cas.se2aa4.a2.island.lake.Lake;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Configuration;
import ca.mcmaster.cas.se2aa4.a2.island.altitude.Altitude;
import ca.mcmaster.cas.se2aa4.a2.island.random.Randomness;
import ca.mcmaster.cas.se2aa4.a2.island.shape.Shapes;
import ca.mcmaster.cas.se2aa4.a2.island.soil.Soil;

import java.util.HashMap;
import java.util.Random;

public class Main {

    public static void main(String[] args) throws Exception{
        Configuration c = new Configuration(args);
        HashMap<String,String> options = c.export();
        Structs.Mesh aMesh = new MeshFactory().read(c.export(Configuration.INPUT));
//        Randomness rd = Specification.getRandom(options);
//        Random random = rd.getRd();
        Map map = new Map(aMesh);
//        Shapes s = Specification.createShapes(options,map);
//        map = s.makeIsland();
//        Altitude t = Specification.createAltitude(options,map,random);
//        map = t.makeElevation();
//        Lake l = Specification.createLakes(options,map,random);
//        map = l.addLakes();
//        River r = Specification.createRiver(options,map,random);
//        map = r.createRivers();
//        Aquifer a = Specification.createAquifer(options, map);
//        map = a.setAquiferVolumes();
//        Soil soil = Specification.implementSoil(options,map);
//        soil.calcHumidity();
//        Biomes b = Specification.createBiomes(options,map);
//        map = b.makeBiomes();
        map = Specification.createMap(args, map);
        Structs.Mesh constructed = new Construct().process(map, aMesh);
        new MeshFactory().write(constructed, c.export(Configuration.OUTPUT));

    }
}
