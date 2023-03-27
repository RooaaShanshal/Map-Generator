import ca.mcmaster.cas.se2aa4.a2.io.MeshFactory;
import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Specification;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Configuration;


public class Main {

    public static void main(String[] args) throws Exception{
        Configuration c = new Configuration(args);
        Structs.Mesh constructed = Specification.createMap(args, c);
        new MeshFactory().write(constructed, c.export(Configuration.OUTPUT));

    }
}
