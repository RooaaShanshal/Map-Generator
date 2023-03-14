package ca.mcmaster.cas.se2aa4.a2.island;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.shape.*;
import ca.mcmaster.cas.se2aa4.a2.island.map.*;

public class Construct {

    public Structs.Mesh process(Map aMap, Structs.Mesh aMesh) {
        Structs.Mesh.Builder clone = Structs.Mesh.newBuilder();
        Shapes shape = new Circle(500, 500);
        clone.addAllVertices(aMesh.getVerticesList()).addAllSegments(aMesh.getSegmentsList());
        for(Structs.Polygon poly: aMesh.getPolygonsList()) {
            Structs.Polygon.Builder pc = Structs.Polygon.newBuilder(poly);
            Structs.Vertex centroid = aMesh.getVertices(pc.getCentroidIdx());
            double x = centroid.getX();
            double y = centroid.getY();
            Structs.Property p = shape.makeIsland();
            pc.addProperties(p);
            clone.addPolygons(pc);
        }
        return clone.build();
        return aMesh;
    }
}
