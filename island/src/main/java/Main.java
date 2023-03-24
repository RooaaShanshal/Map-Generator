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

import javax.sound.midi.Soundbank;
//import ca.mcmaster.cas.se2aa4.a2.island.soil.Soil;

public class Main {

    public static void main(String[] args) throws Exception{
        Configuration c = new Configuration(args);
        Structs.Mesh aMesh = new MeshFactory().read(c.input());
        Map map = new Map(aMesh);
        Shapes s = new Specification(map, c).createShape();
        map = s.makeIsland();
        Altitude t = new Specification(map, c).createAltitude();
        map = t.makeElevation();
        try {
            Lake l = new Specification(map, c).getLake();
            map = l.addLakes();
        }
        catch (Exception e){}
        System.out.println("Start");
        River r = new River(map);
        map = r.notFinished();
        System.out.println("finish");
        //Aquifer a = Specification.createAquifer(c, map);
        //assert a != null;
        //map = a.setHumidity();
        //Soil soil = Specification.implementSoil(c,map);
        //soil.calcHumidity();
//        Biomes b = Specification.create(c,map);
//        map = b.makeBiomes();
        Structs.Mesh constructed = new Construct().process(map, aMesh);
        new MeshFactory().write(constructed, c.export(Configuration.OUTPUT));

    }
}
