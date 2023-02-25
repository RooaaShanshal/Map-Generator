package ca.mcmaster.cas.se2aa4.a2.generator;

import ca.mcmaster.cas.se2aa4.a2.io.Structs.Polygon;
import ca.mcmaster.cas.se2aa4.a2.io.Structs.*;

import java.awt.*;
import java.text.DecimalFormat;
import java.util.List;

public interface Generate {
    Mesh generateMesh();
    void generateVerticesColors();
    void generateSegmentsColors();
    void generatePolygonsWithColors();

}
