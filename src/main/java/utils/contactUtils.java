package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class contactUtils {
	
	
	  public void contactpopupverify(WebDriver driver, By locator)throws Exception {
         	
  	        Thread.sleep(3000);    		    
	    	String formmessage =driver.findElement(locator).getText();
	        Assert.assertTrue(formmessage.contains("Fill out"));
	        Assert.assertEquals(formmessage, "Fill out this one-time form");
	      
	    }
	  

    

}
