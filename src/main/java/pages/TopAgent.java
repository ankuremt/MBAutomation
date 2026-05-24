package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.TestBase;
import utils.ScrollUtils;
import utils.TabSwitch;
import utils.TestUtil;

public class TopAgent extends TestBase {

	private ScrollUtils scrollUtils;
	WebDriverWait wait;

	public TopAgent(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		this.scrollUtils = new ScrollUtils(driver, 10);
	}

	// Locators

	private By topAgentHeading = By.xpath("//h1[contains(text(),'Agents in ')]");

	// private By cityselect=By.id("cityList");

	private By cityDropdown = By.id("cityList");
	private By localityList = By.id("localityList");

	private By agentCards = By.xpath("//div[contains(@class,'agent')]");

	private By headingLocator = By.id("agentTitle");
	
	private By viewdetail = By.xpath("(//a[normalize-space()='View Details'])[1]");
	private By More =By.xpath("(//span[@class='agent-srp__url showmore'])[1]");
	private By less =By.xpath("//span[contains(text(),'Less')]");
	private By propertySale =By.xpath("//div[contains(text(),'Properties For Sale')]");


	private By propertyrent =By.xpath("//div[contains(text(),'Properties For rent')]");

	private By dealclosed =By.xpath("//div[contains(text(),'Deals Closed')]");
	private By contactCTARed= By.xpath("//a[normalize-space()='Contact Agent']");
	
	
	// ================= METHODS =================

	// Verify heading visible
	public boolean isTopAgentHeadingVisible() {

		WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(topAgentHeading));

		return heading.isDisplayed();
	}

	public String getCurrentPageUrl() {

		return driver.getCurrentUrl();
	}

	public boolean Cityclickdropdown() {

		WebElement e = wait.until(ExpectedConditions.elementToBeClickable(cityDropdown));

		e.click();

		Select dropdown = new Select(e);

		dropdown.selectByVisibleText("Noida");

		// Wait for heading update
		WebElement f = wait.until(ExpectedConditions.elementToBeClickable(headingLocator));
		return f.isDisplayed();

		// Return heading text

	}
	
	
	public boolean Localityclickdropdown()
	{
		WebElement s =wait.until(ExpectedConditions.elementToBeClickable(localityList));
         s.click();
         Select dropdown = new Select(s);

		dropdown.selectByVisibleText("Sector 137");
		WebElement f = wait.until(ExpectedConditions.elementToBeClickable(headingLocator));
		return f.isDisplayed();
       
       
	}
	
	public boolean ViewDetailCTA() throws InterruptedException
	{
		WebElement ele=wait.until(ExpectedConditions.elementToBeClickable(viewdetail));
		ele.click();
		TabSwitch.tabswitchchild();
		return driver.getCurrentUrl().contains("top-agent-details");
		

	}
	
	public boolean MoreLessIconClick()
	{
		WebElement ele=wait.until(ExpectedConditions.elementToBeClickable(More));
		ele.click();
	    return ele.isDisplayed();
	}
	
	public boolean AgentDeatilsonCard() {

		WebElement sale = wait.until(
				ExpectedConditions.visibilityOfElementLocated(
						propertySale));

		WebElement rent = wait.until(
				ExpectedConditions.visibilityOfElementLocated(
						propertyrent));

		WebElement deals = wait.until(
				ExpectedConditions.visibilityOfElementLocated(
						dealclosed));

		return sale.isDisplayed()
				&& rent.isDisplayed()
				&& deals.isDisplayed();
	}
	
	 public void ContactAgentCTA() throws InterruptedException
	 {
		 Thread.sleep(2000);
			TestUtil.scrollToElement(driver, contactCTARed);
			driver.findElement(contactCTARed).click();
			Thread.sleep(2000);
			
			
	 }
	 
	 public void contactPopupContact(String userName, String mobile, String email) {
			wait.until(ExpectedConditions.elementToBeClickable(By.name("username9540535"))).sendKeys(userName);
			wait.until(ExpectedConditions.elementToBeClickable(By.id("userEmail9540535"))).sendKeys(email);
			wait.until(ExpectedConditions.elementToBeClickable(By.id("userMobile9540535"))).sendKeys(mobile);
			wait.until(ExpectedConditions.elementToBeClickable(By.id("contactObjButton"))).click();
		}

}
