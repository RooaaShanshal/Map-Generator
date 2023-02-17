import java.awt.*;
import java.util.Random;

public class Vertex {
    double x, y;
    Color c;
    Random r = new Random();

    public Vertex(double x, double y){
        this.x = x;
        this.y = y;
        c = new Color(r.nextInt(255), r.nextInt(255), r.nextInt(255), 255);
    }

    public double getX(){
        return x;
    }

    public double getY(){
        return y;
    }
}
