package test;

import Pages.LoginPage;
import Utilites.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.sql.Driver;
import java.util.Objects;

public class LoginTest {
    private final String URL = "https://www.saucedemo.com/";
    private LoginPage loginPage;
    @BeforeTest
    public void setup(){
        DriverFactory.getDriver().get(URL);
        loginPage = new LoginPage(DriverFactory.getDriver());
    }
    @Test(priority = 1)
    public void validTestLogin() {
        loginPage.loginWithValidCredentials("standard_user", "secret_sauce");
        Assert.assertTrue(Objects.requireNonNull(DriverFactory.getDriver().getTitle()).contains("inventory.html"));
        Assert.assertEquals(DriverFactory.getDriver().findElement(By.cssSelector("div span.title")).getText(), "Products");
    }

    @Test(priority = 2)
    public void invalidTestLogin() throws InterruptedException {
        //loginPage.loginWithInValidCredientails("standard_user", "wrongPassword");
        Assert.assertEquals(DriverFactory.getDriver().findElement(By.cssSelector("div.error-message-container h3")).getText(), "Epic sadface: Username and password do not match any user in this service");
    }
}
