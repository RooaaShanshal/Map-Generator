package ca.mcmaster.cas.se2aa4.a2.island.shape;

import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Type;

public interface Shapes {

    Map makeIsland(Map map);
    Type makeTypes(double x, double y);
}
