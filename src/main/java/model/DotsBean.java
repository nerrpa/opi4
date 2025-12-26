package model;

import beans.MBeanRegister;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.component.UIComponent;
import jakarta.faces.event.ActionEvent;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import utils.DBManager;
import views.AreaResult;
import views.ErrorPage;

import java.io.IOException;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@SessionScoped
@Named("dotsBean")
public class DotsBean implements Serializable {

    private static final double X_MIN = -5.0;
    private static final double X_MAX =  3.0;
    private static final double Y_MIN = -3.0;
    private static final double Y_MAX =  3.0;

    private Dot dotForExecution = new Dot();
    private Dot dotFromSVG = new Dot();

    @Inject
    private DBManager dbManager;

    private List<Dot> dotsList;

    @Inject
    private MBeanRegister mbeanRegister;

    @PostConstruct
    private void init() {
        dotsList = dbManager.getPoints();
    }

    public Dot getDotForExecution() {
        return dotForExecution;
    }

    public void setDotForExecution(Dot dotForExecution) {
        this.dotForExecution = dotForExecution;
    }

    public Dot getDotFromSVG() {
        return dotFromSVG;
    }

    public void setDotFromSVG(Dot dotFromSVG) {
        this.dotFromSVG = dotFromSVG;
    }

    public List<Dot> getDotsList() {
        return dotsList;
    }

    public void setDotsList(List<Dot> dotsList) {
        this.dotsList = dotsList;
    }

    public void clearAll() {
        dbManager.clearPoints();
        dotsList.clear();
    }

    public void addPoint() throws IOException {
        Integer r = dotForExecution.getR();
        Double x = dotForExecution.getX();
        Double y = dotForExecution.getY();

        // R
        if (r == null || r <= 0) {
            ErrorPage.goToErrorPage("Wrong R");
            return;
        }
        // X
        if (x == null) {
            ErrorPage.goToErrorPage("Wrong X");
            return;
        }
        // Y
        if (y == null) {
            ErrorPage.goToErrorPage("Wrong Y");
            return;
        }

        boolean outsidePlot = (x < X_MIN || x > X_MAX || y < Y_MIN || y > Y_MAX);

        if (outsidePlot) {
            mbeanRegister.getPointsBean().addPoint(x, y, false, true);
            mbeanRegister.getClickBean().recordClick();
            ErrorPage.goToErrorPage("Точка за пределами координатной области");
            return;
        }

        Dot currentDot = new Dot();
        currentDot.setCurrentTime(new SimpleDateFormat("HH:mm:ss dd.MM.yyyy").format(new Date()));
        currentDot.setR(r);     // Integer
        currentDot.setX(x);
        currentDot.setY(y);

        boolean inside = AreaResult.isItInArea(currentDot);
        currentDot.setResult(inside);

        if (dbManager.addPoint(currentDot)) {
            dotsList.add(0, currentDot); // новые сверху
        }

        mbeanRegister.getPointsBean().addPoint(x, y, inside, false);
        mbeanRegister.getClickBean().recordClick();
    }

    public void addDotFromSvg() throws IOException {
        Integer r = dotFromSVG.getR();
        Double x = dotFromSVG.getX();
        Double y = dotFromSVG.getY();

        if (r == null || r <= 0) {
            ErrorPage.goToErrorPage("Wrong R");
            return;
        }
        if (x == null || y == null) {
            ErrorPage.goToErrorPage("Wrong coordinates");
            return;
        }

        boolean outsidePlot = (x < X_MIN || x > X_MAX || y < Y_MIN || y > Y_MAX);

        if (outsidePlot) {
            mbeanRegister.getPointsBean().addPoint(x, y, false, true);
            mbeanRegister.getClickBean().recordClick();
            ErrorPage.goToErrorPage("Точка находится за пределами графика");
            return;
        }

        Dot currentDot = new Dot();
        currentDot.setCurrentTime(new SimpleDateFormat("HH:mm:ss dd.MM.yyyy").format(new Date()));
        currentDot.setR(r);     // Integer
        currentDot.setX(x);
        currentDot.setY(y);

        boolean inside = AreaResult.isItInArea(currentDot);
        currentDot.setResult(inside);

        if (dbManager.addPoint(currentDot)) {
            dotsList.add(0, currentDot);
        }

        mbeanRegister.getPointsBean().addPoint(x, y, inside, false);
        mbeanRegister.getClickBean().recordClick();
    }

    public void toggle(ActionEvent event) {
        UIComponent component = event.getComponent();
        String value = (String) component.getAttributes().get("value");
        dotForExecution.setX(Double.valueOf(value));
    }
}

