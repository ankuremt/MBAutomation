package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

public class GenericMethods {
	
	private WebDriver driver;
	
	
	public void safeClick(By locator) throws Exception {
	    try {
	        // 1) Normal click
	        WaitUtils.waitForElementClickable(driver, locator, 10);
	        driver.findElement(locator).click();

	    } catch (org.openqa.selenium.ElementClickInterceptedException e) {

	        // 2) Scroll to center and try again
	        WebElement el = driver.findElement(locator);
	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block:'center', inline:'nearest'});", el);
	        Thread.sleep(1000);

	        try {
	            el.click();
	        } catch (Exception ex) {

	            // 3) Final fallback: JS click
	            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
	        }
	    }
	}


}
