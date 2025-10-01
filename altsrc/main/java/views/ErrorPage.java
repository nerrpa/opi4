package views;

import java.io.IOException;

import jakarta.faces.context.ExternalContext;
import jakarta.faces.context.FacesContext;
import jakarta.faces.context.Flash;

public class ErrorPage {
    public static void goToErrorPage(String errorMessage) throws IOException {
        Flash flash = FacesContext.getCurrentInstance().getExternalContext().getFlash();
        flash.put("errorMessage", errorMessage);
        ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();
        ec.redirect(ec.getRequestContextPath() + "/error.xhtml");
    }
}
