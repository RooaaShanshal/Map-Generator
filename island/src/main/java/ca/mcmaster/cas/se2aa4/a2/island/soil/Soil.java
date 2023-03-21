package ca.mcmaster.cas.se2aa4.a2.island.soil;

import ca.mcmaster.cas.se2aa4.a2.island.configuration.Configuration;

import java.util.Map;
import java.util.Objects;

public class Soil {
    private final String profile;
    private final double coefficient;

    public Soil(String profile) {
        this.profile = profile;
        this.coefficient = calcCoefficient();
    }
    Soil(Map<String, String> options) {
        this(options.getOrDefault(Configuration.SOIL, "mild"));
    }

    public double calcCoefficient() {
        if (Objects.equals(profile, "dry")) {
            return 0.75;
        } else if (Objects.equals(profile, "wet")) {
            return 0.25;
        } else if (Objects.equals(profile, "mild")) {
            return 0.5;
        }
        return 0.5;
    }

    public double calcSoilAbsorption(int distance) {
        return distance*coefficient;
    }
}
