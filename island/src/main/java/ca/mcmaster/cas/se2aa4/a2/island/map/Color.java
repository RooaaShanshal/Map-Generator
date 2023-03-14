package ca.mcmaster.cas.se2aa4.a2.island.map;

public class Color {
    String colorCode;

    public String extractColor(Tile tile) {
        Type t = tile.type;
        switch (t) {
            case LAKE -> colorCode = "0 + \",\" + 0 + \",\" + 100 + \",\" + 255";
            case LAND -> colorCode = "0 + \",\" + 200 + \",\" + 0 + \",\" + 255";
            case SAND -> colorCode = "255 + \",\" + 255 + \",\" + 0 + \",\" + 255";
            case OCEAN -> colorCode = "0 + \",\" + 0 + \",\" + 255 + \",\" + 255";
            default -> colorCode = "0 + \",\" + 0 + \",\" + 0 + \",\" + 255";
        }
        return colorCode;
    }
}
