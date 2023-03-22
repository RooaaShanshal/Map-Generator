package ca.mcmaster.cas.se2aa4.a2.island.shape;

import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Type;

public class Rectangle extends ShapeGen{
    double width, height,left_boundary, right_boundary, bottom_boundary, top_boundary;
    public Rectangle(Map m){
        super(m);
        width = m.getMax_x();
        height = m.getMax_x();
        left_boundary = width/8;
        right_boundary = width - left_boundary;
        bottom_boundary = height/8;
        top_boundary = height - bottom_boundary;
    }

    public Type makeTypes(double x, double y) {
        if (x >= left_boundary && x <= right_boundary) {
            if(y >= bottom_boundary && y <= top_boundary) {
                return Type.LAND;
            }
        }
        return Type.OCEAN;
    }
}
