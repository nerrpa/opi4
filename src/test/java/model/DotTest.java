package model;

import org.junit.Assert;
import org.junit.Test;

public class DotTest {

    @Test
    public void testDotProperties() {
        Dot dot = new Dot();
        dot.setX(1.5);
        dot.setY(2.0);
        dot.setR(3);
        dot.setResult(true);
        dot.setCurrentTime("12:00:00");

        Assert.assertEquals(Double.valueOf(1.5), dot.getX());
        Assert.assertEquals(Double.valueOf(2.0), dot.getY());
        Assert.assertEquals(Integer.valueOf(3), dot.getR());
        Assert.assertTrue(dot.isResult());
        Assert.assertEquals("12:00:00", dot.getCurrentTime());
    }
}
