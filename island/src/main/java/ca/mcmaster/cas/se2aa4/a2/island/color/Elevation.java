package ca.mcmaster.cas.se2aa4.a2.island.color;

import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import ca.mcmaster.cas.se2aa4.a2.island.map.Type;

public class Elevation extends ColorGen{
    String colorCode;

    public String extractColor(Tile tile) {
        String l = 255 + "," + 255 + "," + 255 + "," + 255;
        int d = (int) tile.getElevation() + 105;
        Type t = tile.getType();
        switch (t) {
            case LAKE -> colorCode = 25 + "," + 200 + "," + 205 + "," + d;
            case SAND -> colorCode = 120 + "," + 95 + "," + 65 + "," + d;
            case OCEAN -> colorCode = 20 + "," + 40 + "," + 140 + "," + d;
            default -> colorCode = l;
        }
        if(tile.getElevation() > 2){
            colorCode = (int) tile.getElevation() + "," + 0 + "," + 0 + "," + 255;
        }
        return colorCode;
    }
}
