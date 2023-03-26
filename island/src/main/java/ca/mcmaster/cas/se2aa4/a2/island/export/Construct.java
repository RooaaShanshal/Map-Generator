package ca.mcmaster.cas.se2aa4.a2.island.export;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.color.*;
import ca.mcmaster.cas.se2aa4.a2.island.map.*;

public class Construct {

    public Structs.Mesh process(Map aMap, Structs.Mesh aMesh, Colors c) {
        Structs.Mesh.Builder clone = Structs.Mesh.newBuilder();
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
            Structs.Segment s = aMap.getRivers().get(i);
            Segment seg = aMap.getIslandRivers().get(i);

            Structs.Segment.Builder pc = Structs.Segment.newBuilder(s);
            String colorSeg = c.extractColor(seg);

            Structs.Property p = Structs.Property.newBuilder().setKey("rgb_color").setValue(colorSeg).build();
            pc.addProperties(p);
            clone.addSegments(pc);
        }
        for(Segment s : aMap.getMergedRivers()){
            Structs.Segment segment = Structs.Segment.newBuilder().setV1Idx(s.getV1Idx()).setV2Idx(s.getV2Idx()).build();

            Structs.Segment.Builder pc = Structs.Segment.newBuilder(segment);
            String colorSeg = c.extractColor(s);

            Structs.Property p = Structs.Property.newBuilder().setKey("rgb_color").setValue(colorSeg).build();
            pc.addProperties(p);
            clone.addSegments(pc);
        }
        return clone.build();
    }
}
