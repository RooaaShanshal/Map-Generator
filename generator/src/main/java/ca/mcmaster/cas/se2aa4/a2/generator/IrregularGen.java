package ca.mcmaster.cas.se2aa4.a2.generator;

import ca.mcmaster.cas.se2aa4.a2.io.Structs.Mesh;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Polygon;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Segment;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Vertex;
import org.locationtech.jts.geom.Coordinate;

import java.util.ArrayList;


public class IrregularGen extends MeshGen{

    public Mesh generateMesh(){
        IrregularMesh i = new IrregularMesh();
        i.generate(width, height);
        ArrayList<Coordinate[]> c = i.getVoronoi();
        setPolygons(c);
        generateVerticesColors();
        generateSegmentsColors();
        generatePolygonsWithColors();
        return Mesh.newBuilder().addAllPolygons(polygons).addAllSegments(segments).addAllVertices(vertices).build();
    }

    private void setPolygons(ArrayList<Coordinate[]> c){
        for(Coordinate[] coordinates : c){
            setSegments(coordinates);
        }
    }

    private void setSegments(Coordinate[] coordinates){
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

    private void makePoly(ArrayList<Integer> segmentsIdx){
        Polygon p = Polygon.newBuilder().addAllSegmentIdxs(segmentsIdx).build();
        int i = contains(p);
        if(i == -1)
            polygons.add(p);
    }

    private double makeLimit(double i){
        if(i<0){
            return 0;
        }
        else if(i>500){
            return 500;
        }
        return make2Decimal(i);
    }

}
