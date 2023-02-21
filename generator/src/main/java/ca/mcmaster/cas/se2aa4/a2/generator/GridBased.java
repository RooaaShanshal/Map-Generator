package ca.mcmaster.cas.se2aa4.a2.generator;

import ca.mcmaster.cas.se2aa4.a2.io.Structs.Polygon;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Segment;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Vertex;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Mesh;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Property;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GridBased implements MeshADT{

    ArrayList<Vertex> vertices = new ArrayList<>();
    ArrayList<Segment> segments = new ArrayList<>();
    ArrayList<Polygon> polygons = new ArrayList<>();


    public Mesh generateMesh(){
        generateVertices();
        generateSegments();
        segments = generateSegmentsColors();
        generatePolygons();
        return Mesh.newBuilder().addAllVertices(vertices).addAllSegments(segments).addAllPolygons(polygons).build();
    }

    public void generateVertices(){
        Random bag = new Random();
        for(int x = 0; x < width; x += square_size) {
            for(int y = 0; y < height; y += square_size) {
                int red = bag.nextInt(255);
                int green = bag.nextInt(255);
                int blue = bag.nextInt(255);
                String colorCode = red + "," + green + "," + blue;
                Property color = Property.newBuilder().setKey("rgb_color").setValue(colorCode).build();
                vertices.add(Vertex.newBuilder().setX((double) x).setY((double) y).addProperties(color).build());
            }
        }
    }
    public void generateSegments(){
        int horizontal_points = width/square_size, vertical_points = height/square_size;
        for(int i=0; i<vertices.size()-1; i++){
            if(i%vertical_points != vertical_points-1)
                segments.add(Segment.newBuilder().setV1Idx(i).setV2Idx(i + 1).build());
            if(i+vertical_points < vertices.size())
                segments.add(Segment.newBuilder().setV1Idx(i).setV2Idx(i+vertical_points).build());
        }
    }
    public ArrayList<Segment> generateSegmentsColors(){
        ArrayList<Segment> segmentsWithColors = new ArrayList<>();
        for(Segment s: segments){
            int i = s.getV1Idx();
            int j = s.getV2Idx();
            Color c1 = extractColor(vertices.get(i).getPropertiesList());
            Color c2 = extractColor(vertices.get(j).getPropertiesList());
            int red = (c1.getRed()+c2.getRed())/2;
            int green = (c1.getGreen() + c2.getGreen())/2;
            int blue = (c1.getBlue() + c2.getBlue())/2;
            String colorCode = red + "," + green + "," + blue;
            //System.out.println("("+colorCode+")");
            Property color = Property.newBuilder().setKey("rgb_color").setValue(colorCode).build();
            Segment colored_s = Segment.newBuilder(s).addProperties(color).build();
            segmentsWithColors.add(colored_s);
        }
        return segmentsWithColors;
    }

    public void generatePolygons(){
        int seg=0;
        int jump = height/square_size + 1;
        int num_polygon = height*width/(square_size*square_size);
        for(int i=0; i<num_polygon; i++) {
            System.out.print(seg + " ");
            System.out.print(seg+1 + " ");
            System.out.print(seg+jump + " ");
            System.out.println(seg+3 + " ");
            System.out.println(segments.size());
            polygons.add(Polygon.newBuilder()
                    .setSegmentIdxs(1, seg)
                    .setSegmentIdxs(2, seg + 1)
                    .setSegmentIdxs(3, seg + jump)
                    .setSegmentIdxs(4, seg + 3)
                    .build());


            if((i+1)%(jump-1)==0){
                seg += 3;
            }
            else{
                seg += 2;
            }
        }
    }
    public void getCentroid(Polygon p) {
        List<Integer> segs = p.getSegmentIdxsList();
        double x = 0;
        double y = 0;
        for(Integer idx: segs) {
            Segment s = segments.get(idx);
            double V_x = vertices.get(s.getV1Idx()).getX();
            double V_y = vertices.get(s.getV1Idx()).getY();
            x += V_x;
            y += V_y;
        }
        vertices.add(Vertex.newBuilder().setX(x/segs.size()).setY(y/segs.size()).build());
    }

    public Color extractColor(List<Property> properties){
        String val = null;
        for(Property p: properties) {
            if (p.getKey().equals("rgb_color")) {
                //System.out.print( "["+ p.getValue() + "] ");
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
