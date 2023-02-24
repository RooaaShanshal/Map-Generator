package ca.mcmaster.cas.se2aa4.a2.generator;

import ca.mcmaster.cas.se2aa4.a2.io.Structs.Segment;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Vertex;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Polygon;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Property;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Mesh;


import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GridGen extends MeshGen{
    public Mesh generateMesh(){
        generateVertices();
        generateSegments();
        generatePolygons();
        //printSeg();
        return Mesh.newBuilder().addAllVertices(vertices).addAllSegments(segments).addAllPolygons(polygons).build();
    }

    private void generateVertices(){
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

    private void generateSegments(){
        int vertical_points = height/square_size;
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

    private void generatePolygons(){
        int seg=0;
        int jump = height/square_size*2 + 1;
        int count = jump - 1;
        int jump1 = 0;
        int lastColumn1Index =(width/square_size-1)*(jump);
        while(jump1+2<segments.size()) {
            if(seg == lastColumn1Index){
                jump1 = seg+jump;
            }
            if(seg>lastColumn1Index){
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
        getPolygonsNeighbors();
        generatePolygonsWithColors();
    }

    private void getPolygonsNeighbors(){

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

    private void getCentroids(){
        ArrayList<Polygon> pol = new ArrayList<>();
        for(Polygon p : polygons){
            pol.add(Polygon.newBuilder(p).setCentroidIdx(getCentroid(p)).build());
        }
        polygons = pol;
    }

    private int getCentroid(Polygon p) {
        List<Integer> segmentIdxsList = p.getSegmentIdxsList();
        double x = 0;
        double y = 0;
        int i = 0;
        double V_x, V_y;
        for(Integer idx: segmentIdxsList) {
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

        x = make2Decimal(x/segmentIdxsList.size());
        y = make2Decimal(y/segmentIdxsList.size());

        String colorCode = 254 + "," + 0 + "," + 0 + "," + 255;
        Property color = Property.newBuilder().setKey("rgb_color").setValue(colorCode).build();
        Vertex vertex = Vertex.newBuilder().setX(x).setY(y).addProperties(color).build();
        int index = contains(vertex);
        if(index != -1)
            return index;
        vertices.add(vertex);
        return vertices.size()-1;
    }
}
