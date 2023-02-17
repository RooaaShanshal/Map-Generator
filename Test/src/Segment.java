import java.awt.*;
import java.util.Random;

public class Segment {
    Vertex v1;
    Vertex v2;
    Color c;
    Random r = new Random();

    public Segment(Vertex v1, Vertex v2){
        this.v1 = v1;
        this.v2 = v2;
        c = new Color(getRed(), getGreen(), getBlue());
    }

    public int getRed(){
        return (v1.c.getRed()+ v2.c.getRed())/2;
    }

    public int getBlue(){
        return (v1.c.getBlue()+ v2.c.getBlue())/2;
    }

    public int getGreen(){
        return (v1.c.getGreen()+ v2.c.getGreen())/2;
    }

    public Vertex getV1(){
        return v1;
    }

    public Vertex getV2(){
        return v2;
    }

}
