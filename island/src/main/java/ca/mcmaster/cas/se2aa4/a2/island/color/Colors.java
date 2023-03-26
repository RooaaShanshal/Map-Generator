package ca.mcmaster.cas.se2aa4.a2.island.color;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.map.Segment;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;

public interface Colors {
    String extractColor(Structs.Segment v);
    String extractColor(Segment s);
    String extractColor(Tile tile);
}
