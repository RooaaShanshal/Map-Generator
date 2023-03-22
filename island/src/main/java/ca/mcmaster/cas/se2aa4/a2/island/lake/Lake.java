package ca.mcmaster.cas.se2aa4.a2.island.lake;

import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;

public interface Lake {
    boolean canAddLake();
    boolean noOceanNeighbor(Tile tile);
    Map addLakes();
}
