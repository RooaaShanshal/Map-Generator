import ca.mcmaster.cas.se2aa4.a2.generator.*;
import ca.mcmaster.cas.se2aa4.a2.io.MeshFactory;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Mesh;
import org.locationtech.jts.triangulate.VoronoiDiagramBuilder;

import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {
        MeshADT convert = new IrregularGen();
        Mesh myMesh = convert.generateMesh();
//        MeshADT generator = new GridBased();
//        Mesh myMesh = generator.generateMesh();
        MeshFactory factory = new MeshFactory();
//        IrregularMesh ireg = new IrregularMesh();
//        ireg.getVoronoi();
        factory.write(myMesh, args[0]);
    }
}
