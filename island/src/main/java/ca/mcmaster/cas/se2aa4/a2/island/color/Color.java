package ca.mcmaster.cas.se2aa4.a2.island.color;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.biome.BiomeType;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
import ca.mcmaster.cas.se2aa4.a2.island.map.Type;

public class Color {
    String colorCode;

    public String extractColor(Structs.Vertex v){
        return 0 + "," + 0 + "," + 100 + "," + 255;
    }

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
        if (t.equals(Type.LAND)) {
            //System.out.println("Printing biomes!");
            BiomeType bt = tile.getBiome();
            switch (bt) {
                case ICE_CAP -> colorCode = 189 + "," + 222 + "," + 236 + "," + 255;
                case TUNDRA -> colorCode = 165 + "," + 42 + "," + 42 + "," + 255;
                case TAIGA -> colorCode = 60 + "," + 179 + "," + 113 + "," + 255;
                case RAINFOREST -> colorCode = 50 + "," + 205 + "," + 50 + "," + 255;
                case SAVANNA -> colorCode = 255 + "," + 165 + "," + 0 + "," + 255;
                case DESERT -> colorCode = 218 + "," + 165 + "," + 32 + "," + 255;
                case FOREST -> colorCode = 107 + "," + 142 + "," + 35 + "," + 255;
                case WOODLAND -> colorCode = 139 + "," + 0 + "," + 0 + "," + 255;
                case GRASSLAND -> colorCode = 160 + "," + 82 + "," + 45 + "," + 255;
                default -> colorCode = 154 + "," + 205 + "," + 50 + "," + 255;
            }
        }
        return colorCode;
    }
}
