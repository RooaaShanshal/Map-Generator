package ca.mcmaster.cas.se2aa4.a2.island.shape;

import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Type;

public class Plus extends ShapeGen{
    double center_x, center_y, a1, a2, b1, b2;
    public Plus(Map m){
        super(m);
        center_x = m.getMax_x()/2;
        center_y = m.getMax_y()/2;
        a1 = 2 * m.getMax_x()/5;
        a2 = m.getMax_x()/8;
        b1 = m.getMax_y()/8;
        b2 = 2 * m.getMax_y()/5;
    }

    public Type makeTypes(double x, double y) {
        if ((Math.pow(x-center_x,2)/Math.pow(a1,2)+Math.pow(y-center_y,2)/Math.pow(b1,2))<=1) {
            return Type.LAND;
        }
        else if((Math.pow(x-center_x,2)/Math.pow(a2,2)+Math.pow(y-center_y,2)/Math.pow(b2,2))<=1){
            return Type.LAND;
        }
        return Type.OCEAN;
    }
}
