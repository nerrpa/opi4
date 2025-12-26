package beans;
public interface PointsMBean {
    int getTotalPoints();
    int getPointsOutOfArea();
    void addPoint(double x, double y, boolean isInsideArea, boolean isOutsidePlot);
}


