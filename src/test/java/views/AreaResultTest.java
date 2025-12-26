package views;

import org.junit.Assert;
import org.junit.Test;

import model.Dot;

public class AreaResultTest {

    @Test
    public void testIsItInArea() {
        Dot dot = new Dot();
        dot.setX(0.0);
        dot.setY(0.0);
        dot.setR(1);

        boolean result = AreaResult.isItInArea(dot);
        Assert.assertTrue(result); 
    }
}
