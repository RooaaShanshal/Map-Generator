package ca.mcmaster.cas.se2aa4.a2.generator;

import ca.mcmaster.cas.se2aa4.a2.io.Structs.Mesh;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Polygon;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Segment;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Vertex;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Property;
import org.locationtech.jts.geom.Coordinate;

import javax.swing.plaf.PanelUI;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class Convert {
    ArrayList<Vertex> vertices = new ArrayList<>();
    ArrayList<Segment> segments = new ArrayList<>();
    ArrayList<Polygon> polygons = new ArrayList<>();

    public Mesh generate(){
        IrregularMesh i = new IrregularMesh();
        ArrayList<Coordinate[]> c = i.getVoronoi();
        setPolygons(c);
        colorVertices();
        generateSegmentsColors();
        return Mesh.newBuilder().addAllPolygons(polygons).addAllSegments(segments).addAllVertices(vertices).build();
    }

    public void setPolygons(ArrayList<Coordinate[]> c){
        for(Coordinate[] coordinates : c){
            int i = -1;
            int j;
            ArrayList<Integer> segIdx = new ArrayList<>();
            for(Coordinate coordinate : coordinates){
                double x = makeLimit(coordinate.getX());
                double y = makeLimit(coordinate.getY());
                Vertex v = Vertex.newBuilder().setX(x).setY(y).build();
                j = i;
                i = contains(v);
                if(i == -1){
                    vertices.add(v);
                    i = vertices.size()-1;
                }
                if(j!=-1 && i != j){
                    Segment s = Segment.newBuilder().setV1Idx(j).setV2Idx(i).build();
                    int seg = contains(s);
                    if(seg == -1){
                        segments.add(s);
                        seg = segments.size()-1;
                    }
                    segIdx.add(seg);
                }
                makePoly(segIdx);
            }
        }
    }

    public void colorVertices(){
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
        vertices = verticesWithColors;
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

    public void makePoly(ArrayList<Integer> segmentsIdx){
        Polygon p = Polygon.newBuilder().addAllSegmentIdxs(segmentsIdx).build();
        int i = contains(p);
        if(i == -1)
            polygons.add(p);
    }

    public double makeLimit(double i){
        if(i<0){
            return 0;
        }
        else if(i>500){
            return 500;
        }
        return i;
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
        int idx1 = segment.getV1Idx();
        int idx2 = segment.getV2Idx();
        for(int i=0; i < segments.size(); i++){
            int idx3 = segments.get(i).getV1Idx();
            int idx4 = segments.get(i).getV2Idx();
            if(idx1 == idx3 || idx2 == idx3)
                if(idx2==idx4 || idx1 == idx4)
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

}
