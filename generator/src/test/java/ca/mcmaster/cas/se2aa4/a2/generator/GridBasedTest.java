package ca.mcmaster.cas.se2aa4.a2.generator;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;

import ca.mcmaster.cas.se2aa4.a2.io.Structs.*;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Mesh;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class GridBasedTest {

    @Test
    public void meshIsNotNull() {
        GridBased mesh = new GridBased();
        Structs.Mesh aMesh = mesh.generateMesh();
        assertNotNull(aMesh);
    }

    @Test
    public void generateVertices(){

    }

    @Test
    public void generateSegments(){

    }

    @Test
    public void generateSegmentsColors(){

    }

    @Test
    public void containsVertix(){

    }

    @Test
    public void containsSegment(){

    }

    @Test
    public void generatePolygons(){

    }

    @Test
    public void generatePolygonsWithColors(){

    }

    @Test
    public void getPolygonsNeighbors(){

        System.out.println("Testing getPolygonsNeighbours");
        MeshADT generator = new GridBased();
        Mesh myMesh = generator.generateMesh();
        List<Polygon> p = myMesh.getPolygonsList();
        for(int i = 0; i<p.size(); i++){
            System.out.println("This is myPoly");
            System.out.println(i);
            double[][] myPoly = getCoordinates(p.get(i), myMesh);
            for(int poly : p.get(i).getNeighborIdxsList()){
                System.out.println(poly);
                double[][] coord = getCoordinates(p.get(poly), myMesh);
                double difx = coord[0][0] - myPoly[0][0];
                double dify =  coord[0][1] - myPoly[0][1];
                if((difx != 0 && difx != 20 && difx != -20)&&(dify != 0 && dify != 20  && dify != -20)){
                    System.out.println("not a  neighbor");
                    fail();
                }
                for(int j = 1; j<=3; j++) {
                    if(difx != (coord[j][0] - myPoly[j][0]) || (dify !=  (coord[j][1] - myPoly[j][1]))) {
                        System.out.println("not a  neighbor");
                        fail();
                    }
                }

            }
        }
        System.out.println("is a neighbour");
        assertTrue(true);
    }

    @Test
    public void getCentroids(){

    }

    @Test
    public void getCentroid(){

    }

    @Test
    public void make2Decimal(){

    }


    public double[][] getCoordinates(Polygon p, Mesh m){
        List<Integer> index_s = p.getSegmentIdxsList();
        double x1 = m.getVertices(m.getSegments(index_s.get(0)).getV2Idx()).getX();
        double y1 = m.getVertices(m.getSegments(index_s.get(0)).getV2Idx()).getY();
        double x2 = m.getVertices(m.getSegments(index_s.get(1)).getV1Idx()).getX();
        double y2 = m.getVertices(m.getSegments(index_s.get(1)).getV1Idx()).getY();
        double x3 = m.getVertices(m.getSegments(index_s.get(2)).getV1Idx()).getX();
        double y3 = m.getVertices(m.getSegments(index_s.get(2)).getV1Idx()).getY();
        double x4 = m.getVertices(m.getSegments(index_s.get(3)).getV2Idx()).getX();
        double y4 = m.getVertices(m.getSegments(index_s.get(3)).getV2Idx()).getY();
        System.out.println(x1 + " " + y1);
        System.out.println(x2 + " " + y2);
        System.out.println(x3 + " " + y3);
        System.out.println(x4 + " " + y4);
        System.out.println();

        return new double[][]{{x1,y1},{x2,y2},{x3,y3},{x4,y4}};
    }


}
