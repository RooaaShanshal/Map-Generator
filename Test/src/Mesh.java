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
        int index = 0;
        int horizontal_points = width/square_size, vertical_points = length/square_size;
        for(int i=0; i<=horizontal_points; i++) {
            if(i != horizontal_points) {
                for (int j = 0; j < vertical_points; j++) {
                    segments.add(new Segment(vertices[index], vertices[index + 1]));
                    segments.add(new Segment(vertices[index], vertices[index + vertical_points + 1]));
                    index++;
                }
                segments.add(new Segment(vertices[index], vertices[index + 1 + vertical_points]));
                index++;
            }
            else{
                for(int j=0; j<vertical_points; j++){  //this line used to say i<vertical points, changed to j
                    segments.add(new Segment(vertices[index], vertices[index + 1]));
                }
            }
        }
    }
}

