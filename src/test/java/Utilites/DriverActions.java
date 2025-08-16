package Utilites;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.Objects;

public class DriverActions {
    protected WebDriver driver;

    public DriverActions(WebDriver driver) {
        this.driver = driver;
    }

    protected WebElement find(By locator) {
        return driver.findElement(locator);
    }

    protected List<WebElement> findElements(By locator) {
        return driver.findElements(locator);
    }

    protected WebElement find(WebElement parent, By locator) {
        return parent.findElement(locator);
    }

    protected String findByDom(By locator, String attribute) {
        return find(locator).getDomAttribute(attribute);
    }

    protected boolean contains(String str) {
        return Objects.requireNonNull(driver.getCurrentUrl()).contains(str);
    }

    protected void click(By locator) {
        find(locator).click();
    }

    protected void click(WebElement element) {
        element.click();
    }

    protected void type(By locator, String text) {
        find(locator).clear();
        find(locator).sendKeys(text);
    }

    protected String getText(By locator) {
        return find(locator).getText();
    }
    protected String getText(WebElement parent, By locator) {
        return parent.findElement(locator).getText();
    }
}
