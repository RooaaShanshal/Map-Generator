package ca.mcmaster.cas.se2aa4.a2.island.color;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.map.Segment;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;

abstract public class ColorGen implements Colors{

    public String extractColor(Structs.Segment v){
        return 0 + "," + 213 + "," + 255 + "," + 255;
    }

    public String extractColor(Segment seg){
        double volume = seg.getVolume();
        return 0 + "," + 213 + "," + 255 + "," + (int)(volume/100);
    }
    abstract public String extractColor(Tile tile);
}
