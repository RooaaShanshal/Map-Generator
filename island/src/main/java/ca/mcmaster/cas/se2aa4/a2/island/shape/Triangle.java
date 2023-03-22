package ca.mcmaster.cas.se2aa4.a2.island.shape;

import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Type;

public class Triangle extends ShapeGen{
    double w, h, left, right, bottom, top, m1, m2, d1, d2;
    public Triangle(Map m){
        super(m);
        w = m.getMax_x();
        h = m.getMax_x();
        left = w /8;
        right = w - left;
        bottom = h /8;
        top = h - bottom;
        m1 = (top - bottom)/(w /2- left);
        d1 = top - m1 * w/2;
        m2 = (top - bottom)/(w /2- right);
        d2 = top - m2 * w/2;
    }

    public Type makeTypes(double x, double y) {
        if (x >= left && x <= right) {
            if(y >= bottom && y <= top) {
                if(y <= (m1 * x + d1) && y <= (m2 * x + d2)){
                    return Type.LAND;
                }
            }
        }
        return Type.OCEAN;
    }
}
