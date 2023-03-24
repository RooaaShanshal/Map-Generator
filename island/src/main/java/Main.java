import ca.mcmaster.cas.se2aa4.a2.io.MeshFactory;
import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.Water.River;
import ca.mcmaster.cas.se2aa4.a2.island.biome.Biomes;
import ca.mcmaster.cas.se2aa4.a2.island.Water.Aquifer;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Specification;
import ca.mcmaster.cas.se2aa4.a2.island.export.Construct;
import ca.mcmaster.cas.se2aa4.a2.island.lake.Lake;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Configuration;
import ca.mcmaster.cas.se2aa4.a2.island.altitude.Altitude;
import ca.mcmaster.cas.se2aa4.a2.island.shape.Shapes;
import ca.mcmaster.cas.se2aa4.a2.island.soil.Soil;

import java.util.HashMap;

public class Main {

    public static void main(String[] args) throws Exception{
        Configuration c = new Configuration(args);
        HashMap<String,String> options = c.export();
        Structs.Mesh aMesh = new MeshFactory().read(c.export(Configuration.INPUT));
        Map map = new Map(aMesh);
        Shapes s = Specification.createShapes(options,map);
        map = s.makeIsland();
        Altitude t = Specification.createAltitude(options,map);
        map = t.makeElevation();
        Lake l = Specification.implementLakes(options,map);
        map = l.addLakes();
        River r = new River(map);
        map = r.notFinished();
        Aquifer a = Specification.createAquifer(options, map);
        map = a.setAquiferVolumes();
        //Soil soil = Specification.implementSoil(options,map);

        Aquifer a = Specification.createAquifer(c, map);
        map = a.setAquiferVolumes();

        //Soil soil = Specification.implementSoil(c,map);
        //soil.calcHumidity();
//        Biomes b = Specification.create(options,map);
//        map = b.makeBiomes();
        Structs.Mesh constructed = new Construct().process(map, aMesh);
        new MeshFactory().write(constructed, c.export(Configuration.OUTPUT));

    }
}
