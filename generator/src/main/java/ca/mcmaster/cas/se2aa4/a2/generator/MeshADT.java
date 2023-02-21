package ca.mcmaster.cas.se2aa4.a2.generator;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Polygon;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Segment;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Vertex;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Mesh;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Property;
import java.math.RoundingMode;
import java.text.DecimalFormat;


import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public interface MeshADT {
    DecimalFormat two_decimal = new DecimalFormat("0.00");
    int width = 500;
    int height = 500;
    int square_size = 20;
    Mesh generateMesh();
    void generateVertices();
    void generateSegments();
    void generateSegmentsColors();
    Color extractColor(List<Property> properties);
    void generatePolygons();
    void getPolygonsNeighbors();
    void getCentroid(Polygon p);
}
