package ca.mcmaster.cas.se2aa4.a2.island.color;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.biome.BiomeType;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import ca.mcmaster.cas.se2aa4.a2.island.map.Type;

public class Color extends ColorGen{
    String colorCode;

    public String extractColor(Tile tile) {
        String l = 255 + "," + 255 + "," + 255 + "," + 255;
        Type t = tile.getType();
        switch (t) {
            case LAKE -> colorCode = 0 + "," + 0 + "," + 255 + "," + 255;
            case SAND -> colorCode = 255 + "," + 255 + "," + 0 + "," + 255;
            case OCEAN -> colorCode = 0 + "," + 0 + "," + 100 + "," + 255;
            //case AQUIFER -> colorCode = 245 + "," + 40 + "," + 190 + "," + 255;
            default -> colorCode = l;
        }
        colorCode =(int) tile.getElevation()  + "," + 0 + "," + 0 + "," + 255;
        if(tile.getElevation() == 0) {
            switch (t) {
                case LAKE -> colorCode = 0 + "," + 0 + "," + 255 + "," + 255;
                case SAND -> colorCode = 255 + "," + 255 + "," + 0 + "," + 255;
                case OCEAN -> colorCode = 0 + "," + 0 + "," + 100 + "," + 255;
                //case AQUIFER -> colorCode = 245 + "," + 40 + "," + 255 + "," + 255;
                default -> colorCode = l;
            }
        }
        /*if (t.equals(Type.LAND)) {
            //System.out.println("Printing biomes!");
            BiomeType bt = tile.getBiome();
            switch (bt) {
                case ICE_CAP -> colorCode = 240 + "," + 255 + "," + 255 + "," + 255;
                case TUNDRA -> colorCode = 220 + "," + 42 + "," + 48 + "," + 255;
                case TAIGA -> colorCode = 85 + "," + 107 + "," + 47 + "," + 255;
                case RAINFOREST -> colorCode = 31 + "," + 146 + "," + 18 + "," + 255;
                case SAVANNA -> colorCode = 128 + "," + 128 + "," + 0 + "," + 255;
                case DESERT -> colorCode = 255 + "," + 215 + "," + 0 + "," + 255;
                case FOREST -> colorCode = 255 + "," + 140 + "," + 0 + "," + 255;
                case WOODLAND -> colorCode = 34 + "," + 139 + "," + 34 + "," + 255;
                case GRASSLAND -> colorCode = 218 + "," + 165 + "," + 32 + "," + 255;
                default -> colorCode = 154 + "," + 205 + "," + 50 + "," + 255;
            }
        }*/
        return colorCode;
    }
}
