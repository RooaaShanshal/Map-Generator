package ca.mcmaster.cas.se2aa4.a2.island;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;

public class Construct {

    public Structs.Mesh process(Structs.Mesh aMesh) {
//        Structs.Mesh.Builder clone = Structs.Mesh.newBuilder();
//        Shapes shape = new Circle(500, 500);
//        clone.addAllVertices(aMesh.getVerticesList());
//        clone.addAllSegments(aMesh.getSegmentsList());
//        for(Structs.Polygon poly: aMesh.getPolygonsList()) {
//            Structs.Polygon.Builder pc = Structs.Polygon.newBuilder(poly);
//            Structs.Vertex centroid = aMesh.getVertices(pc.getCentroidIdx());
//            double x = centroid.getX();
//            double y = centroid.getY();
//            Structs.Property p = shape.makeIsland(x,y);
//            pc.addProperties(p);
//            clone.addPolygons(pc);
//        }
//        return clone.build();
        return aMesh;
    }
}
