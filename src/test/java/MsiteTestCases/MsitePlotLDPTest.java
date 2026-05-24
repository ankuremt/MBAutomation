package MsiteTestCases;

import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import MsitePages.MsitePlotLDPPage;
import base.TestBase;
import listeners.DataProviderTransformer;
import listeners.TestListener;
import pages.ContactPage;
import pages.Homepage;
import pages.Mb_SRP;
import utils.DBUtilsUpdated;

@Listeners({ TestListener.class, DataProviderTransformer.class })

public class MsitePlotLDPTest extends TestBase implements TestListener.WebDriverProvider {

	private MsitePlotLDPPage plotLDPPage;
	private String environment;

	public MsitePlotLDPTest() {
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

	@BeforeMethod
	public void setup(Method method) {

		super.setup("mobile");

		plotLDPPage = new MsitePlotLDPPage(driver);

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

	// ================= TEST CASES =================

	@Test(priority = 1, description = "Verify Prop detail", testName = "TC_01", groups = { "P0" })
	public void Verify_MultipleSearch() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
	}

	@Test(priority = 2, description = "Verify Get Phone No. CTA ", testName = "TC_02", groups = { "P0" })
	public void Verify_getPhoneNo() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		Assert.assertTrue(plotLDPPage.getPhoneNo(), "Not clicked on Get Phone No CTA");
	}

