package ca.mcmaster.cas.se2aa4.a2.island.export;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.color.*;
import ca.mcmaster.cas.se2aa4.a2.island.color.Elevation;
import ca.mcmaster.cas.se2aa4.a2.island.map.*;

public class Construct {

    public Structs.Mesh process(Map aMap, Structs.Mesh aMesh) {
        Structs.Mesh.Builder clone = Structs.Mesh.newBuilder();
        Colors c = new Debug();
        clone.addAllVertices(aMesh.getVerticesList()).addAllSegments(aMesh.getSegmentsList());
        for(int i = 0; i < aMesh.getPolygonsCount(); i++) {
            Structs.Polygon poly = aMesh.getPolygons(i);
            Tile t = aMap.tiles.get(i);
            Structs.Polygon.Builder pc = Structs.Polygon.newBuilder(poly);
            String color = c.extractColor(t);
            Structs.Property p = Structs.Property.newBuilder().setKey("rgb_color").setValue(color).build();
            pc.addProperties(p);
            clone.addPolygons(pc);
        }
        for(int i = 0; i < aMap.getRivers().size(); i++) {
            for(int j = 0; j<aMap.getRivers().get(i).size(); j++) {
                Structs.Segment s = aMap.getRivers().get(i).get(j);
                Structs.Segment.Builder pc = Structs.Segment.newBuilder(s);
                String color = c.extractColor(s);
                Structs.Property p = Structs.Property.newBuilder().setKey("rgb_color").setValue(color).build();
                pc.addProperties(p);
                clone.addSegments(pc);
            }
        }
        return clone.build();
    }
}
