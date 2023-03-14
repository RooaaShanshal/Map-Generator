package ca.mcmaster.cas.se2aa4.a2.generator.shapes;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;

import java.util.List;

public class Circle {
    int r = 350;

    int height = 1080;

    int width = 1920;

    int center_x = width/2;

    int center_y = height/2;

    public String makeIsland(double x, double y) {
        if ((Math.pow(x-center_x,2)+Math.pow(y-center_y,2))<=Math.pow(r,2)) {
            return 0 + "," + 200 + "," + 0 + "," + 255;
        }
        else
            return 0 + "," + 0 + "," + 200 + "," + 255;
    }
}
