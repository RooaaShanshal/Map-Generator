package ca.mcmaster.cas.se2aa4.a2.visualizer;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Mesh;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Vertex;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Property;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Segment;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Polygon;
import org.apache.batik.ext.awt.geom.Polygon2D;

import java.awt.Graphics2D;
import java.awt.Stroke;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

public class GraphicRenderer {

    private static final int THICKNESS = 5; //set the thickness of vertices
    public void render(Mesh aMesh, Graphics2D canvas, String mode, String irregular) {
        canvas.setColor(Color.BLACK);
        Stroke stroke = new BasicStroke(1.5f); //set the thickness of segment lines
        canvas.setStroke(stroke);

        for(Polygon p: aMesh.getPolygonsList()){
            int size = p.getSegmentIdxsCount();
            int[] x_points = new int[size];
            int[] y_points = new int[size];
            int i = 0;
            int V_x, V_y;
            List<Integer> segsIdxs = p.getSegmentIdxsList();
            for(Integer idx: segsIdxs) {
                Segment s = aMesh.getSegments(idx);
                if (Objects.equals(irregular, "-i")) {
                    V_x = (int) aMesh.getVertices(s.getV1Idx()).getX();
                    V_y = (int) aMesh.getVertices(s.getV1Idx()).getY();
                }
                else {
                    if(i==0 || i==3){
                        V_x = (int) aMesh.getVertices(s.getV2Idx()).getX();
                        V_y = (int) aMesh.getVertices(s.getV2Idx()).getY();
                    }else {
                        V_x = (int) aMesh.getVertices(s.getV1Idx()).getX();
                        V_y = (int) aMesh.getVertices(s.getV1Idx()).getY();
                    }
                }
                x_points[i] = V_x;
                y_points[i] = V_y;
                i++;
            }
            Color old = canvas.getColor();
            if (Objects.equals(mode, "-X"))
                canvas.setColor(Color.BLACK);
            else
                canvas.setColor(extractColor(p.getPropertiesList()));
            canvas.fillPolygon(x_points,y_points,size);
            canvas.setColor(old);
        }

//        for(Polygon p: aMesh.getPolygonsList()){
//            int size = p.getSegmentIdxsCount();
//            int[] x_points = new int[size];
//            int[] y_points = new int[size];
//            int i = 0;
//            int V_x, V_y;
//            List<Integer> segsIdxs = p.getSegmentIdxsList();
//            for(Integer idx: segsIdxs) {
//                Segment s = aMesh.getSegments(idx);
//                if(i==0 || i==3){
//                    V_x = (int) aMesh.getVertices(s.getV2Idx()).getX();
//                    V_y = (int) aMesh.getVertices(s.getV2Idx()).getY();
//                }else {
//                    V_x = (int) aMesh.getVertices(s.getV1Idx()).getX();
//                    V_y = (int) aMesh.getVertices(s.getV1Idx()).getY();
//                }
//                x_points[i] = V_x;
//                y_points[i] = V_y;
//                i++;
//            }
//            Color old = canvas.getColor();
//            if (Objects.equals(mode, "-X"))
//                canvas.setColor(Color.BLACK);
//            else
//                canvas.setColor(extractColor(p.getPropertiesList()));
//            canvas.fillPolygon(x_points,y_points,size);
//            canvas.setColor(old);
//        }

        for(Segment s : aMesh.getSegmentsList()) {
            int V1 = s.getV1Idx();
            int V2 = s.getV2Idx();
            double V1_x = aMesh.getVertices(V1).getX();
            double V1_y = aMesh.getVertices(V1).getY();
            double V2_x = aMesh.getVertices(V2).getX();
            double V2_y = aMesh.getVertices(V2).getY();
            Color old = canvas.getColor();
            if (Objects.equals(mode, "-X"))
                canvas.setColor(Color.LIGHT_GRAY);
            else
                canvas.setColor(extractColor(s.getPropertiesList()));
            Line2D line = new Line2D.Double(V1_x, V1_y, V2_x, V2_y);
            canvas.draw(line);
            canvas.setColor(old);
        }
        for (Vertex v: aMesh.getVerticesList()) {
            double centre_x = v.getX() - (THICKNESS/2.0d);
            double centre_y = v.getY() - (THICKNESS/2.0d);
            Color old = canvas.getColor();
            if (Objects.equals(mode, "-X"))
                canvas.setColor(Color.LIGHT_GRAY);
            else
                canvas.setColor(extractColor(v.getPropertiesList()));
            Ellipse2D point = new Ellipse2D.Double(centre_x, centre_y, THICKNESS, THICKNESS);
            canvas.fill(point);
            canvas.setColor(old);

        }

        for(Polygon p : aMesh.getPolygonsList()){
            int vIdx = p.getCentroidIdx();
            System.out.println(vIdx);
            Vertex v = aMesh.getVertices(vIdx);

            double centre_x = v.getX() - (THICKNESS/2.0d);
            double centre_y = v.getY() - (THICKNESS/2.0d);
            Color old = canvas.getColor();
            if (Objects.equals(mode, "-X"))
                canvas.setColor(Color.RED);
            else
                canvas.setColor(extractColor(v.getPropertiesList()));
            Ellipse2D point = new Ellipse2D.Double(centre_x, centre_y, THICKNESS, THICKNESS);
            canvas.fill(point);
            canvas.setColor(old);
        }
    }

    private Color extractColor(List<Property> properties) {
        String val = null;
        for(Property p: properties) {
            if (p.getKey().equals("rgb_color")) {
                System.out.println(p.getValue());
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
