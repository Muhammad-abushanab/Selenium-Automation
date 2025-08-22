package Pages;

import Utilites.DriverActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.Objects;

public class CheckoutCompletePage extends DriverActions {

    private final By backHomeBy = By.id("back-to-products");
    private final By pageTitle = By.cssSelector(".title");
    private final By homeHeaderBy = By.xpath("//h2[@class='complete-header']");
    private final By completeTextBy = By.xpath("//div[@class='complete-text']");

    public CheckoutCompletePage(WebDriver driver){
        super(driver);
        if(!Objects.equals(driver.getTitle(),"Swag Labs")){
            throw new IllegalArgumentException("This is not the Complete Page Current Page is: " + driver.getTitle());
        }
    }

    public void clickBackToHome(){
        click(backHomeBy);
    }
    public boolean isOrderSubmittedAndTextOfSuccessfulAppears(){
        return Objects.equals(getText(homeHeaderBy),"Thank you for your order!") && Objects.equals(getText(completeTextBy),"Your order has been dispatched, and will arrive just as fast as the pony can get there!");
    }

    public String getPageTitleText() {
        return getText(pageTitle);
    }

    public boolean isOnCheckoutCompletePage() {
        return contains("checkout-complete.html");
    }
}
