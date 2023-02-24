import ca.mcmaster.cas.se2aa4.a2.generator.*;
import ca.mcmaster.cas.se2aa4.a2.generator.MeshADT;
import ca.mcmaster.cas.se2aa4.a2.io.MeshFactory;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Mesh;
import org.apache.commons.cli.*;

import java.io.IOException;
import java.io.PrintWriter;

public class Main {
    private static final Option GRID = new Option("g","grid",false,"Grid mesh");
    private static final Option IRREGULAR = new Option("i","irregular",false,"Irregular mesh");
    private static final Option NUM_POLYGONS = new Option("p","num_of_polygons",true,"Number of polygons");
    private static final Option RELAXATION = new Option("r","relaxation",true,"Relaxation level");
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
//    public static void main(String[] args) throws IOException {
//        CommandLineParser clp = new DefaultParser();
//        Options options = new Options();
//        options.addOption(GRID);
//        options.addOption(IRREGULAR);
//        options.addOption(NUM_POLYGONS);
//        options.addOption(RELAXATION);
//        options.addOption(HELP);
//
//        try {
//            CommandLine cl = clp.parse(options, args);
//            String file_name = null;
//            try {
//                file_name = cl.getArgList().get(0);
//            } catch (Exception e) {
//                printHelp(options);
//                System.exit(-1);
//            }
//            if (cl.hasOption(GRID.getLongOpt())) {
//                System.out.println("It reached grid!");
//                MeshADT generator = new GridGen();
//                Mesh myMesh = generator.generateMesh();
//                MeshFactory factory = new MeshFactory();
//                factory.write(myMesh, file_name);
//            }
//            else if (cl.hasOption(IRREGULAR.getLongOpt())) {
//                System.out.println("It reached irregular!");
//                if (cl.hasOption(NUM_POLYGONS.getLongOpt()) && cl.hasOption(RELAXATION.getLongOpt())) {
//                    System.out.println("It reached irregular with both arguments!");
//                    String num_poly = cl.getOptionValue(NUM_POLYGONS.getLongOpt());
//                    System.out.println("Num of polygons: "+num_poly);
//                    String relax = cl.getOptionValue(RELAXATION.getLongOpt());
//                    System.out.println("Relaxation level "+relax);
//                    MeshADT convert = new IrregularGen();
//                    Mesh myMesh = convert.generateMesh();
//                    MeshFactory factory = new MeshFactory();
//                    factory.write(myMesh, file_name);
//                }
//                else if (cl.hasOption(NUM_POLYGONS.getLongOpt())) {
//                    System.out.println("It reached irregular with num_poly argument!");
//                    int num_poly = Integer.parseInt(cl.getOptionValue(NUM_POLYGONS.getLongOpt()));
//                    System.out.println("Num of polygons: "+num_poly);
//                    MeshADT convert = new IrregularGen(num_poly);
//                    Mesh myMesh = convert.generateMesh();
//                    MeshFactory factory = new MeshFactory();
//                    factory.write(myMesh, file_name);
//                }
//                else if (cl.hasOption(RELAXATION.getLongOpt())) {
//                    System.out.println("It reached irregular with relax argument!");
//                    String relax = cl.getOptionValue(RELAXATION.getLongOpt());
//                    System.out.println("Relaxation level "+relax);
//                    MeshADT convert = new Relaxation();
//                    Mesh myMesh = convert.generateMesh();
//                    MeshFactory factory = new MeshFactory();
//                    factory.write(myMesh, file_name);
//                }
//                else {
//                    System.out.println("It reached irregular with no arguments!");
//                    MeshADT convert = new IrregularGen();
//                    Mesh myMesh = convert.generateMesh();
//                    MeshFactory factory = new MeshFactory();
//                    factory.write(myMesh, file_name);
//                }
//
//            }
//            else if (cl.hasOption(HELP.getLongOpt())){
//                printHelp(options);
//            }
//            else {
//                printHelp(options);
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }

    public static void main(String[] args){
        IrregularMesh i = new IrregularMesh();
        i.delaunay();
    }
}
