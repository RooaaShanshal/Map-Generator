package ca.mcmaster.cas.se2aa4.a2.island.biome.whittaker;

import java.io.*;
import java.util.ArrayList;

public class Read {
    String path;
    public Read(String path) {
        this.path = path;
    }

    public double[] readData(int column) throws FileNotFoundException {
        try {
            String[] dataLine;
            String line;
            ArrayList<String> dataList = new ArrayList<>();

            FileReader reader = new FileReader(path);
            BufferedReader buffer = new BufferedReader(reader);

            while ((line = buffer.readLine()) != null) {
                dataLine = line.split(" ");
                dataList.add(dataLine[column]);
            }
            buffer.close();
            double[] data = new double[dataList.size()];
            for (int i = 0; i < dataList.size(); i++) {
                data[i] = Double.parseDouble(dataList.get(i));
            }
            return data;
        } catch (Exception e) {
            throw new FileNotFoundException("Something went wrong...");
        }
    }
}
