package utils;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.Duration;
import java.util.Properties;


public class ElementUtils {

    // ------------------------
    // Selenium Element Actions
    // ------------------------

    public static void clickElement(WebDriver driver, By locator) {
        waitForElementClickable(driver, locator, 10).click();
    }

    public static void typeText(WebDriver driver, By locator, String text) {
        WebElement element = waitForElementVisible(driver, locator, 10);
        element.clear();
        element.sendKeys(text);
    }

    public static String getElementText(WebDriver driver, By locator) {
        return waitForElementVisible(driver, locator, 10).getText();
    }

    public static void selectFromDropdown(WebDriver driver, By locator, String visibleText) {
        Select select = new Select(waitForElementVisible(driver, locator, 10));
        select.selectByVisibleText(visibleText);
    }

    public static void scrollToElement(WebDriver driver, By locator) {
        WebElement element = waitForElementVisible(driver, locator, 10);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public static boolean isElementDisplayed(WebDriver driver, By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public static void hoverOverElement(WebDriver driver, By locator) {
        Actions actions = new Actions(driver);
        actions.moveToElement(waitForElementVisible(driver, locator, 10)).perform();
    }

    public static void dragAndDrop(WebDriver driver, By source, By target) {
        Actions actions = new Actions(driver);
        actions.dragAndDrop(waitForElementVisible(driver, source, 10),
                            waitForElementVisible(driver, target, 10)).perform();
    }

    public static void waitForPageLoad(WebDriver driver) {
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
            webDriver -> ((JavascriptExecutor) webDriver)
                .executeScript("return document.readyState").equals("complete"));
    }

    public static WebElement waitForElementVisible(WebDriver driver, By locator, int timeout) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeout))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement waitForElementClickable(WebDriver driver, By locator, int timeout) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeout))
                .until(ExpectedConditions.elementToBeClickable(locator));
    }


    

}

