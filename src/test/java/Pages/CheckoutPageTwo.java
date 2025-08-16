package Pages;

import Utilites.DriverActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class CheckoutPageTwo extends DriverActions {
    private final By finalBy = By.id("finish");
    private final By pageTitle = By.cssSelector("div.header_secondary_container span.title");
    private final By summarySubTotalBy = By.cssSelector("div.summary_subtotal_label");
    private final By summaryTotalBy = By.cssSelector(".summary_total_label");
    private final By taxBy = By.cssSelector(".summary_tax_label");
    private final By cartListBy = By.cssSelector("div.cart_list div.cart_item");
    private final By inventoryItemPrice = By.cssSelector("div.cart_item_label div.item_pricebar div.inventory_item_price");


    public CheckoutPageTwo(WebDriver driver) {
        super(driver);
        if (!Objects.equals(driver.getTitle(), "Swag Labs")) {
            throw new IllegalStateException("This is not the Checkout Page" + "current Page is" + driver.getTitle());
        }
    }

    public void submitReceipt() {
        click(finalBy);
    }

    public boolean isOnCheckoutStepTwoPage() {
        return contains("checkout-step-two.html");
    }

    public String getPageTitleText() {
        return getText(pageTitle);
    }

    public boolean isTotalEqualsToTheAddedItemPrices() {
        List<WebElement> products = findElements(cartListBy);
        double subTotal = 0;
        for (WebElement product : products) {
            subTotal += splitStringAndFetchPrice(product, inventoryItemPrice);
        }
        return splitStringAndFetchPrice(summarySubTotalBy) == subTotal;
    }

    public boolean isTotalPlusTaxEqualsTotal (){
        return splitStringAndFetchPrice(summarySubTotalBy) + splitStringAndFetchPrice(taxBy) == splitStringAndFetchPrice(summaryTotalBy);
    }

    private double splitStringAndFetchPrice(By locator) {
        return Double.parseDouble(getText(locator).split("\\$")[1]);
    }

    private double splitStringAndFetchPrice(WebElement product, By locator) {
        return Double.parseDouble(getText(product, locator).split("\\$")[1]);
    }
}
