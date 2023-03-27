import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Configuration;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Specification;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;

public class TestMain {

    public static void main(String[] args) {
        Configuration c = new Configuration(args);
        Structs.Mesh mesh = Specification.createMap(args, c);
        Map m = Specification.getMap();
        AquiferTest aq = new AquiferTest(m, mesh);
        aq.checkVolume();
        aq.checkAddToAquifers();
        //aq.checkType();

        aq.notNull();
    }
}
