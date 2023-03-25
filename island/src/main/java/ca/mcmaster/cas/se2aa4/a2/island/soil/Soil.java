package ca.mcmaster.cas.se2aa4.a2.island.soil;

import ca.mcmaster.cas.se2aa4.a2.io.Structs;
import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;

import java.util.ArrayList;
import java.util.List;

public class Soil {
    private final String profile;
    private final double coefficient;
    Map map;
    List<Structs.Vertex> vertices;

    public Soil(Map m, String profile) {
        this.profile = profile;
        coefficient = setCoefficient();
        map = m;
        vertices = m.getM().getVerticesList();
    }

    public void calcHumidity() {
        for (Tile land: map.getLands()) {
            double absorption = 0;
            absorption += getAbsorptionLake(land);
            absorption += getAbsorptionRiver(land);
            absorption += getAbsorptionAquifer(land);
            land.setHumidity(absorption);
        }
    }
    public double setCoefficient() {
        if (profile.equals("dry"))
            return 0.025;
        else if (profile.equals("wet"))
            return 0.075;
        else
            return 0.05;
    }
    public double calcSoilAbsorption(double distance, double volume) {
        System.out.println("Distance: "+distance);
        System.out.println("Volume: "+volume);
        if (distance == 0)
            return volume*coefficient;
        return (distance+volume)*coefficient;
    }
    public double getAbsorptionLake(Tile t){
        if (map.getLakes().isEmpty())
            return 0;
        double d;
        double min = 0;
        double absorption = 0;
        for (Tile lake : map.getLakes()) {
            d = distance(t, lake);
            if (min == 0 || d < min) {
                min = d;
                absorption += calcSoilAbsorption(d,lake.getVolume());
            }
        }
        return absorption;
    }
    public double getAbsorptionAquifer(Tile t){
        if (map.getAquifers().isEmpty())
            return 0;
        double d;
        double min = 0;
        double absorption = 0;
        for (Tile aquifer : map.getAquifers()) {
            d = distance(t, aquifer);
            if (min == 0 || d < min) {
                min = d;
                absorption += calcSoilAbsorption(d,aquifer.getVolume());
            }
        }
        return absorption;
    }
    public double getAbsorptionRiver(Tile t){
        if (map.getRivers().isEmpty())
            return 0;
        double d;
        double min = 0;
        double absorption = 0;
        for (ArrayList<Structs.Segment> rivers : map.getRivers()) {
            for(Structs.Segment river : rivers) {
                d = distanceRiver(t, river);
                if (min == 0 || d < min) {
                    min = d;
                    absorption += calcSoilAbsorption(d, t.getVolume());
                }
            }
        }
        return absorption;
    }
    public double distance(Tile t1, Tile t2){
        double x = t1.getX();
        double y = t1.getY();
        double x1 = t2.getX();
        double y1 = t2.getY();
        return Math.sqrt(Math.pow((y1 - y), 2) + Math.pow((x1 - x), 2));
    }
    public double distanceRiver(Tile t1, Structs.Segment s1){
        double x = t1.getX();
        double y = t1.getY();
        double x1 = vertices.get(s1.getV1Idx()).getX();
        double y1 = vertices.get(s1.getV1Idx()).getY();
        double x2 = vertices.get(s1.getV2Idx()).getX();
        double y2 = vertices.get(s1.getV2Idx()).getY();
        double div1 = Math.abs((x2-x1)*(y1-y)-(x1-x)*(y2-y1));
        double div2 = Math.sqrt(Math.pow((y2-y1), 2) + Math.pow((x2-x1), 2));
        return div1/div2;
    }
}
