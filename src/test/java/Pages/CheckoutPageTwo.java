package Pages;

import Utilites.DriverActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.Objects;

public class CheckoutPageTwo extends DriverActions {
    private final By finalBy = By.id("finish");
    private final By pageTitle = By.cssSelector("div.header_secondary_container span.title");
    private final By summarySubTotalBy = By.cssSelector("summary_subtotal_label");
    private final By summaryTotalBy = By.cssSelector("summary_total_label");


    public CheckoutPageTwo(WebDriver driver) {
        super(driver);
        if (!Objects.equals(driver.getTitle(), "Swag Labs")) {
            throw new IllegalStateException("This is not the Checkout Page" + "current Page is" + driver.getTitle());
        }
    }
}
