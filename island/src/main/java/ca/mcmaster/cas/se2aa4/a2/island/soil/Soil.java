package ca.mcmaster.cas.se2aa4.a2.island.soil;

import ca.mcmaster.cas.se2aa4.a2.island.configuration.Configuration;

import java.util.Map;
import java.util.Objects;

public class Soil {
    private final String profile;
    private final double coefficient;

    public Soil() {
        profile = "dry";
        coefficient = 0.5;
    }
    public double calcSoilAbsorption(int distance) {
        return distance*coefficient;
    }
}
