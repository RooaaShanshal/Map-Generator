package ca.mcmaster.cas.se2aa4.a2.island.random;

import java.util.Random;

public class Randomness {
    Random rd = new Random();

    public Randomness(String seed) {
        if (!seed.isEmpty())
            rd.setSeed(Long.parseLong(seed));
    }

    public Random getRd() {
        return rd;
    }
}
