package ca.mcmaster.cas.se2aa4.a2.island.random;

import java.util.Random;

public class Randomness {
    Random rd;

    public Randomness(String seed) {
        if (seed.equals(""))
            rd = new Random();
        else {
            long s = Long.parseLong(seed);
            rd = new Random(s);
        }
    }

    public double randomDoubleMath() {
        return rd.nextDouble(0.0,1.0);
    }

    public boolean randomBoolean() {
        return rd.nextBoolean();
    }

    public int randomInt(int min, int max) {
        return (int)(randomDoubleMath() * (max - min)) + min;
    }
}
