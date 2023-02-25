package ca.mcmaster.cas.se2aa4.a2.generator;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;

import java.awt.*;
import java.text.DecimalFormat;
import java.util.List;

public interface Properties {
    DecimalFormat two_decimal = new DecimalFormat("0.00");
    Color extractColor(List<Structs.Property> properties);
    int contains(Structs.Vertex vertex);
    int contains(Structs.Segment segment);
    int contains(Structs.Polygon polygon);
    double make2Decimal(double variable);
}
