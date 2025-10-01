package model;

import java.io.IOException;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.component.UIComponent;
import jakarta.faces.event.ActionEvent;
import jakarta.inject.Named;
import utils.DBManager;
import views.AreaResult;
import views.ErrorPage;

@SessionScoped
@Named("dotsBean")
public class AltDotsBean implements Serializable {

    private Dot altDotForExecution = new Dot(); 
    private Dot dotFromSVG = new Dot(); 
    private final DBManager dbManager = new DBManager();
    private List<Dot> dotsList = dbManager.getPoints();

    public Dot getDotForExecution() { return altDotForExecution; }
    public void setDotForExecution(Dot altDotForExecution) { this.altDotForExecution = altDotForExecution; }

    public Dot getDotFromSVG() { return dotFromSVG; }
    public void setDotFromSVG(Dot dotFromSVG) { this.dotFromSVG = dotFromSVG; }

    public List<Dot> getDotsList() { return dotsList; }
    public void setDotsList(List<Dot> dotsList) { this.dotsList = dotsList; }

    public void addPoint() throws IOException {
        Dot currentDot = new Dot();
        SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss dd.MM.yyyy");
        currentDot.setCurrentTime(dateFormat.format(new Date(System.currentTimeMillis())));

        try {
            if(altDotForExecution.getR() != null && altDotForExecution.getR() >= 0){
                currentDot.setR(altDotForExecution.getR());
            } else {
                ErrorPage.goToErrorPage("Wrong R");
                return;
            }
        } catch (IOException e) {
            ErrorPage.goToErrorPage("Wrong R");
            return;
        }

        try {
            if (altDotForExecution.getX() != null){
                currentDot.setX(altDotForExecution.getX());
            } else {
                ErrorPage.goToErrorPage("Wrong X");
                return;
            }
        } catch (IOException e) {
            ErrorPage.goToErrorPage("Wrong X");
            return;
        }

        try {
            if (altDotForExecution.getY() != null && altDotForExecution.getY() >= -3 && altDotForExecution.getY() <= 3){
                currentDot.setY(altDotForExecution.getY());
            } else {
                ErrorPage.goToErrorPage("Wrong Y");
                return;
            }
        } catch (IOException e) {
            ErrorPage.goToErrorPage("Wrong Y");
            return;
        }

        currentDot.setResult(AreaResult.isItInArea(currentDot));
        if(dbManager.addPoint(currentDot)) {
            dotsList.add(currentDot);
        }
    }

    public void addDotFromSvg() throws IOException {
        Dot currentDot = new Dot();
        SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss dd.MM.yyyy");
        currentDot.setCurrentTime(dateFormat.format(new Date(System.currentTimeMillis())));
        currentDot.setR(dotFromSVG.getR());
        currentDot.setX(dotFromSVG.getX());
        currentDot.setY(dotFromSVG.getY());
        currentDot.setResult(AreaResult.isItInArea(dotFromSVG));
        if(dbManager.addPoint(currentDot)) {
            dotsList.add(currentDot);
        }
    }

    public void toggle(ActionEvent event){
        UIComponent component = event.getComponent();
        String value = (String) component.getAttributes().get("value");
        altDotForExecution.setX(Double.valueOf(value));
    }
}
