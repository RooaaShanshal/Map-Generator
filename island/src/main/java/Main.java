import ca.mcmaster.cas.se2aa4.a2.io.MeshFactory;
import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.Construct;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Configuration;

public class Main {

    public static void main(String[] args) throws Exception{
        Configuration c = new Configuration(args);
        Structs.Mesh aMesh = new MeshFactory().read(c.input());
        Map map = new Map(aMesh);
        Structs.Mesh constructed = new Construct().process(map, aMesh);

        new MeshFactory().write(constructed, c.export(Configuration.FILENAME));

    }
}
