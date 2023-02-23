package ca.mcmaster.cas.se2aa4.a2.generator;
import org.locationtech.jts.geom.*;
public class centroid {

    public Point centroid(Polygon p){
        Point pt = p.getCentroid();
        return pt;
    }
}
