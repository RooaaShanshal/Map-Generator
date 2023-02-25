package ca.mcmaster.cas.se2aa4.a2.generator;

import ca.mcmaster.cas.se2aa4.a2.io.Structs.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class IrregularGenTest extends MeshGenTest{

    int num = 5;
    IrregularGen i = new IrregularGen(num);
    Mesh m = i.generateMesh();

    @Test
    void mainTest(){
        assertTrue(m.getPolygonsList().size()==num);
    }

    @Test
    void testNeighbour(){
        printTriangle(i.triangles, m);
        printN(m.getPolygonsList());
    }

}
