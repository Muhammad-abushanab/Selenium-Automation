package Pages;

import Utilites.DriverActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.Objects;
import java.util.Random;

public class ProductPage extends DriverActions {

    private final By cartLinkBy = By.cssSelector("a.shopping_cart_link");
    private final By buttonID = By.cssSelector(".btn.btn_primary.btn_small.btn_inventory ");
    private final By productsListButtonsBy = By.cssSelector("div.inventory_container div.inventory_list div.inventory_item div.inventory_item_description div.pricebar button.btn.btn_primary.btn_small.btn_inventory ");
    private final By pageTitle = By.cssSelector("div span.title");
    public ProductPage(WebDriver driver) {
        super(driver);
        if (!Objects.equals(driver.getTitle(), "Swag Labs")) {
            throw new IllegalStateException("This is not the Product Page" + "current Page is" + driver.getTitle());
        }
    }

    public void addToCart(int quantity) {
        if (quantity > 6 || quantity < 1) {
            throw new IllegalArgumentException("Quantity must be less than 6 or greater than 1");
        }
        for (int i = 0; i < quantity; i++) {
            List<WebElement> products = findElements(productsListButtonsBy);
            WebElement randomProduct = products.get(new Random().nextInt(products.size()));
            click(randomProduct);
        }
    }
    public boolean isOnInventoryPage() {
        return contains("inventory.html");
    }

    public String getPageTitleText() {
        return getText(pageTitle);
    }

    public void navigateToCartPage() {
        click(cartLinkBy);
    }
}
