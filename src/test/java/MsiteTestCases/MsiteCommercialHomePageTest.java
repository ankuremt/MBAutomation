package MsiteTestCases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import java.lang.reflect.Method;
import listeners.*;
import pages.ContactPage;
import pages.Homepage;
import pages.Mb_SRP;
import MsitePages.*;
import base.TestBase;
import utils.DBUtilsUpdated;
import utils.TestUtil;

@Listeners({ TestListener.class, DataProviderTransformer.class })

public class MsiteCommercialHomePageTest extends TestBase implements TestListener.WebDriverProvider {

	private MsiteCommercialSRPPage comSrpPage;
	private String environment;
	private MsiteCommercialHomePage comHomePage;
	public MsiteCommercialHomePageTest() {
		super();
	}

	@Parameters({ "env" })
	@BeforeClass
	public void initializeBrowser(@Optional("prod") String env) {

		if (env == null || env.isEmpty()) {
			env = "prod";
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
		super.setup("mobile");

		new MsiteCommercialLDPpage(driver);
		comSrpPage = new MsiteCommercialSRPPage(driver);
		new MsiteCommercialFilterPage(driver);
		comHomePage = new MsiteCommercialHomePage(driver);
		new MsiteCommercialLDPpage(driver);
		new Homepage(driver);
		new Mb_SRP(driver);
		new ContactPage(driver, environment);
		softAssert = new SoftAssert();
		DBUtilsUpdated.setEnvironment(environment);
		String url;
		switch (environment.toLowerCase()) {

		case "stg":
			url = prop.getProperty("urlstaging");
			break;
		case "prod":
			url = prop.getProperty("urlq");
			break;
		default:
			throw new RuntimeException("Unknown environment: " + environment);
		}
		driver.get(url);
		logger.info("🌐 Navigated to: " + url);
	}

	@AfterMethod
	public void tearDown() {
		if (driver != null)
			driver.quit();
	}

	// 🔹 Test: Search through keyword (Buy)

	@Test(priority = 1, description = "Verify Commercial tab navigation", testName = "TC_01", groups = { "P0" })
	public void verifyCommercialTabNavigation() {
		comHomePage.waitForHomePage();
		comHomePage.clickCommercialTab();
		softAssert.assertTrue(comHomePage.isCommercialPageLoaded());
		softAssert.assertTrue(comHomePage.isCommercialTabHighlighted());
		softAssert.assertAll();
	}

	@Test(priority = 2, description = "Verify location search and SRP redirection", testName = "TC_02", groups = {
			"P0" })
	public void verifyLocationSearchAndSRPRedirection() throws InterruptedException {
		String city = "Noida";
		comHomePage.waitForHomePage();
		comHomePage.clickCommercialTab();
		comHomePage.clickSearchCTA();
		comHomePage.replaceCity(city);
		comHomePage.clickDoneCTA();
		comHomePage.clickViewPropertiesCTA();
		softAssert.assertTrue(comSrpPage.isSRPPageLoaded(city));
		softAssert.assertTrue(comSrpPage.isPropertyListingVisible());
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 3, description = "Verify promotional cards redirection", testName = "TC_03", groups = { "P0" })
	public void verifyHScrollCards() {
		comHomePage.waitForHomePage();
		comHomePage.clickCommercialTab();
		softAssert.assertTrue(comHomePage.verifyHScrollCards());
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
		}

	@Test(priority = 4, description = "Verify Top commercial collections", testName = "TC_04", groups = { "P1" })
	public void verifyTopCommercialCollections() {
		comHomePage.waitForHomePage();
		comHomePage.clickCommercialTab();
		softAssert.assertTrue(comHomePage.verifyTopCommercialCollections());
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
		}

	@Test(priority = 5, description = "Verify Commercial Guru property navigation", testName = "TC_05", groups = {
			"P1" })
	public void verifyGuruPropertyCards() {
		comHomePage.waitForHomePage();
		comHomePage.clickCommercialTab();
		comHomePage.scrollToGuruSection();
		softAssert.assertTrue(comHomePage.verifyGuruPropertyCards());
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 6, description = "Verify Shops suitable for your business categories", testName = "TC_06", groups = { "P0" })
	public void verifyBusinessTypeLinks() {
		comHomePage.waitForHomePage();
		comHomePage.clickCommercialTab();
		softAssert.assertTrue(comHomePage.verifyBusinessTypeLinks());
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 7, description = "Verify tools redirection", testName = "TC_07", groups = { "P1" })
	public void verifyToolsAndExternalLinks() {
		comHomePage.waitForHomePage();
		comHomePage.clickCommercialTab();
		comHomePage.scrollToTools();
		softAssert.assertTrue(comHomePage.verifyToolsLinksFlow());
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 8, description = "Verify locality videos", testName = "TC_08", groups = { "P1" })
	public void verifyLocalityVideos() {
		comHomePage.waitForHomePage();
		comHomePage.clickCommercialTab();
		softAssert.assertTrue(comHomePage.playLocalityVideos());
		softAssert.assertAll();
	}

	@Test(priority = 9, description = "Verify Industry insight link", testName = "TC_09", groups = { "P1" })
	public void verifyIndustryInsightLink() {
		comHomePage.waitForHomePage();
		comHomePage.clickCommercialTab();
		softAssert.assertTrue(comHomePage.verifyIndustryInsightLinks());
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 10, description = "Verify Legal update feature", testName = "TC_10", groups = { "P1" })
	public void verifyLegalUpdateFeature() {
		comHomePage.waitForHomePage();
		comHomePage.clickCommercialTab();
		softAssert.assertTrue(comHomePage.verifyLegalVideosReloadFlow());
		softAssert.assertAll();
	}

	@Test(priority = 11, description = "Verify owner property display", testName = "TC_11", groups = { "P0" })
	public void verifyOwnerPropertyDisplay() {
		comHomePage.waitForHomePage();
		comHomePage.clickCommercialTab();
		softAssert.assertTrue(comHomePage.verifyOwnerPropertyDisplay());
		softAssert.assertAll();
	}

	@Test(priority = 12, description = "Verify View Details CTA functionality", testName = "TC_12", groups = { "P0" })
	public void verifyViewDetailsCTA() {
		comHomePage.waitForHomePage();
		comHomePage.clickCommercialTab();
		softAssert.assertTrue(comHomePage.verifyViewDetailsCTA());
		softAssert.assertAll();
	}

	@Test(priority = 13, description = "Verify Top Commercial Agents display and navigation", testName = "TC_13", groups = {
			"P0" })
	public void verifyTopCommercialAgents() {
		comHomePage.waitForHomePage();
		comHomePage.clickCommercialTab();
		softAssert.assertTrue(comHomePage.verifyTopCommercialAgents());
		softAssert.assertAll();
	}

	@Test(priority = 14, description = "Verify View Detail CTA feature", testName = "TC_14", groups = { "P1" })
	public void verifyViewDetailCTAFeature() {
		comHomePage.waitForHomePage();
		comHomePage.clickCommercialTab();
		softAssert.assertTrue(comHomePage.verifyTopAgentViewDetail());
		softAssert.assertAll();
	}

	@Test(priority = 15, description = "Verify magicInteriors banner CTA", testName = "TC_15", groups = { "P1" })
	public void verifyMagicInteriorBannerCTA() {
		comHomePage.waitForHomePage();
		comHomePage.clickCommercialTab();
		softAssert.assertTrue(comHomePage.verifyMagicInteriorDesignerCTA());
		softAssert.assertAll();
	}

	@Test(priority = 16, description = "Verify Property option Link", testName = "TC_16", groups = { "P0" })
	public void verifyPropertyOptionLink() throws InterruptedException {
		comHomePage.waitForHomePage();
		comHomePage.clickCommercialTab();
		softAssert.assertTrue(comHomePage.verifyPropertyOptionLinks());
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 17, description = "Verify social media & app links", testName = "TC_17", groups = { "P1" })
	public void verifySocialMediaLinks() {
		comHomePage.waitForHomePage();
		comHomePage.clickCommercialTab();
		softAssert.assertTrue(comHomePage.verifySocialMediaLinks());
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 18, description = "Verify BUY and RENT property option links", testName = "TC_18", groups = {
			"P0" })
	public void verifyPropertyOptionLinks() throws InterruptedException {
		comHomePage.waitForHomePage();
		comHomePage.clickCommercialTab();
		softAssert.assertTrue(comHomePage.verifyPropertyOptionLinks());
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

}
