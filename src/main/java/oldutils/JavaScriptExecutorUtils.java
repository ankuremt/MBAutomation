package oldutils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import base.TestBase;

public class JavaScriptExecutorUtils {
	
	static JavascriptExecutor js;
	
	public static void scrollbottom(WebDriver driver) throws InterruptedException 
	  {
		
		 js = (JavascriptExecutor) driver;
		 js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

		// Wait for 1 second (optional)
		Thread.sleep(1000);

	  }

	
	  public static void scrollToBottom(WebDriver driver) 
	  {
	        js = (JavascriptExecutor) driver;
	        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
	  }
	  
	  public static void scrollToElement(WebDriver driver, By element) 
	  {
		  
	  ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
	  
	  }
}
