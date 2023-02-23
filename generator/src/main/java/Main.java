import ca.mcmaster.cas.se2aa4.a2.generator.DotGen;
import ca.mcmaster.cas.se2aa4.a2.generator.GridBased;
import ca.mcmaster.cas.se2aa4.a2.generator.IrregularMesh;
import ca.mcmaster.cas.se2aa4.a2.generator.MeshADT;
import ca.mcmaster.cas.se2aa4.a2.io.MeshFactory;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Mesh;
import org.apache.commons.cli.*;
import org.locationtech.jts.triangulate.VoronoiDiagramBuilder;

import java.io.IOException;
import java.io.PrintWriter;

public class Main {
    private static final Option GRID = new Option("g","grid",false,"Grid mesh");
    private static final Option IRREGULAR = new Option("i","irregular",false,"Irregular mesh");
    private static final Option NUM_POLYGONS = new Option("p","num_of_polygons",false,"Number of polygons");
    private static final Option RELAXATION = new Option("r","relaxation",false,"Relaxation level");
    private static final Option HELP = new Option("h","help",false,"Help");
    private static void printHelp(Options options) {
        HelpFormatter formatter = new HelpFormatter();
        PrintWriter pw = new PrintWriter(System.out);
        pw.println("Generate mesh");
        pw.println();
        formatter.printUsage(pw, 100, "java -jar generator.jar file.mesh [options]");
        formatter.printOptions(pw, 100, options, 2, 5);
        pw.close();
    }
    public static void main(String[] args) throws IOException {
        CommandLineParser clp = new DefaultParser();
        Options options = new Options();
        options.addOption(GRID);
        options.addOption(IRREGULAR);
        options.addOption(NUM_POLYGONS);
        options.addOption(RELAXATION);
        options.addOption(HELP);
        try {
            CommandLine cl = clp.parse(options, args);
            if (cl.hasOption(GRID)) {
                MeshADT generator = new GridBased();
                Mesh myMesh = generator.generateMesh();
                MeshFactory factory = new MeshFactory();
                factory.write(myMesh, args[0]);
            }
            if (cl.hasOption(IRREGULAR)) {
                if (cl.hasOption(NUM_POLYGONS) && cl.hasOption(RELAXATION)) {
                    String num_poly = cl.getOptionValue(NUM_POLYGONS.getLongOpt());
                    String relax = cl.getOptionValue(RELAXATION.getLongOpt());
                    IrregularMesh generator = new IrregularMesh(Integer.parseInt(num_poly));
                    //Mesh myMesh = generator.generate();
                    // MeshFactory factory = new MeshFactory();
                    //factory.write(myMesh, args[0]);
                }
                else if (cl.hasOption(NUM_POLYGONS)) {
                    String num_poly = cl.getOptionValue(NUM_POLYGONS.getLongOpt());
                    IrregularMesh generator = new IrregularMesh(Integer.parseInt(num_poly));
                    //Mesh myMesh = generator.generate();
                    // MeshFactory factory = new MeshFactory();
                    //factory.write(myMesh, args[0]);
                }
                else if (cl.hasOption(RELAXATION)) {
                    String relax = cl.getOptionValue(RELAXATION.getLongOpt());
                    IrregularMesh generator = new IrregularMesh(Integer.parseInt(args[1]));
                    //Mesh myMesh = generator.generate();
                    // MeshFactory factory = new MeshFactory();
                    //factory.write(myMesh, args[0]);
                }
                else {
                    IrregularMesh generator = new IrregularMesh(Integer.parseInt(args[1]));
                    //Mesh myMesh = generator.generate();
                    // MeshFactory factory = new MeshFactory();
                    //factory.write(myMesh, args[0]);
                }
            }
            else if (cl.hasOption(HELP)){
                printHelp(options);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
