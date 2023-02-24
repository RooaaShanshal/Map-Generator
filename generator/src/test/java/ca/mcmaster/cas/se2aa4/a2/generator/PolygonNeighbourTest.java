package ca.mcmaster.cas.se2aa4.a2.generator;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import org.junit.jupiter.api.Test;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateList;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.triangulate.DelaunayTriangulationBuilder;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PolygonNeighbourTest extends IrregularGen{

    List<Polygon> polygon = generateMesh().getPolygonsList();
    @Test
    void getPolygonsNeighbors(){
        DelaunayTriangulationBuilder builder = new DelaunayTriangulationBuilder();
        IrregularMesh i = new IrregularMesh();
        i.generate(width, height, num_polygons);
        ArrayList<Coordinate[]> c = i.getVoronoi();
        GeometryFactory geom = new GeometryFactory();
        builder.setSites(c);


        //ArrayList<Structs.Polygon> polyNeighbors = new ArrayList<>();

        //List<Integer> mySeg = myPoly.getSegmentIdxsList();

        //ArrayList<Coordinate[]> coord = aMesh.getVoronoi();

        //builder.setSites(coord);

        Geometry triangles = builder.getTriangles(geom);
        builder.setSites(triangles);
        builder.getEdges(geom);
        System.out.println(builder.getEdges(geom));


//        for(Structs.Polygon p : polygon){
//            List<Integer> seg = p.getSegmentIdxsList();
//            for(Integer m : mySeg){
//                for(Integer s : seg){
//                    if(Objects.equals(m, s)){
//                        polyNeighbors.add(p);
//                    }
//                }
//            }
//        }
//        int i = 0;
//        for (Structs.Polygon polyNeighbor : polyNeighbors){
//            System.out.println(polyNeighbor.getNeighborIdxs(i));
//            i++;
//        }

    }
}
