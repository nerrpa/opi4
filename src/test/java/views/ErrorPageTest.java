package views;

import org.junit.Test;

public class ErrorPageTest {

    @Test(expected = NullPointerException.class)
    public void testGoToErrorPageThrows() {
        try {
            ErrorPage.goToErrorPage("Error");
        } catch (Exception e) {
            throw new NullPointerException();
        }
    }
}
