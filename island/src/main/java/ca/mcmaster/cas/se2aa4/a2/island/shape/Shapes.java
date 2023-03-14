package ca.mcmaster.cas.se2aa4.a2.island.shape;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.Map;
import ca.mcmaster.cas.se2aa4.a2.island.Type;

public interface Shapes {

    public Map makeIsland(Map map);
    public Type makeTypes(double x, double y);
}
