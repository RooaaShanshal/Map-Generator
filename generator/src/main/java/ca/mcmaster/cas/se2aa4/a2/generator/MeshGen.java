package ca.mcmaster.cas.se2aa4.a2.generator;

import ca.mcmaster.cas.se2aa4.a2.io.Structs.Mesh;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Polygon;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Segment;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Vertex;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Property;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public abstract class MeshGen implements MeshADT {
    public int width = 500;
    public int height = 500;
    int square_size = 20;
    ArrayList<Polygon> polygons = new ArrayList<>();
    ArrayList<Segment> segments = new ArrayList<>();
    ArrayList<Vertex> vertices = new ArrayList<>();

    public double make2Decimal(double variable){
        String str_variable = two_decimal.format(variable);
        variable = Double.parseDouble(str_variable);
        return variable;
    }

    public boolean equals(Vertex vertex1, Vertex vertex2){
        double x1 = vertex1.getX();
        double y1 = vertex1.getY();
        double x2 = vertex2.getX();
        double y2 = vertex2.getY();
        return x1 == x2 && y1 == y2;
    }

    public int contains(Vertex vertex){
        for(int i = 0; i<vertices.size(); i++){
            if(equals(vertex, vertices.get(i)))
                    return i;
        }
        return -1;
    }

    public int contains(Segment segment){
        int idx1 = segment.getV1Idx();
        int idx2 = segment.getV2Idx();
        for(int i=0; i < segments.size(); i++){
            int idx3 = segments.get(i).getV1Idx();
            int idx4 = segments.get(i).getV2Idx();
            if(idx1 == idx3)
                if(idx2==idx4)
                    return i;
        }
        return -1;
    }

    public int contains(Polygon p){
        List<Integer> s1 = p.getSegmentIdxsList();
        for(int i=0; i<polygons.size();i++){
            List<Integer> s2 = polygons.get(i).getSegmentIdxsList();
            int count=0;
            for(Integer seg1 : s1){
                for(Integer seg2 : s2){
                    if(seg1.equals(seg2)){
                        count++;
                    }
                }
            }
            if(count == s1.size())
                return i;
        }
        return -1;
    }

    public Color extractColor(List<Property> properties){
        String val = null;
        for(Property p: properties) {
            if (p.getKey().equals("rgb_color")) {
                val = p.getValue();
            }
        }
        if (val == null)
            return Color.BLACK;
        String[] raw = val.split(",");
        int red = Integer.parseInt(raw[0]);
        int green = Integer.parseInt(raw[1]);
        int blue = Integer.parseInt(raw[2]);
        //int alpha = Integer.parseInt(raw[3]);
        return new Color(red, green, blue);
    }

    public void generateSegmentsColors(){
        ArrayList<Segment> segmentsWithColors = new ArrayList<>();
        for(Segment s: segments){
            int i = s.getV1Idx();
            int j = s.getV2Idx();
            Color c1 = extractColor(vertices.get(i).getPropertiesList());
            Color c2 = extractColor(vertices.get(j).getPropertiesList());
            int red = (c1.getRed()+c2.getRed())/2;
            int green = (c1.getGreen() + c2.getGreen())/2;
            int blue = (c1.getBlue() + c2.getBlue())/2;
            //int alpha = (c1.getAlpha() + c2.getAlpha())/2;
            String colorCode = red + "," + green + "," + blue;
            Property color = Property.newBuilder().setKey("rgb_color").setValue(colorCode).build();
            Segment colored_s = Segment.newBuilder(s).addProperties(color).build();
            segmentsWithColors.add(colored_s);
        }
        segments = segmentsWithColors;
    }

    public void generatePolygonsWithColors() {
        Random bag = new Random();
        ArrayList<Polygon> polygonsWithColors = new ArrayList<>();
        for (Polygon p: polygons) {
            int red = bag.nextInt(255);
            int green = bag.nextInt(255);
            int blue = bag.nextInt(255);
            int alpha = bag.nextInt(255);
            String colorCode = red + "," + green + "," + blue + "," + alpha;
            Property color = Property.newBuilder().setKey("rgb_color").setValue(colorCode).build();
            Polygon colored_p = Polygon.newBuilder(p).addProperties(color).build();
            polygonsWithColors.add(colored_p);
        }
        polygons = polygonsWithColors;
    }

    public void generateVerticesColors(){
        ArrayList<Vertex> verticesWithColors = new ArrayList<>();
        Random bag = new Random();
        for(Vertex v: vertices){
            int red = bag.nextInt(255);
            int green = bag.nextInt(255);
            int blue = bag.nextInt(255);
            String colorCode = red + "," + green + "," + blue;
            //System.out.println("Color: " + colorCode);
            Property color = Property.newBuilder().setKey("rgb_color").setValue(colorCode).build();
            Vertex colored = Vertex.newBuilder(v).addProperties(color).build();
            verticesWithColors.add(colored);
        }
        vertices = verticesWithColors;
    }

    public void printSegments(){
        int i = 0;
        for(Segment s : segments){
            Vertex v1 = vertices.get(s.getV1Idx());
            Vertex v2 = vertices.get(s.getV2Idx());
            System.out.println(i + " V1: " + v1.getX() + " " + v1.getY() + " V2: " + v2.getX() + " " + v2.getY());
            i++;
        }
    }

    void printSeg(Polygon p){
        Vertex v1, v2;
        for(int s : p.getSegmentIdxsList()){
            v1 = vertices.get(segments.get(s).getV1Idx());
            v2 = vertices.get(segments.get(s).getV2Idx());
            System.out.println(" V1: (" + v1.getX() +"," + v1.getY() + ") V2: (" + v2.getX() + "," + v2.getY() + ")");
        }
    }

    public abstract Mesh generateMesh();
}
