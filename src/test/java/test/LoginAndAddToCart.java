package test;

import Pages.*;
import Utilites.DriverFactory;
import Utilites.PropertyManager;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LoginAndAddToCart {
    private LoginPage loginPage;
    private ProductPage productPage;
    private CartPage cartPage;
    private CheckoutPageOne checkoutPageOne;
    private CheckoutPageTwo checkoutPageTwo;
    private CheckoutCompletePage checkoutComplete;

    @BeforeTest
    public void setup() {
        DriverFactory.getDriver().get(PropertyManager.getInstance().getUrl());
        loginPage = new LoginPage(DriverFactory.getDriver());
        productPage = new ProductPage(DriverFactory.getDriver());
        cartPage = new CartPage(DriverFactory.getDriver());
        checkoutPageOne = new CheckoutPageOne(DriverFactory.getDriver());
        checkoutPageTwo = new CheckoutPageTwo(DriverFactory.getDriver());
        checkoutComplete = new CheckoutCompletePage(DriverFactory.getDriver());
    }

    @Test(priority = 1)
    public void validTestLoginAndAddToCart() throws InterruptedException {
        loginPage.loginWithValidCredentials("standard_user", "secret_sauce");
        Assert.assertTrue(productPage.isOnInventoryPage());
        Assert.assertEquals(productPage.getPageTitleText(), "Products");
        Thread.sleep(2000L);
        productPage.addToCart(4);
        productPage.navigateToCartPage();

        cartPage.removeSingleItem();
        cartPage.checkout();

        Assert.assertEquals(checkoutPageOne.getPageTitleText(), "Checkout: Your Information");
        checkoutPageOne.fillFormFields("Shanab", "Shanab", "990");

        Assert.assertTrue(checkoutPageOne.isFormFilledCorrectly("Shanab", "Shanab", "990"));
        checkoutPageOne.submitForm();
        Assert.assertTrue(checkoutPageTwo.isOnCheckoutStepTwoPage());
        Assert.assertTrue(checkoutPageTwo.isTotalEqualsToTheAddedItemPrices());
        Assert.assertTrue(checkoutPageTwo.isTotalPlusTaxEqualsTotal());
        checkoutPageTwo.submitReceipt();
        Assert.assertTrue(checkoutComplete.isOnCheckoutCompletePage());
        Assert.assertTrue(checkoutComplete.isOrderSubmittedAndTextOfSuccessfulAppears());
        checkoutComplete.clickBackToHome();
    }

}
