package ca.mcmaster.cas.se2aa4.a2.island.configuration;

import org.apache.commons.cli.*;

import java.util.HashMap;
import java.util.Map;

public class Configuration {

    public static final String OUTPUT = "o";
    public static final String INPUT = "i";
    public static final String LAKE = "l";
    public static final String ALTITUDE = "a";
    public static final String HELP = "help";
    public static final String SHAPE = "s";
    public static final String BIOMES = "b";
    public static final String SOIL = "h";
    public static final String RIVER = "r";
    public static final String AQUIFER = "aq";
    public static final String SEED = "seed";


    private CommandLine cli;
    public Configuration(String[] args) {
        try {
            this.cli = parser().parse(options(), args);
            if (cli.hasOption(HELP)) {
                help();
            }
        } catch (ParseException pe) {
            throw new IllegalArgumentException(pe);
        }
    }

    private void help() {
        HelpFormatter formatter = new HelpFormatter();
        formatter.printHelp("java -jar island.jar", options());
        System.exit(0);
    }

    private CommandLineParser parser() {
        return new DefaultParser();
    }

    public String input() {
        return this.cli.getOptionValue(INPUT);
    }
    public String shape() {
        return this.cli.getOptionValue(SHAPE);
    }
    public String altitude() {
        return this.cli.getOptionValue(ALTITUDE);
    }
    public String lake(){
        return this.cli.getOptionValue(LAKE);
    }

    public int river(){ return Integer.parseInt(this.cli.getOptionValue(RIVER));}

    public int aquifer(){
        try {
            return Integer.parseInt(this.cli.getOptionValue(AQUIFER));
        }catch (Exception e){
            return 0;
        }
    }

    public String output() {
        return this.cli.getOptionValue(OUTPUT, "output.mesh");
    }


    private Options options() {
        Options options = new Options();
        options.addOption(new Option(INPUT, true, "Input file (MESH)"));
        options.addOption(new Option(OUTPUT, true, "Output file (MESH)"));
        options.addOption(new Option(SHAPE, true, "Island shape"));
        options.addOption(new Option(BIOMES, true,"Whittaker diagram"));
        options.addOption(new Option(SOIL, true, "Soil composition"));
        options.addOption(new Option(HELP, false, "print help message"));
        options.addOption(new Option(ALTITUDE, true, "Elevation type island"));
        options.addOption(new Option(LAKE, true, "Maximum number of lakes"));
        options.addOption(new Option(RIVER, true, "Number of rivers"));
        options.addOption(new Option(AQUIFER, true, "number of aquifers"));
        options.addOption(new Option(SEED,true,"Seed to regenerate island"));
        return options;
    }

    public HashMap<String, String> export() {
        HashMap<String, String> result = new HashMap<>();
        for(Option o: cli.getOptions()){
            result.put(o.getOpt(), o.getValue(""));
        }
        return result;
    }
    public String export(String key) {
        return cli.getOptionValue(key);
    }
}
