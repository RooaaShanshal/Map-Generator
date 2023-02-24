package ca.mcmaster.cas.se2aa4.a2.generator;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Polygon;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Segment;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Vertex;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Mesh;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.Property;

import java.text.DecimalFormat;


import java.awt.*;
import java.util.List;

public interface MeshADT {
    DecimalFormat two_decimal = new DecimalFormat("0.00");
    Mesh generateMesh();
    void generateVerticesColors();
    void generateSegmentsColors();
    void generatePolygonsWithColors();
    Color extractColor(List<Property> properties);
    int contains(Vertex vertex);
    int contains(Segment segment);
    int contains(Polygon polygon);
    double make2Decimal(double variable);
    void printSegments();
}
