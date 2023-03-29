import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Random;

public class TestRandomness {

    static Random rd1 = new Random();
    static Random rd2 = new Random();
    static Random rd3 = new Random();
    @BeforeAll
    public static void testing(){
        rd1.setSeed(25);
        rd2.setSeed(35);
        rd3.setSeed(25);
    }

    @Test
    public void testEquals() {
        int val1 = rd1.nextInt(0,100);
        int val3 = rd3.nextInt(0,100);
        if (val1 != val3)
            assert false;
        assert true;
    }

    @Test
    public void testNotEquals() {
        int val1 = rd1.nextInt(0,100);
        int val2 = rd2.nextInt(0,100);
        if (val1 == val2)
            assert false;
        assert true;
    }
}
