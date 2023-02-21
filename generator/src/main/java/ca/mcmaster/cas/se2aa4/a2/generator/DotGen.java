package ca.mcmaster.cas.se2aa4.a2.generator;

import java.awt.*;
import java.io.IOException;
import java.util.*;
import java.util.List;

import ca.mcmaster.cas.se2aa4.a2.io.Structs.Polygon;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Vertex;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Property;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Mesh;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Segment;

public class DotGen {

    private final int width = 500;
    private final int height = 500;
    private final int square_size = 20;

    public Mesh generate() {
        ArrayList<Vertex> vertices = new ArrayList<>();

        // Create all the vertices
        for(int x = 0; x < width; x += square_size) {
            for(int y = 0; y < height; y += square_size) {
                vertices.add(Vertex.newBuilder().setX((double) x).setY((double) y).build());
            }
        }
        // Distribute colors randomly. Vertices are immutable, need to enrich them
        ArrayList<Vertex> verticesWithColors = new ArrayList<>();
        Random bag = new Random();
        for(Vertex v: vertices){
            int red = bag.nextInt(255);
            int green = bag.nextInt(255);
            int blue = bag.nextInt(255);
            String colorCode = red + "," + green + "," + blue;
            Property color = Property.newBuilder().setKey("rgb_color").setValue(colorCode).build();
            Vertex colored = Vertex.newBuilder(v).addProperties(color).build();
            verticesWithColors.add(colored);
        }

        ArrayList<Segment> segments = new ArrayList<>();
        int horizontal_points = width/square_size, vertical_points = height/square_size;
        for(int i=0; i<vertices.size()-1; i++){
            if(i%vertical_points != vertical_points-1)
                segments.add(Segment.newBuilder().setV1Idx(i).setV2Idx(i + 1).build());
            if(i+vertical_points < vertices.size())
                segments.add(Segment.newBuilder().setV1Idx(i).setV2Idx(i+vertical_points).build());
        }


        ArrayList<Segment> segmentsWithColors = new ArrayList<>();
        for(Segment s: segments){
            int i = s.getV1Idx();
            int j = s.getV2Idx();
            Color c1 = extractColor(verticesWithColors.get(i).getPropertiesList());
            Color c2 = extractColor(verticesWithColors.get(j).getPropertiesList());
            int red = (c1.getRed()+c2.getRed())/2;
            int green = (c1.getGreen() + c2.getGreen())/2;
            int blue = (c1.getBlue() + c2.getBlue())/2;
            String colorCode = red + "," + green + "," + blue;
            System.out.println("("+colorCode+")");
            Property color = Property.newBuilder().setKey("rgb_color").setValue(colorCode).build();
            Segment colored_s = Segment.newBuilder(s).addProperties(color).build();
            segmentsWithColors.add(colored_s);
        }

        ArrayList<Polygon> polygons = new ArrayList<>();
        for (int i = 0; i < segments.size(); i+=4) {
            polygons.add(Polygon.newBuilder().setCentroidIdx(i).build());
        }

        ArrayList<Polygon> polygonsWithColors = new ArrayList<>();
        for(Polygon p: polygons){
            int red = bag.nextInt(255);
            int green = bag.nextInt(255);
            int blue = bag.nextInt(255);
            String colorCode = red + "," + green + "," + blue;
            Property color = Property.newBuilder().setKey("rgb_color").setValue(colorCode).build();
            Polygon colored = Polygon.newBuilder(p).addProperties(color).build();
            polygonsWithColors.add(colored);
        }

        return Mesh.newBuilder().addAllVertices(verticesWithColors).addAllSegments(segmentsWithColors).addAllPolygons(polygonsWithColors).build();
    }

    private Color extractColor(List<Property> properties) {
        String val = null;
        for(Property p: properties) {
            if (p.getKey().equals("rgb_color")) {
                System.out.print( "["+ p.getValue() + "] ");
                val = p.getValue();
            }
        }
        if (val == null)
            return Color.BLACK;
        String[] raw = val.split(",");
        int red = Integer.parseInt(raw[0]);
        int green = Integer.parseInt(raw[1]);
        int blue = Integer.parseInt(raw[2]);
        return new Color(red, green, blue);
    }
}
