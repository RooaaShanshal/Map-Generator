import ca.mcmaster.cas.se2aa4.a2.io.MeshFactory;
import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.visualizer.GraphicRenderer;
import ca.mcmaster.cas.se2aa4.a2.visualizer.MeshDump;
import ca.mcmaster.cas.se2aa4.a2.visualizer.SVGCanvas;
import org.apache.commons.cli.*;

import java.awt.*;
import java.io.IOException;
import java.io.PrintWriter;

public class Main {
    private static final Option DEBUG = new Option("X","debug",false,"Run the visualizer in debug mode");
    private static final Option IRREGULAR = new Option("i","irregular",true,"The mesh is irregular: y/n");
    private static void printHelp(Options options) {
        HelpFormatter formatter = new HelpFormatter();
        PrintWriter pw = new PrintWriter(System.out);
        pw.println("Visualize mesh");
        pw.println();
        formatter.printUsage(pw, 100, "java -jar visualizer.jar ../generator/file.mesh file.svg [options]");
        formatter.printOptions(pw, 100, options, 2, 5);
        pw.close();
    }
    public static void main(String[] args) throws IOException {
        // Extracting command line parameters
        CommandLineParser clp = new DefaultParser();
        Options options = new Options();
        options.addOption(DEBUG);
        options.addOption(IRREGULAR);

        try {
            CommandLine cl = clp.parse(options, args);
            String input = null;
            String output = null;
            try {
                input = cl.getArgList().get(0);
                output = cl.getArgList().get(1);
            } catch (Exception e) {
                printHelp(options);
                System.exit(-1);
            }
            // Getting width and height for the canvas
            System.out.println(input);
            Structs.Mesh aMesh = new MeshFactory().read(input);
            double max_x = Double.MIN_VALUE;
            double max_y = Double.MIN_VALUE;
            for (Structs.Vertex v: aMesh.getVerticesList()) {
                max_x = (Double.compare(max_x, v.getX()) < 0? v.getX(): max_x);
                max_y = (Double.compare(max_y, v.getY()) < 0? v.getY(): max_y);
            }
            // Creating the Canvas to draw the mesh
            //Graphics2D canvas = SVGCanvas.build((int) Math.ceil(max_x), (int) Math.ceil(max_y));
            Graphics2D canvas = SVGCanvas.build(500, 500);
            GraphicRenderer renderer = new GraphicRenderer();
            if (cl.hasOption(DEBUG.getLongOpt()) && cl.hasOption(IRREGULAR.getLongOpt())) {
                // Painting the mesh on the canvas
                renderer.render(aMesh, canvas, "-X", cl.getOptionValue(IRREGULAR.getLongOpt()));
            }
            else if (cl.hasOption(IRREGULAR.getLongOpt())){
                // Painting the mesh on the canvas
                renderer.render(aMesh, canvas, "", cl.getOptionValue(IRREGULAR.getLongOpt()));
            }
            else {
                printHelp(options);
            }
            // Storing the result in an SVG file
            SVGCanvas.write(canvas, output);
            // Dump the mesh to stdout
            MeshDump dumper = new MeshDump();
            dumper.dump(aMesh);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
