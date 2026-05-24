package search_testcases;

import java.time.Duration;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import MsitePages.MsiteContactpage;

import static org.testng.Assert.assertTrue;

import java.lang.reflect.Method;

import PrimePage.primePages;
import base.TestBase;
import listeners.TestListener;
import pages.TopAgent;
import utils.DBUtilsUpdated;
import utils.ScrollUtils;
import utils.TestUtil;

public class MB_TopAgentTest extends TestBase implements TestListener.WebDriverProvider {

	TopAgent topagent;

	private String environment;

	public MB_TopAgentTest() {
		super();
	}

	@Parameters({ "env" })
	@BeforeClass
	public void initializeBrowser(@Optional("prod") String env) {

		if (env == null || env.isEmpty()) {
			env = "stg";
		}
		this.environment = env;
		logger.info("Test class loaded. Environment: " + environment);

	}

	@Override
	public WebDriver getDriver() {
		return driver;
	}

	@SuppressWarnings("unchecked")
	@BeforeMethod
	public void setup(Method method) {
		super.setup("web");
		softAssert = new SoftAssert();
		DBUtilsUpdated.setEnvironment(environment);
		String url;
		switch (environment.toLowerCase()) {

		case "stg":
			url = prop.getProperty("urlstaging");
			break;
		case "prod":
			url = prop.getProperty("urltopagent");
			break;
		default:
			throw new RuntimeException("Unknown environment: " + environment);
		}

		driver.get(url);
		topagent = new TopAgent(driver);

	}

	@Test(priority = 1, description = "Verify Top Agent page loads successfully")

	public void verifyTopAgentPageLoadsSuccessfully() {

		// Verify heading visible
		Assert.assertTrue(topagent.isTopAgentHeadingVisible(), "Top Agent heading is not visible");

		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 2, description = "verify agents search by city filter")
	public void VerifyCityChange() {

		Assert.assertTrue(topagent.Cityclickdropdown(), "city is not selected");
		logger.info("Agent cards refreshed for Noida");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
		
	}
	

	@Test(priority = 3, description = "verify agents search by locality filter")
	public void VerifylocalityChange() {

		topagent.Cityclickdropdown();
		Assert.assertTrue(topagent.Localityclickdropdown(), "Locality is not selected");
		logger.info("Agent cards refreshed for Noida");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
		
	}
	
	@Test(priority = 4, description = "Verify View detail CTA")
	public void VerifyViewDeatilCTA() throws InterruptedException
	{
	
		boolean ok=topagent.ViewDetailCTA();
		softAssert.assertTrue(ok, "viewdetail page is not opened");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}
	

	@Test(priority = 5, description = "Verify more less icon")
	public void MoreLessIcon() throws InterruptedException
	{
	
		boolean iconclick=topagent.MoreLessIconClick();
		softAssert.assertTrue(iconclick, "View more description did not expand");
		softAssert.assertAll();
	}
	
	
	
	
	@Test(priority = 6,description = "Verify agent details are displayed on card")
        public void verifyAgentDetailsCard() {

				boolean detailsVisible =topagent.AgentDeatilsonCard();

				softAssert.assertTrue(detailsVisible,
						"Agent details are not displayed on card");

				reportLogger.info(
						"Properties sale, rent and deals closed sections displayed successfully");

				softAssert.assertAll();
			}
	
	@Test(priority =7, description ="Verify Contact CTA" , dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
    
    public void isContactAgentCTAclickable(Map<String, String> data) throws InterruptedException
    {
    topagent.ContactAgentCTA();
    topagent.contactPopupContact(data.get("UserName"), data.get("Mobile"), data.get("Email"));
    MsiteContactpage contactPage = new MsiteContactpage(driver, "prod");
    contactPage.fetchandSubmitOTP(data.get("Mobile"));
    
    
        
    }
	
	

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		if (driver != null)
			driver.quit();
	}

}
