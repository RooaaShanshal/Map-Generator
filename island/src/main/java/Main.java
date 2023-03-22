import ca.mcmaster.cas.se2aa4.a2.io.MeshFactory;
import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.Water.Aquifer;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Specification;
import ca.mcmaster.cas.se2aa4.a2.island.export.Construct;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Configuration;
import ca.mcmaster.cas.se2aa4.a2.island.shape.Circle;
import ca.mcmaster.cas.se2aa4.a2.island.shape.ShapeGen;
import ca.mcmaster.cas.se2aa4.a2.island.altitude.Arctic;
import ca.mcmaster.cas.se2aa4.a2.island.altitude.Altitude;
import ca.mcmaster.cas.se2aa4.a2.island.shape.Shapes;

public class Main {

    public static void main(String[] args) throws Exception{
        Configuration c = new Configuration(args);
        Structs.Mesh aMesh = new MeshFactory().read(c.input());
        Map map = new Map(aMesh);
        Shapes s = Specification.createShape(c, map);
        map = s.makeIsland();
        Altitude t = Specification.createAltitude(c, map);
        map = t.makeElevation();
        Aquifer a = Specification.createAquifer(c, map);
        map = a.setHumidity();
        Structs.Mesh constructed = new Construct().process(map, aMesh);
        new MeshFactory().write(constructed, c.export(Configuration.OUTPUT));

    }
}
