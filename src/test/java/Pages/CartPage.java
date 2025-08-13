package Pages;

import Utilites.DriverActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.Objects;

public class CartPage extends DriverActions {
    protected By cartListBy = By.cssSelector("div.cart_list div.cart_item");
    private final By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver){
        super(driver);
        if (!Objects.equals(driver.getTitle(), "Swag Labs")){
            throw new IllegalStateException("This is not the Cart Page" + "current Page is" + driver.getTitle());
        }
    }

    public void removeSingleItem(){
        click(find(find(cartListBy), By.tagName("button")));
    }
    public void checkout(){
        click(checkoutButton);
    }
}
