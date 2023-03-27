import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Configuration;
import ca.mcmaster.cas.se2aa4.a2.island.configuration.Specification;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Segment;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import ca.mcmaster.cas.se2aa4.a2.island.map.Type;
import ca.mcmaster.cas.se2aa4.a2.island.water.Aquifer;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class RiverFlowTest {

    String[] args = {"-s circle -a volcano -l 10 -r 40  -aq 20 -c debug -i img/irregular.mesh -o img/island.mesh"};
    Configuration c = new Configuration(args);
    Structs.Mesh mesh = Specification.createMap(args, c);
    Structs.Polygon p = Structs.Polygon.newBuilder().build();
    Map map = new Map(mesh);
    Structs.Segment s = Structs.Segment.newBuilder().build();
    Segment seg = new Segment(s);



}
