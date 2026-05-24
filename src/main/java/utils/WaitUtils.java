package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils{

	

    public static void waitForElementVisible(WebDriver driver, By locator, int seconds) {
        new WebDriverWait(driver, Duration.ofSeconds(seconds))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    
    public static void waitForElementClickable(WebDriver driver, By locator, int seconds) {
        new WebDriverWait(driver, Duration.ofSeconds(seconds))
                .until(ExpectedConditions.elementToBeClickable(locator));
    }
    
	public static WebElement explicit_wait(WebDriver driver, By locator) {
	    return new WebDriverWait(driver, Duration.ofSeconds(10))
	        .until(ExpectedConditions.presenceOfElementLocated(locator));
	}
	
	public static void waitForUrlContainsIgnoreCase(WebDriver driver, String keyword, int timeout) {
	    new WebDriverWait(driver, Duration.ofSeconds(timeout))
	            .until(d -> d.getCurrentUrl().toLowerCase().contains(keyword.toLowerCase()));
	}
	public static WebElement waitForElementClickables(WebDriver driver, WebElement element, int seconds) {
	    return new WebDriverWait(driver, Duration.ofSeconds(seconds))
	            .until(ExpectedConditions.elementToBeClickable(element));
	}

	
}
