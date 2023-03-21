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
            return 0.5;
        } else if (Objects.equals(profile, "wet")) {
            return 1.0;
        } else if (Objects.equals(profile, "mild")) {
            return 1.5;
        }
        return 1.0;
    }
}
