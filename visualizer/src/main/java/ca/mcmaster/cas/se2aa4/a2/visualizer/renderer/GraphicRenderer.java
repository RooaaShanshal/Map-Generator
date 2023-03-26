package ca.mcmaster.cas.se2aa4.a2.visualizer.renderer;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Mesh;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Vertex;
import ca.mcmaster.cas.se2aa4.a2.visualizer.renderer.properties.ColorProperty;

import java.awt.Graphics2D;
import java.awt.Stroke;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.util.Iterator;
import java.util.Objects;
import java.util.Optional;

public class GraphicRenderer implements Renderer {

    private static final int THICKNESS = 3;
    public void render(Mesh aMesh, Graphics2D canvas) {
        canvas.setColor(Color.BLACK);
        Stroke stroke = new BasicStroke(THICKNESS);
        canvas.setStroke(stroke);
        drawPolygons(aMesh,canvas);
        drawSegments(aMesh, canvas);
    }

    private void drawPolygons(Mesh aMesh, Graphics2D canvas) {
        for(Structs.Polygon p: aMesh.getPolygonsList()){
            drawAPolygon(p, aMesh, canvas);
        }
    }

    private void drawSegments(Mesh aMesh, Graphics2D canvas) {
        for(Structs.Segment s: aMesh.getSegmentsList()) drawSegments(s, aMesh, canvas);
    }

    private void drawAPolygon(Structs.Polygon p, Mesh aMesh, Graphics2D canvas) {
        Hull hull = new Hull();
        for(Integer segmentIdx: p.getSegmentIdxsList()) {
            hull.add(aMesh.getSegments(segmentIdx), aMesh);
        }
        Path2D path = new Path2D.Float();
        Iterator<Vertex> vertices = hull.iterator();
        Vertex current = vertices.next();
        path.moveTo(current.getX(), current.getY());
        while (vertices.hasNext()) {
            current = vertices.next();
            path.lineTo(current.getX(), current.getY());
        }
        path.closePath();
        canvas.draw(path);
        Optional<Color> fill = new ColorProperty().extract(p.getPropertiesList());
        if(fill.isPresent()) {
            Color old = canvas.getColor();
            canvas.setColor(fill.get());
            canvas.fill(path);
            canvas.setColor(old);
        }
    }

    private void drawSegments(Structs.Segment s, Mesh aMesh, Graphics2D canvas) {
        int V1 = s.getV1Idx();
        int V2 = s.getV2Idx();
        double V1_x = aMesh.getVertices(V1).getX();
        double V1_y = aMesh.getVertices(V1).getY();
        double V2_x = aMesh.getVertices(V2).getX();
        double V2_y = aMesh.getVertices(V2).getY();
        Optional<Color> fill = new ColorProperty().extract(s.getPropertiesList());
        int thickness = new ColorProperty().extractThickness(s.getPropertiesList());
        if(fill.isPresent()) {
//            Stroke stroke = new BasicStroke(thickness);
//            canvas.setStroke(stroke);
            Color old = canvas.getColor();
            canvas.setColor(fill.get());
            Line2D line = new Line2D.Double(V1_x, V1_y, V2_x, V2_y);
            canvas.draw(line);
            canvas.setColor(old);
        }

    }

}
