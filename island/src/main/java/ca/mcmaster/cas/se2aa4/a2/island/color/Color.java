package ca.mcmaster.cas.se2aa4.a2.island.color;

import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import ca.mcmaster.cas.se2aa4.a2.island.map.Type;

public class Color {
    String colorCode;

    public String extractColor(Tile tile) {
        String l = 255 + "," + 255 + "," + 255 + "," + 255;
        Type t = tile.getType();
        switch (t) {
            case LAKE -> colorCode = 0 + "," + 0 + "," + 255 + "," + 255;
            case SAND -> colorCode = 255 + "," + 255 + "," + 0 + "," + 255;
            case OCEAN -> colorCode = 0 + "," + 0 + "," + 100 + "," + 255;
            case AQUIFER -> colorCode = 245 + "," + 40 + "," + 190 + "," + 255;
            default -> colorCode = l;
        }
        colorCode =(int) tile.getElevation()  + "," + 0 + "," + 0 + "," + 255;
        if(tile.getElevation() == 0) {
            switch (t) {
                case LAKE -> colorCode = 0 + "," + 0 + "," + 255 + "," + 255;
                case SAND -> colorCode = 255 + "," + 255 + "," + 0 + "," + 255;
                case OCEAN -> colorCode = 0 + "," + 0 + "," + 100 + "," + 255;
                case AQUIFER -> colorCode = 245 + "," + 40 + "," + 255 + "," + 255;
                default -> colorCode = l;
            }
        }
        return colorCode;
    }
}
