package ca.mcmaster.cas.se2aa4.a2.island.export;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.color.Color;
import ca.mcmaster.cas.se2aa4.a2.island.color.Debug;
import ca.mcmaster.cas.se2aa4.a2.island.color.Elevation;
import ca.mcmaster.cas.se2aa4.a2.island.map.*;

public class Construct {

    public Structs.Mesh process(Map aMap, Structs.Mesh aMesh) {
        Structs.Mesh.Builder clone = Structs.Mesh.newBuilder();
        clone.addAllVertices(aMesh.getVerticesList()).addAllSegments(aMesh.getSegmentsList());
        for(int i = 0; i < aMesh.getPolygonsCount(); i++) {
            Structs.Polygon poly = aMesh.getPolygons(i);
            Tile t = aMap.tiles.get(i);
            Structs.Polygon.Builder pc = Structs.Polygon.newBuilder(poly);
            String color = new Elevation().extractColor(t);
            Structs.Property p = Structs.Property.newBuilder().setKey("rgb_color").setValue(color).build();
            pc.addProperties(p);
            clone.addPolygons(pc);
        }
//        for(int i = 0; i < aMap.getRivers().size(); i++) {
//            Structs.Vertex v = aMap.getRivers().get(i);
//            Structs.Vertex.Builder pc = Structs.Vertex.newBuilder(v);
//            String color = new Color().extractColor(v);
//            Structs.Property p = Structs.Property.newBuilder().setKey("rgb_color").setValue(color).build();
//            pc.addProperties(p);
//            clone.addVertices(pc);
//        }
        return clone.build();
    }
}
