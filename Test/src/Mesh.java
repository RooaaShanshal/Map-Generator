import java.util.ArrayList;

public class Mesh {
    int width, length;
    Vertex[] vertices;
    final int square_size = 20;
    ArrayList<Segment> segments = new ArrayList<>();

    public Mesh(int w, int l){
        width = w;
        length = l;
        vertices = new Vertex[w*l/square_size];
    }

    public void makeVertices(){
        int index=0;
        for(int i = 0; i<width; i+= square_size){
            for(int j = 0; j<length; j+=square_size){
                vertices[index] = new Vertex(i, j);
                index++;
            }
        }
    }

    public void makeSegments(){

        segments.add(new Segment(vertices[0], vertices[1]));
    }

}
