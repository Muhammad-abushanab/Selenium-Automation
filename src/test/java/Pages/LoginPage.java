package Pages;

import Utilites.DriverActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.Objects;

public class LoginPage extends DriverActions {

    private final By usernameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMsg = By.cssSelector("h3[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
        if (!Objects.equals(driver.getTitle(), "Swag Labs")) {
            throw new IllegalStateException("This is not the Login Page" + "current Page is" + driver.getTitle());
        }
    }

    public void loginWithValidCredentials(String username, String password) {
        type(usernameInput,username);
        type(passwordInput,password);
        click(loginButton);
    }

    public String getErrMessage(){
        return getText(errorMsg);
    }
}
