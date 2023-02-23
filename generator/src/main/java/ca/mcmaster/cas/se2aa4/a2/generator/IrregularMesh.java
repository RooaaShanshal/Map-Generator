package ca.mcmaster.cas.se2aa4.a2.generator;

import ca.mcmaster.cas.se2aa4.a2.io.Structs.*;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Random;

public class IrregularMesh {
    int height = 500;
    int width = 500;
    public ArrayList<Vertex> generate(){
        Random bag = new Random();
        ArrayList<Vertex> vertices = new ArrayList<>();
        int i = 0;
        double x,y;
        while(i <= 25){
            x = bag.nextDouble(width);
            y = bag.nextDouble(height);
            Vertex vertex = Vertex.newBuilder().setX(x).setY(y).build();
            if(contains(vertex, vertices) == -1){
                vertices.add(vertex);
                i++;
            }
        }
        return vertices;
    }

    public int contains(Vertex vertex, ArrayList<Vertex> vertices){
        int i = 0;
        for(Vertex v : vertices){
            if(vertex.getY() == v.getY() && vertex.getX() == v.getX())
                return i;
            i++;
        }
        return -1;
    }
}
