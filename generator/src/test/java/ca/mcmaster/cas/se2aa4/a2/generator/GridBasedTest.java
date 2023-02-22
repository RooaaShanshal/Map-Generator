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
    public void testPolygon(){
        MeshADT mesh = new GridBased();
        Structs.Mesh aMesh = mesh.generateMesh();
        for(Polygon p : aMesh.getPolygonsList()){
            double[][] coordinates = getCoordinates(p, aMesh);
            double x1 = coordinates[0][0];
            double y1 = coordinates[0][1];
            double x2 = coordinates[1][0];
            double y2 = coordinates[1][1];
            double x3 = coordinates[2][0];
            double y3 = coordinates[2][1];
            double x4 = coordinates[3][0];
            double y4 = coordinates[3][1];
            if(x1-x2 != 0 || y1-y2 != 20)
                fail();
            if(x3-x2 != 20 || y3-y2 != 0)
                fail();
            if(x4-x3!=0 || y4-y3 != 20)
                fail();
        }
    }

    @Test
    public void generateSegments(){

    }

    @Test
    public void generateSegmentsColors(){

    }



    public boolean getPolygonsNeighbors(){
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
                    return false;
                }
                for(int j = 1; j<=3; j++) {
                    if(difx != (coord[j][0] - myPoly[j][0]) || (dify !=  (coord[j][1] - myPoly[j][1]))) {
                        System.out.println("not a  neighbor");
                        return false;
                    }
                }

            }
        }
        System.out.println("is a neighbour");
        return true;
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
