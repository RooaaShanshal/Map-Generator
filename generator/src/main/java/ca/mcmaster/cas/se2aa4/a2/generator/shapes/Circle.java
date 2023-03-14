package ca.mcmaster.cas.se2aa4.a2.generator.shapes;

public class Circle {
    int land_radius_x;
    int land_radius_y;

    int lake_radius_x;
    int lake_radius_y;

    int height;

    int width;

    int center_x;

    int center_y;



    public Circle(int w, int h){
        this.width = w;
        this.height = h;
        land_radius_x = width/3;
        land_radius_y = height/3;
        lake_radius_x = land_radius_x/3;
        lake_radius_y = land_radius_y/3;
        center_x = width/2;
        center_y = height/2;
    }

    public String makeIsland(double x, double y) {
        if ((Math.pow(x-center_x,2)/Math.pow(lake_radius_x,2)+Math.pow(y-center_y,2)/Math.pow(lake_radius_y,2))<=1) {
            return 0 + "," + 0 + "," + 255 + "," + 255;
        }
        else if ((Math.pow(x-center_x,2)/Math.pow(land_radius_x,2)+Math.pow(y-center_y,2)/Math.pow(land_radius_y,2))<=1) {
            return 0 + "," + 200 + "," + 0 + "," + 255;
        }
        else
            return 0 + "," + 0 + "," + 100 + "," + 255;
    }
}
