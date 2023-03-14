package ca.mcmaster.cas.se2aa4.a2.generator.export.enricher;

import ca.mcmaster.cas.se2aa4.a2.generator.adt.Mesh;
import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.generator.shapes.Circle;
import java.util.Random;

public class RandomEnricher implements Enricher {

    Mesh mesh;

    public RandomEnricher(Mesh mesh) {
        this.mesh = mesh;
    }

    @Override
    public Structs.Mesh process(Structs.Mesh aMesh) {
        Structs.Mesh.Builder clone = Structs.Mesh.newBuilder();
        Circle shape = new Circle(mesh.getWidth(), mesh.getHeight());
        clone.addAllVertices(aMesh.getVerticesList());
        clone.addAllSegments(aMesh.getSegmentsList());
        for(Structs.Polygon poly: aMesh.getPolygonsList()) {
            Structs.Polygon.Builder pc = Structs.Polygon.newBuilder(poly);
            Structs.Vertex centroid = aMesh.getVertices(pc.getCentroidIdx());
            double x = centroid.getX();
            double y = centroid.getY();
            String color = shape.makeIsland(x,y);
            Structs.Property p = Structs.Property.newBuilder().setKey("rgb_color").setValue(color).build();
            pc.addProperties(p);
            clone.addPolygons(pc);
        }
        return clone.build();
    }
}
