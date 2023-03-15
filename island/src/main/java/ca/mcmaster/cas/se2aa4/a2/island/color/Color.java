package ca.mcmaster.cas.se2aa4.a2.island.color;

import ca.mcmaster.cas.se2aa4.a2.island.map.Type;

public class Color {
    String colorCode;

    public String extractColor(Type t) {
        String l = 255 + "," + 255 + "," + 255 + "," + 255;
        switch (t) {
            case LAKE -> colorCode = 0 + "," + 0 + "," + 255 + "," + 255;
            case SAND -> colorCode = 255 + "," + 255 + "," + 0 + "," + 255;
            case OCEAN -> colorCode = 0 + "," + 0 + "," + 100 + "," + 255;
            default -> colorCode = l;
        }
        return colorCode;
    }
}
