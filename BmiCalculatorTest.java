import org.junit.Test;
import static org.junit.Assert.*;

public class BmiCalculatorTest {
    private final BmiCalculator c = new BmiCalculator();

    // ---- calculateBmi ----
    @Test(expected = IllegalArgumentException.class)
    public void tc01_weightBelowMin() { c.calculateBmi(19.9, 170.0); }

    @Test(expected = IllegalArgumentException.class)
    public void tc02_weightAboveMax() { c.calculateBmi(300.1, 170.0); }

    @Test(expected = IllegalArgumentException.class)
    public void tc03_heightBelowMin() { c.calculateBmi(60.0, 99.9); }

    @Test(expected = IllegalArgumentException.class)
    public void tc04_heightAboveMax() { c.calculateBmi(60.0, 250.1); }

    @Test
    public void tc05_weightMax() { assertEquals(103.8, c.calculateBmi(300.0, 170.0), 0.001); }

    @Test
    public void tc06_valid() { assertEquals(20.8, c.calculateBmi(60.0, 170.0), 0.001); }

    // ---- classify ----
    @Test
    public void tc07_18_4() { assertEquals(BmiCategory.UNDERWEIGHT, c.classify(18.4)); }

    @Test
    public void tc08_18_5() { assertEquals(BmiCategory.NORMAL, c.classify(18.5)); }

    @Test
    public void tc09_22_9() { assertEquals(BmiCategory.NORMAL, c.classify(22.9)); }

    @Test
    public void tc10_23_0() { assertEquals(BmiCategory.OVERWEIGHT, c.classify(23.0)); }

    @Test
    public void tc11_24_9() { assertEquals(BmiCategory.OVERWEIGHT, c.classify(24.9)); }

    @Test
    public void tc12_25_0() { assertEquals(BmiCategory.OBESE, c.classify(25.0)); }

    @Test
    public void tc13_endToEnd() {
        double bmi = c.calculateBmi(80.0, 170.0);
        assertEquals(27.7, bmi, 0.001);
        assertEquals(BmiCategory.OBESE, c.classify(bmi));
    }
}