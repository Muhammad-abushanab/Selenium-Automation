package test;

import Pages.CartPage;
import Pages.CheckoutPageOne;
import Pages.LoginPage;
import Pages.ProductPage;
import Utilites.DriverFactory;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.sql.Driver;
import java.util.Objects;
import java.util.Random;

public class LoginAndAddToCart {
    private LoginPage loginPage;
    private ProductPage productPage;
    private CartPage cartPage;
    private CheckoutPageOne checkoutPageOne;

    @BeforeTest
    public void setup() {
        String URL = "https://www.saucedemo.com/";
        DriverFactory.getDriver().get(URL);
        loginPage = new LoginPage(DriverFactory.getDriver());
        productPage = new ProductPage(DriverFactory.getDriver());
        cartPage = new CartPage(DriverFactory.getDriver());
        checkoutPageOne = new CheckoutPageOne(DriverFactory.getDriver());
    }

    @Test(priority = 1)
    public void validTestLoginAndAddToCart() throws InterruptedException {
        loginPage.loginWithValidCredentials("standard_user", "secret_sauce");
        Assert.assertTrue(productPage.isOnInventoryPage());
        Assert.assertEquals(productPage.getPageTitleText(), "Products");

        productPage.addToCart(4);
        productPage.navigateToCartPage();

        cartPage.removeSingleItem();
        cartPage.checkout();

        Assert.assertEquals(checkoutPageOne.getPageTitleText(), "Checkout: Your Information");
        checkoutPageOne.fillFormFields("Shanab", "Shanab", "990");

        Assert.assertTrue(checkoutPageOne.isFormFilledCorrectly("Shanab", "Shanab", "990"));
        checkoutPageOne.submitForm();
    }

}