	@Test(priority = 3, description = "Verify Contact Agent CTA", testName = "TC_03", groups = { "P0" })
	public void Verify_contactAgentCTA() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		Assert.assertTrue(plotLDPPage.ContactAgent(), "Not clicked on contact agent CTA");
	}

	@Test(priority = 4, description = "Verify Contact Agent CTA in More details page", testName = "TC_04", groups = {
			"P0" })
	public void Verify_contactAgentCTADetail() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		Assert.assertTrue(plotLDPPage.ContactAgentMoreDetail(), "Not clicked on contact agent CTA");
	}

	@Test(priority = 5, description = "Verify Contact Agent CTA - below the Description ", testName = "TC_05", groups = {
			"P0" })
	public void Verify_contactAgentCTADes() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		Assert.assertTrue(plotLDPPage.ContactAgentMoreDetail(), "Not clicked on contact agent CTA");
	}

	@Test(priority = 6, description = "Verify Get Phone No. CTA Functionality (Bottom Sticky)", testName = "TC_06", groups = {
			"P0" })
	public void Verify_stickyGetPhoneNo() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		Assert.assertTrue(plotLDPPage.stickyGetPhone(), "Not clicked on Get Phone no CTA");
	}

	@Test(priority = 7, description = "Verify Contact Agent CTA Functionality (Bottom Sticky)", testName = "TC_07", groups = {
			"P0" })
	public void Verify_StickyContactAgentCTA() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		Assert.assertTrue(plotLDPPage.stickyContactAgent(), "Not clicked on contact agent CTA");
	}

	@Test(priority = 8, description = "Verify Contat Agent CTA in People who viewed this property section", testName = "TC_08", groups = {
			"P0" })
	public void Verify_peopleWhoViewedSection() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		boolean isClicked = plotLDPPage.clickContactOwnerFromPeopleSection();
		if (!isClicked) {
			System.out.println("⚠️ Section not available, skipping validation");
		}
	}

	@Test(priority = 9, description = "Verify Prop Card in Similar Plots in Nearby projects section", testName = "TC_09", groups = {
			"P0" })
	public void Verify_similarPlotsNearBySection() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		boolean isClicked = plotLDPPage.clickContactAgentFromSimilarSection();
		if (!isClicked) {
			System.out.println("⚠️ Section not available, skipping validation");
		}
	}

	@Test(priority = 10, description = "Verify Contat Agent CTA in Similar Plots in Nearby projects section", testName = "TC_10", groups = {
			"P0" })
	public void Verify_similarPlotsNearBySectionCTA() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		boolean isClicked = plotLDPPage.clickContactAgentCTAFromSimilarSection();
		if (!isClicked) {
			System.out.println("⚠️ Section not available, skipping validation");
		}
	}

	@Test(priority = 11, description = "Verify- Get Contact Deatail CTA ", testName = "TC_11", groups = { "P0" })
	public void Verify_contactCTA() throws InterruptedException {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		plotLDPPage.ContactFormCTA();
	}

	@Test(priority = 12, description = "Verify Explore Nearby Landmarks on Map section", testName = "TC_12", groups = {
			"P0" })
	public void Verify_nearbyMap() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		Assert.assertTrue(plotLDPPage.mapNearby(), "Not clicked on Map");
	}

	@Test(priority = 13, description = "Verify Properties Only Available on MB section", testName = "TC_13", groups = {
			"P0" })
	public void Verify_MBPropertiesCount() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		int count = plotLDPPage.getPropertiesCountInMBSection();
		System.out.println("Total MB Properties: " + count);
		Assert.assertTrue(count > 0, "No properties found in MB section");
	}

	@Test(priority = 14, description = "Verify Prop Card in Properties Only Available on MB section", testName = "TC_14", groups = {
			"P0" })
	public void Verify_MBSection_Count_And_Click() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		boolean isClicked = plotLDPPage.clickFirstPropertyFromMBSection();
		Assert.assertTrue(isClicked, "Failed to click first MB property");
	}

	@Test(priority = 15, description = "Verify Contact Owner CTA in Properties Only Available on MB section", testName = "TC_15", groups = {
			"P0" })
	public void Verify_MBSection_ContactOwnerCTA() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		plotLDPPage.clickContactOwnerFromMBSection();
	}

	@Test(priority = 16, description = "Verify Top Investment Destination Section ", testName = "TC_16", groups = {
			"P0" })
	public void Verify_InvestmentSection_Count() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		plotLDPPage.getInvestmentSectionCount();
	}

	@Test(priority = 17, description = "Verify Corridors in Top Investment Destination Section", testName = "TC_17", groups = {
			"P0" })
	public void Verify_InvestmentSection_Click() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		boolean isClicked = plotLDPPage.clickFirstInvestmentCard();
		Assert.assertTrue(isClicked, "Failed to click first investment card");
	}

	@Test(priority = 18, description = "Verify Tools to Help You Decide Better Section", testName = "TC_18", groups = {
			"P0" })
	public void Verify_ToolsSection() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		Assert.assertTrue(plotLDPPage.verifyToolsSection(), "Tools section not visible");
	}

	@Test(priority = 19, description = "Verify Tools Card Navigation Functionality", testName = "TC_19", groups = {
			"P0" })
	public void Verify_ToolsCardNavigation() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		Assert.assertTrue(plotLDPPage.clickToolCardAndVerifyNavigation(), "Tool card navigation failed");
	}

	@Test(priority = 20, description = "Verify Disclaimer Read More Functionality", testName = "TC_20", groups = {
			"P0" })
	public void Verify_readmore() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		plotLDPPage.readmoreDisclaimer();
	}

	@Test(priority = 21, description = "Verify SEO Links Navigation", testName = "TC_21", groups = { "P0" })
	public void Verify_SEOLinks() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		Assert.assertTrue(plotLDPPage.clickSEOLinkAndVerifyNavigation(), "SEO link navigation failed");
	}

	@Test(priority = 22, description = "Verify Locked Image Gallery", testName = "TC_22", groups = { "P1" })
	public void Verify_ImageGAllery() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		boolean isLockedCardPresent = plotLDPPage.clickOnImage();
		if (isLockedCardPresent) {
			logger.info("✅ Locked Image Gallery is displayed after clicking image");
			System.out.println("Locked Image Gallery is displayed");
		} else {
			logger.info("ℹ️ Locked Image Gallery is NOT displayed (optional scenario)");
			System.out.println("Locked Image Gallery is NOT displayed");
		}
	}

	@Test(priority = 23, description = "Verify Share Property Button", testName = "TC_23", groups = { "P1" })
	public void Verify_shareProperty() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		plotLDPPage.clickOnShare();
	}

	@Test(priority = 24, description = "Verify Search Property Button", testName = "TC_24", groups = { "P1" })
	public void Verify_SearchProperty() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		Assert.assertTrue(plotLDPPage.clickOnSearch(), "Failed to click on Search");
	}

	@Test(priority = 25, description = "Verify Back Button", testName = "TC_25", groups = { "P1" })
	public void Verify_backButton() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		Assert.assertTrue(plotLDPPage.backButton(), "Failed to click on Search");
	}

	@Test(priority = 26, description = "Verify View on Map ", testName = "TC_26", groups = { "P1" })
	public void Verify_Map() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		Assert.assertTrue(plotLDPPage.mapNearby(), "Not clicked on Map");
	}

	@Test(priority = 27, description = "Verify Report an Issue Link", testName = "TC_27", groups = { "P1" })
	public void Verify_reportAnIssue() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		Assert.assertTrue(plotLDPPage.reportAnIssue(), "Not clicked on Report button");
	}

	@Test(priority = 28, description = "Verify Open App CTA Functionality (Bottom Sticky)", testName = "TC_28", groups = {
			"P1" })
	public void Verify_AppCTA() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		Assert.assertTrue(plotLDPPage.clickOnApp(), "Not clicked on Report button");
	}

	@Test(priority = 29, description = "Verify Home Loan CTA in More Details Section", testName = "TC_29", groups = {
			"P1" })
	public void Verify_HomeLoanCTA() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		plotLDPPage.homeLoan();
	}

	@Test(priority = 30, description = "Verify Show More/Show Less Description in More Details Section", testName = "TC_30", groups = {
			"P1" })
	public void Verify_viewAllDetails() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		plotLDPPage.ClickOnReadMore();
	}

	@Test(priority = 31, description = "Verify About Locality Section ", testName = "TC_31", groups = { "P1" })
	public void Verify_locality() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		plotLDPPage.checkLocality();
	}

	@Test(priority = 32, description = "Verify Sponsored property card ", testName = "TC_32", groups = { "P1" })
	public void Verify_sponsoreedCard() {
		plotLDPPage.VerifyPlotTab();
		plotLDPPage.clickOnCard();
		Assert.assertTrue(plotLDPPage.sponsoredCard(), "Not clicked on sponsored card number");
	}

	@AfterMethod
	public void tearDown() {
		if (driver != null)
			driver.quit();

	}

}