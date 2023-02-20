public interface MeshADT {

    void makeVertices();

    void makeSegments();

    int[] getNeighbours(int[] polySeg);

    void getSegments();

    void getVertices();

    int getMaxX();

    int getMaxY();

    int getMinX();

    int getMinY();

    int[] findCentroid();

    int getAlpha();

    int setAlpha();

    int getThickness();

    int setThickness();

    void setDebug();

    boolean isDebug();


}
