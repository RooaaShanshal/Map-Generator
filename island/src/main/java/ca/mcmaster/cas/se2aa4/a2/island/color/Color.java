package ca.mcmaster.cas.se2aa4.a2.island.color;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.biome.BiomeType;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import ca.mcmaster.cas.se2aa4.a2.island.map.Type;

public class Color extends ColorGen{
    String colorCode;

    public String extractColor(Tile tile) {
        int elevation = (int) tile.getElevation();
        String l = 0 + "," + (int)(255-0.93*elevation) + "," + 0 + "," + 255;
        Type t = tile.getType();
        switch (t) {
            case LAKE -> colorCode = 153 + "," + 204 + "," + 255 + "," + 255;
            case SAND -> colorCode = 255 + "," + 255 + "," + 204 + "," + 255;
            case OCEAN -> colorCode = 0 + "," + 84 + "," + 119 + "," + 255;
            default -> colorCode = l;
        }
        if (t.equals(Type.LAND)) {
            System.out.println("Elevation: "+elevation);
            BiomeType bt = tile.getBiome();
            switch (bt) {
                case ICE_CAP -> colorCode = (int)(255-1.7*elevation) + "," + 255 + "," + 255 + "," + 255;
                case TUNDRA -> colorCode = 255 + "," + (int)(135-0.9*elevation) + "," + (int)(135-0.9*elevation) + "," + 255;
                case TAIGA -> colorCode = (int)(155-0.6*elevation) + "," + (int)(255-0.83*elevation) + "," + 0 + "," + 255;
                case RAINFOREST -> colorCode = 30 + "," + (int)(255-1.03*elevation) + "," + 25 + "," + 255;
                case SAVANNA -> colorCode = (int)(255-0.86*elevation) + "," + (int)(200-0.86*elevation) + "," + 0 + "," + 255;
                case DESERT -> colorCode = (int)(255-0.73*elevation) + "," + (int)(222-0.65*elevation) + "," + 0 + "," + 255;
                case FOREST -> colorCode = 34 + "," + (int)(255-0.93*elevation) + "," + 34 + "," + 255;
                case WOODLAND -> colorCode = (int)(255-0.6*elevation) + "," + (int)(145-0.4*elevation) + "," + 0 + "," + 255;
                case GRASSLAND -> colorCode = (int)(160+0.26*elevation) + "," + 215 + "," + (int)(0.76*elevation) + "," + 255;
                default -> colorCode = l;
            }
        }
        return colorCode;
    }
}
