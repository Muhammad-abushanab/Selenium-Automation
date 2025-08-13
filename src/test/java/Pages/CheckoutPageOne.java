package Pages;

import Utilites.DriverActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.Objects;

public class CheckoutPageOne extends DriverActions {
    private final By lastNameBy = By.id("last-name");
    private final By continueBy = By.id("continue");
    private final By firstNameBy = By.id("first-name");
    private final By zipPostalCodeBy = By.id("postal-code");
    private final By backToHomeBy = By.id("back-to-products");
    private final By pageTitle = By.cssSelector("div.header_secondary_container span.title");

    public By getFirstNameBy() {
        return firstNameBy;
    }

    public By getLastNameBy() {
        return lastNameBy;
    }

    public By getPageTitle() {
        return pageTitle;
    }

    public By getZipPostalCodeBy() {
        return zipPostalCodeBy;
    }

    public CheckoutPageOne(WebDriver driver) {
        super(driver);
        if (!Objects.equals(driver.getTitle(), "Swag Labs")) {
            throw new IllegalStateException("This is not the Login Page" + "current Page is" + driver.getTitle());
        }
    }

    public void fillFormFields(String firstName, String lastName, String postalCode) {
        type(firstNameBy, firstName);
        type(lastNameBy, lastName);
        type(zipPostalCodeBy,postalCode);
    }

    public void submitForm() {
        click(continueBy);
    }
    public boolean isFormFilledCorrectly(String first, String last, String zip) {
        return findByDom(getFirstNameBy(),"value").equals(first) &&
                findByDom(getLastNameBy(),"value").equals(last) &&
                findByDom(getZipPostalCodeBy(),"value").equals(zip);
    }

    public String getPageTitleText() {
        return getText(pageTitle);
    }

}
