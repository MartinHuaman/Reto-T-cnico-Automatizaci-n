package pages;

import hooks.Hooks;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class BasePage {

    public WebElement find(By locator) {
        return Hooks.driver.findElement(locator);
    }

    public void click(By locator) {
        find(locator).click();
    }

    public void write(By locator, String text) {
        find(locator).sendKeys(text);
    }

    public String getText(By locator) {
        return find(locator).getText();
    }
}