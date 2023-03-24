//package ca.mcmaster.cas.se2aa4.a2.island.soil;
//
//import ca.mcmaster.cas.se2aa4.a2.io.Structs;
//import ca.mcmaster.cas.se2aa4.a2.island.configuration.Configuration;
//import ca.mcmaster.cas.se2aa4.a2.island.map.Map;
//import ca.mcmaster.cas.se2aa4.a2.island.map.Tile;
//import ca.mcmaster.cas.se2aa4.a2.island.map.Type;
//
//import java.util.HashMap;
//import java.util.Objects;
//
//public class Soil {
//    private final String profile;
//    private final double coefficient;
//    Map map;
//
//    public Soil(Map m, String profile) {
//        this.profile = profile;
//        coefficient = setCoefficient();
//        map = m;
//    }
//
//    public void calcHumidity() {
//        for (Tile land: map.getLands()) {
//            double distanceLake = getDistanceLake(land);
//            double distanceRiver = getDistanceRiver(land);
//            double absorption = calcSoilAbsorption(distanceLake)+calcSoilAbsorption(distanceRiver)+calcSoilAbsorptionAquifers(land);
//            land.setHumidity(absorption);
//        }
//    }
//    public double setCoefficient() {
//        if (profile.equals("dry"))
//            return 0.25;
//        else if (profile.equals("wet"))
//            return 0.75;
//        else
//            return 0.5;
//    }
//    public double calcSoilAbsorption(double distance) {
//        return distance*coefficient;
//    }
//    public double calcSoilAbsorptionAquifers(Tile t) {
//        if (t.getType().equals(Type.AQUIFER))
//            return t.getHumidity()*coefficient;
//        else {
//            double distance = getDistanceAquifer(t);
//            return calcSoilAbsorption(distance);
//        }
//    }
//    public double getDistanceLake(Tile t){
//        double d;
//        double min = 0;
//        for (Tile lake : map.getLakes()) {
//            d = distance(t, lake);
//            if (min == 0 || d < min) {
//                min = d;
//            }
//        }
//        return min;
//    }
//    public double getDistanceAquifer(Tile t){
//        double d;
//        double min = 0;
//        for (Tile aquifer : map.getAquifers()) {
//            d = distance(t, aquifer);
//            if (min == 0 || d < min) {
//                min = d;
//            }
//        }
//        return min;
//    }
//    public double getDistanceRiver(Tile t){
//        double d;
//        double min = 0;
//        for (Structs.Vertex river : map.getRivers()) {
//            d = distanceRiver(t, river);
//            if (min == 0 || d < min) {
//                min = d;
//            }
//        }
//        return min;
//    }
//    public double distance(Tile t1, Tile t2){
//        double x = t1.getX();
//        double y = t1.getY();
//        double x1 = t2.getX();
//        double y1 = t2.getY();
//        return Math.sqrt(Math.pow((y1 - y), 2) + Math.pow((x1 - x), 2));
//    }
//    public double distanceRiver(Tile t1, Structs.Vertex v1){
//        double x = t1.getX();
//        double y = t1.getY();
//        double x1 = v1.getX();
//        double y1 = v1.getY();
//        return Math.sqrt(Math.pow((y1 - y), 2) + Math.pow((x1 - x), 2));
//    }
//}
