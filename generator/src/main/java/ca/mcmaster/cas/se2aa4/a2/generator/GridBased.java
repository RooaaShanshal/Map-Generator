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
        generatePolygons();
        //printSeg();
        return Mesh.newBuilder().addAllVertices(vertices).addAllSegments(segments).addAllPolygons(polygons).build();
    }

    public void generateVertices(){
        Random bag = new Random();
        for(int x = 0; x <= width; x += square_size) {
            for(int y = 0; y <= height; y += square_size) {
                int red = bag.nextInt(255);
                int green = bag.nextInt(255);
                int blue = bag.nextInt(255);
                int alpha = bag.nextInt(255);
                String colorCode = red + "," + green + "," + blue + "," + alpha;
                Property color = Property.newBuilder().setKey("rgb_color").setValue(colorCode).build();
                Vertex vertex = Vertex.newBuilder().setX(x).setY(y).addProperties(color).build();
                if(contains(vertex)==-1)
                    vertices.add(vertex);
            }
        }
    }
    public void generateSegments(){
        int horizontal_points = width/square_size, vertical_points = height/square_size;
        for(int i=0; i<vertices.size()-1; i++){
            Segment seg1 = Segment.newBuilder().setV1Idx(i).setV2Idx(i + 1).build();
            Segment seg2 = Segment.newBuilder().setV1Idx(i).setV2Idx(i+vertical_points+1).build();
            if(vertices.get(i).getY() < vertices.get(i+1).getY() && contains(seg1) == -1)
                segments.add(seg1);
            if(i+vertical_points+1 < vertices.size() && contains(seg2) == -1)
                segments.add(seg2);
        }
        generateSegmentsColors();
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
            int alpha = (c1.getAlpha() + c2.getAlpha())/2;
            String colorCode = red + "," + green + "," + blue + "," + alpha;
            Property color = Property.newBuilder().setKey("rgb_color").setValue(colorCode).build();
            Segment colored_s = Segment.newBuilder(s).addProperties(color).build();
            segmentsWithColors.add(colored_s);
        }
        segments = segmentsWithColors;
    }

    public int contains(Vertex vertex){
        for(int i = 0; i<vertices.size(); i++){
            double x1 = vertex.getX();
            double y1 = vertex.getY();
            double x2 = vertices.get(i).getX();
            double y2 = vertices.get(i).getY();
            if(x1 == x2)
                if(y1==y2)
                    return i;
        }
        return -1;
    }

    public int contains(Segment segment){
        for(int i=0; i < segments.size(); i++){
            int idx1 = segment.getV1Idx();
            int idx2 = segment.getV2Idx();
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

    public void printSeg(){
        int i = 0;
        for(Segment s : segments){
            Vertex v1 = vertices.get(s.getV1Idx());
            Vertex v2 = vertices.get(s.getV2Idx());
            System.out.println(i + " V1: " + v1.getX() + " " + v1.getY() + " V2: " + v2.getX() + " " + v2.getY());
            i++;
        }
    }

    public int getSquareSize(){
        return square_size;
    }

    public void generatePolygons(){
        int seg=0;
        int jump = height/square_size*2 + 1;
        int count = jump - 1;
        int jump1 = 0;
        int last_collumn_1index =(width/square_size-1)*(jump);
        for(int i=0; jump1+2<segments.size(); i++) {
            if(seg == last_collumn_1index){
                jump1 = seg+jump;
            }
            if(seg>last_collumn_1index){
                jump1++;
                polygons.add(Polygon.newBuilder()
                        .addSegmentIdxs(seg)
                        .addSegmentIdxs(seg + 1)
                        .addSegmentIdxs(jump1)
                        .addSegmentIdxs(seg + 3)
                        .build());
                seg+=2;
            }
            else if((seg+2)%count!=0) {
                polygons.add(Polygon.newBuilder()
                        .addSegmentIdxs(seg)
                        .addSegmentIdxs(seg + 1)
                        .addSegmentIdxs(seg + jump)
                        .addSegmentIdxs(seg + 3)
                        .build());
                seg+=2;
            }
            else{
                polygons.add(Polygon.newBuilder()
                        .addSegmentIdxs(seg)
                        .addSegmentIdxs(seg + 1)
                        .addSegmentIdxs(seg + jump)
                        .addSegmentIdxs(seg + 2)
                        .build());
                seg+=3;
                count+=51;
            }
        }
        polygons.add(Polygon.newBuilder()
                .addSegmentIdxs(seg)
                .addSegmentIdxs(seg+1)
                .addSegmentIdxs(jump1+1)
                .addSegmentIdxs(seg + 2).build());
        getCentroids();
        generatePolygonsWithColors();
        getPolygonsNeighbors();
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

    public void getPolygonsNeighbors(){

        int right = (height/square_size);
        for(int i = 0; i<polygons.size(); i++){

            if(((i+1)%(right))!= 0){
                polygons.set(i, Polygon.newBuilder(polygons.get(i)).addNeighborIdxs(i+1).build());
                polygons.set(i+1, Polygon.newBuilder(polygons.get(i+1)).addNeighborIdxs(i).build());
            }

            if((i+right)<polygons.size()){
                polygons.set(i, Polygon.newBuilder(polygons.get(i)).addNeighborIdxs(i+right).build());
                polygons.set(i+right, Polygon.newBuilder(polygons.get(i+right)).addNeighborIdxs(i).build());
            }
        }
    }

    public List<Integer> getSegments(Polygon p){
        List<Integer> segs = p.getSegmentIdxsList();
        return segs;
    }

    public void getCentroids(){
        ArrayList<Polygon> pol = new ArrayList<>();
        for(Polygon p : polygons){
            pol.add(Polygon.newBuilder(p).setCentroidIdx(getCentroid(p)).build());
        }
        polygons = pol;
    }

    public int getCentroid(Polygon p) {
        List<Integer> segs = p.getSegmentIdxsList();
        double x = 0;
        double y = 0;
        int i = 0;
        double V_x, V_y;
        for(Integer idx: segs) {
            Segment s = segments.get(idx);
            if(i==0 || i==3){
                 V_x = vertices.get(s.getV2Idx()).getX();
                 V_y = vertices.get(s.getV2Idx()).getY();
                //System.out.println(idx + " " + V_x + " " + V_y + " V2");
            }
            else {
                 V_x = vertices.get(s.getV1Idx()).getX();
                 V_y = vertices.get(s.getV1Idx()).getY();
                //System.out.println(idx + " " + V_x + " " + V_y + " V1");
            }
            x += V_x;
            y += V_y;
            i++;
        }
        //System.out.println();

        x = make2Decimal(x/segs.size());
        y = make2Decimal(y/segs.size());

        String colorCode = 254 + "," + 0 + "," + 0 + "," + 255;
        Property color = Property.newBuilder().setKey("rgb_color").setValue(colorCode).build();
        Vertex vertex = Vertex.newBuilder().setX(x).setY(y).addProperties(color).build();
        int index = contains(vertex);
        if(index != -1)
            return index;
        vertices.add(vertex);
        return vertices.size()-1;
    }

    public double make2Decimal(double variable){
        String str_variable = two_decimal.format(variable);
        variable = Double.parseDouble(str_variable);
        return variable;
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
        int alpha = Integer.parseInt(raw[3]);
        return new Color(red, green, blue, alpha);
    }

    public ArrayList<Polygon> getPolygons(){
        return polygons;
    }

}
