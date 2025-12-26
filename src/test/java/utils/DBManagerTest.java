package utils;

import java.util.List;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import model.Dot;

public class DBManagerTest {

    private DBManager dbManager;

    @Before
    public void init() {
        dbManager = new DBManager();
    }

    @Test
    public void testAddPoint() {
        Dot dot = new Dot();
        dot.setX(1.5);
        dot.setY(2.0);
        dot.setR(3);
        dot.setResult(true);
        dot.setCurrentTime("12:00:00");

        boolean result = dbManager.addPoint(dot);
        Assert.assertTrue(result);
    }

    @Test
    public void testGetPoints() {
        List<Dot> points = dbManager.getPoints();
        Assert.assertNotNull(points);
        Assert.assertTrue(points.size() <= 50);
    }
}
