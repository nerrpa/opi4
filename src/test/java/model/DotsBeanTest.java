package model;

import java.io.IOException;
import java.util.ArrayList;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class DotsBeanTest {

    private DotsBean dotsBean;

    @Before
    public void init() {
        dotsBean = new DotsBean();
        // Подменяем DBManager, чтобы тесты не падали на БД
        dotsBean.setDotsList(new ArrayList<>());
    }

    @Test
    public void testAddPointLogic() throws IOException {
        Dot dot = new Dot();
        dot.setX(1.0);
        dot.setY(1.0);
        dot.setR(2);
        dotsBean.setDotForExecution(dot);

        dotsBean.addPoint();

        Assert.assertEquals(1, dotsBean.getDotsList().size());
        Dot savedDot = dotsBean.getDotsList().get(0);
        Assert.assertEquals(Double.valueOf(1.0), savedDot.getX());
        Assert.assertEquals(Double.valueOf(1.0), savedDot.getY());
        Assert.assertEquals(Integer.valueOf(2), savedDot.getR());
    }

    @Test
    public void testAddDotFromSvgLogic() throws IOException {
        Dot dot = new Dot();
        dot.setX(0.5);
        dot.setY(0.5);
        dot.setR(1);
        dotsBean.setDotFromSVG(dot);

        dotsBean.addDotFromSvg();

        Assert.assertEquals(1, dotsBean.getDotsList().size());
    }
}
