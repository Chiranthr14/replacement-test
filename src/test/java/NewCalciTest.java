import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class NewCalciTest {
    NewCalci c = new NewCalci();

    @Test public void testAdd() { assertEquals(5, c.add(2, 3)); }
    @Test public void testSubtract() { assertEquals(1, c.subtract(3, 2)); }
    @Test public void testMultiply() { assertEquals(6, c.multiply(2, 3)); }
    @Test public void testDivide() { assertEquals(2, c.divide(4, 2)); }
    @Test(expected = IllegalArgumentException.class)
    public void testDivideByZero() { c.divide(1, 0); }
}