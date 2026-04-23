package rahul;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class AppTest {

    /**
     * Rigorous Test :-)
     */
    App c = new App();

    @Test
    public void itShouldAdd() {
        int exp = c.add(1, 2);
        assertEquals(3, exp);
    }
    @Test
    public void itShouldSub() {
        int exp = c.sub(9, 2);
        assertEquals(7, exp);
    }
    @Test
    public void itShouldMultiply() {
        int exp = c.multiply(4, 2);
        assertEquals(8, exp);
    }
    @Test
    public void itShouldDivide() {
        int exp = c.div(4, 2);
        assertEquals(2, exp);
    }
    // @Test
    // public void itShouldThrowError() {
    //     assertThrows(ArithmeticException.class, c.div(1, 0));
    //     // assertThrows(exp,ArithmeticException.class);
    // }
}
