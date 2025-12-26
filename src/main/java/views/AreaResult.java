package views;

import model.Dot;

public class AreaResult {

    public static boolean isItInArea(Dot dot){
        if (dot == null) return false;
        return isItInArea(dot.getX(), dot.getY(), dot.getR());
    }

    public static boolean isItInArea(double x, double y, double r){
        if (r <= 0) return false;
        return inFirstQuad(x, y, r) ||
               inSecondQuad(x, y, r) ||
               inThirdQuad(x, y, r) ||
               inFourthQuad(x, y, r);
    }

    private static boolean inFirstQuad(double x, double y, double r){
        return x >= 0 && y >= 0 && x <= r && y <= r;
    }

    private static boolean inSecondQuad(double x, double y, double r){
        return x <= 0 && y >= 0 && x >= -r/2 && y <= r;
    }

    private static boolean inThirdQuad(double x, double y, double r){
        return x <= 0 && y <= 0 && x >= -r/2 && y >= -r/2 && y >= -x - r/2;
    }

    private static boolean inFourthQuad(double x, double y, double r){
        return x >= 0 && y <= 0 && x*x + y*y <= r*r / 4;
    }
}
