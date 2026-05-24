package MsiteTestCases;


import java.util.Map;
import org.openqa.selenium.WebDriver;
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
import utils.TabSwitch;
import utils.TestUtil;
import utils.DBUtilsUpdated;

@Listeners({ TestListener.class, DataProviderTransformer.class })

public class MsiteHompageTest extends TestBase implements TestListener.WebDriverProvider {

	private Homepage homepage;
	private MsiteHomepage MsiteHomepage;
	private MsiteContactpage MsiteContactpage;
	// MsiteContactpage
	private Mb_SRP srpPage;
	private ContactPage contact;
	private String environment;
	private MsitePGPage MsitePGPage;
	private MsiteCommercialHomePage comHomePage;
	private Map<String, String> data;
	// protected static final Logger logger =
	// LogManager.getLogger(HomepageTest.class);

	public MsiteHompageTest() {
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
		super.setup("mobile");

		homepage = new Homepage(driver);
		srpPage = new Mb_SRP(driver);
		MsiteHomepage = new MsiteHomepage(driver);
		MsiteContactpage = new MsiteContactpage(driver, environment);
		contact = new ContactPage(driver, environment);
		MsitePGPage = new MsitePGPage(driver);
		comHomePage = new MsiteCommercialHomePage(driver);
		softAssert = new SoftAssert();
		DBUtilsUpdated.setEnvironment(environment);
		String url;
		switch (environment.toLowerCase()) {

		case "stg":
			url = prop.getProperty("urlstaging");
			break;
		case "prod":
			url = prop.getProperty("url");
			break;
		default:
			throw new RuntimeException("Unknown environment: " + environment);
		}

		driver.get(url);
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		if (driver != null)
			driver.quit();
	}

	@Test(priority = 1, description = "Verify Get App banner functionality", testName = "TC_01", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyGetAppBanner(Map<String, String> data) throws Exception {

		MsiteHomepage.clickOnGetApp();
		softAssert.assertTrue(TestUtil.isPageDisplayed("/mbutility/deferredDeepLinkApp.html", driver),
				" get app url landing failed");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 2, description = "Verify Post Property Button Functionality", testName = "TC_02", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyPostPropertyButton(Map<String, String> data) throws Exception {

		MsiteHomepage.clickOnPostPropertyCTA();
		softAssert.assertTrue(TestUtil.isPageDisplayed("post.magicbricks.com", driver),
				"post property page landing url has issues");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 3, description = "Verify reset button on filter page", testName = "TC_03", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyResetButtonOnFilterPage(Map<String, String> data) throws Exception {

		TestUtil.waitForPageToLoad(driver);
		// MsiteHomepage.searchOnMsitee(data.get("CityName"));
		MsiteHomepage.clickOnSearchBar();
		softAssert.assertTrue(MsiteHomepage.verifyFilterReset(), "filter reset has issue");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 4, description = "Verify Multiple Searches (City, Locality, Suburb, Project)", testName = "TC_04", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyMultipleSearch(Map<String, String> data) throws Exception {

		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		// MsiteHomepage.clickOnSearchBar();
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count CITY SEARCH");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		MsiteHomepage.openSearchScreenFromSrp();

		MsiteHomepage.searchOnMsite(data.get("LocalityName"), true);
		// MsiteHomepage.clickOnSearchBar();
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count LOCALITY SEARCH");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		MsiteHomepage.openSearchScreenFromSrp();

		MsiteHomepage.searchOnMsite(data.get("SuburbName"), true);
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count SUBURB SEARCH");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		MsiteHomepage.openSearchScreenFromSrp();

		MsiteHomepage.searchOnMsite(data.get("ProjectName"), true);
		// MsiteHomepage.clickOnSearchBar();
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count PROJECT SEARCH");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();
	}

	@Test(priority = 5, description = "Verify default Search (Buy)", testName = "TC_05", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyBuySearch(Map<String, String> data) throws Exception {

		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count CITY SEARCH");
		
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Flats for Sale in " + data.get("CityName")),"srp text mismatch");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();
	}

	@Test(priority = 6, description = "Verify default Search (Rent)", testName = "TC_06", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentSearch(Map<String, String> data) throws Exception {

		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count CITY SEARCH");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Flats for Rent in " + data.get("CityName")),"srp text mismatch");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();
	}

	@Test(priority = 7, description = "Verify default  Search (Magic Homes)", testName = "TC_07", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyMagicHomesSearch(Map<String, String> data) throws Exception {

		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.moveToHomePageMagicHomesTab();
		// MsiteHomepage.searchOnMsite(data.get("CityName"));
		// softAssert.assertTrue(MsiteHomepage.getSearchCount()>0, "srp page has no
		// search count CITY SEARCH");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/new-projects", driver), "magic homes landing failed");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();
	}

	@Test(priority = 8, description = "Verify default Search (PG)", testName = "TC_08", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyPGSearch(Map<String, String> data) throws Exception {
		
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.moveToHomePagePgTab();
		MsitePGPage.clickOnSearchAndVerify(data.get("CityName"));
		softAssert.assertTrue(MsitePGPage.getSrpPgNumber()> 0, "srp page has no search count CITY SEARCH");
		softAssert.assertTrue(MsitePGPage.getSrpPgText().trim().contains("Best PG in " + data.get("CityName")),
				"city name mismatch");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-rent/residential-paying-guest", driver),
				"pg landing url has issues");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();
	}

	@Test(priority = 9, description = "Verify default Search (Commercial)", testName = "TC_09", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyCommercialSearch(Map<String, String> data) throws Exception {
		
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.moveToHomePageCommercialTab();
		comHomePage.serach();
		comHomePage.clickViewPropertiesCTA();
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count CITY SEARCH");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-sale/residential-real-estate", driver),
				"commerical search landing failed");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();
	}

	@Test(priority = 10, description = "Verify Owner property widget navigation", testName = "TC_10", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void propertiesForEveryoneC1(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.postedByOwners();

		softAssert.assertTrue(TestUtil.isPageDisplayed("/owner-property-for-sale-in-", driver),
				"owner propertiescard failed to open");
		softAssert.assertTrue(MsiteHomepage.isOwnerFilterSelected(), "owner filter is not applied by default");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 11, description = "Verify Owner property widget navigation", testName = "TC_11", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void propertiesForEveryoneC2(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.projectsLink();
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/new-projects", driver)

				, "projectsLink card failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 12, description = "Verify #PataBadloLifeBadlo Section", testName = "TC_12", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void propertiesForEveryoneC3(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.pataBadloCard();
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/microsite/lp/patabadlolifebadlo", driver),
				"pta badlo page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();


	}

	@Test(priority = 13, description = "We've got properties for everyone section card verifictaion", testName = "TC_13", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)

	public void propertiesForEveryoneC4(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.budgetHomes(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/low-budget-flats-for-sale-in-", driver)

				, "budgetHomes card failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 14, description = "New project widget navigation", testName = "TC_14", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void newProjectWidget(Map<String, String> data) throws Exception {

		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.clickMagicHomesViewAllProjects();
		reportLogger.info("Clicked on New Project widget and switched tab");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/new-projects", driver), "magic home page has landing issue");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 15, description = "Verify PropWorth Section", testName = "TC_15", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void propworthSectionHomePage(Map<String, String> data) throws Exception {

		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.searchPropworth(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/propworth", driver), "propworth page has url issue");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 16, description = "Verify magic interiors banner CTA - 'Interior design'", testName = "TC_16", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyHomePageMagicbInterirBannerCTA(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.clickInteriorDesignersCTA();
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		reportLogger.info("Clicked on Home Interiors widget");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/home-interior", driver), "home interior page has url issue");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 17, description = "Verify magic interiors banner get instant quote - 'Interior design'", testName = "TC_17", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyHomePageInteriorInstantQuoteCTA(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.clickGetInstantQuoteCTA();
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		reportLogger.info("Clicked on Home Interiors Get Instant Quote CTA");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/home-interior/requirments", driver),
				"Home Interiors Get Instant Quote CTA ladning url has  issue");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 18, description = "Verify #PataBadloLifeBadlo Inspiration Section", testName = "TC_18", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyHomePagePataBadloSection(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.clickPataBadloBanner();
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		reportLogger.info("Clicked pata badlo banner");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/microsite/lp/patabadlolifebadlo", driver),
				"patabadlolifebadlo card failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 19, description = "Verify popular owner properties - property card", testName = "TC_19", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyPopularOwnerProprtyCard(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.popularOnwerPropCardClick();
		Thread.sleep(2000);
		TestUtil.waitForPageToLoad(driver);
		reportLogger.info("popular owner property card");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/propertyDetails", driver),
				"popular owner properties - property card failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 20, description = "Verify popular owner properties section - see all link", testName = "TC_20", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyPopularOwnerSectionSeeAll(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.popularOwnerPropCardSeeAll();

		TestUtil.waitForPageToLoad(driver);
		reportLogger.info("popular owner property card see all link");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-sale/residential-real-estate", driver),
				" popular owner properties - property card sell all failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 21, description = "Verify MB Preferred agents section - view details", testName = "TC_21", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyPrefferedAgentViewDetails(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.prefferedAgentViewDetailsClick();
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		reportLogger.info("prefrred agent view details link clicked");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/top-agent-details", driver),
				" popular owner properties - property card view details failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 22, description = "VVerify MB Preferred agents section - view properties", testName = "TC_22", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyPrefferedAgentViewProperties(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.prefferedAgentViewPropertiesClick();
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		reportLogger.info("prefrred agent view properties link clicked");
		softAssert.assertTrue(
				TestUtil.isPageDisplayed("/property-for-sale/residential-real-estate", driver) || TestUtil
						.isPageDisplayed("/property-for-sale/residential-commercial-agricultural-real-estate", driver),
				"popular owner properties - property card sell all failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 23, description = "Verify top localities section properties for sale link", testName = "TC_23", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyTopLocalityCard(Map<String, String> data) throws Exception {
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.clickSrpLogoToMoveHomePage();
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.topLocalityCardClick();
		Thread.sleep(2000);
		TestUtil.waitForPageToLoad(driver);
		reportLogger.info("top localities card");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 24, description = "Verify top localities section - see all link", testName = "TC_24", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyTopLocalityCardSeeAll(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.topLocalityCardSeeAll();

		TestUtil.waitForPageToLoad(driver);
		reportLogger.info("top localities card see all link");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/localities-in-", driver),
				" popular owner properties - property card sell all failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 25, description = "Verify Exclusive Owner Section", testName = "TC_25", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyExclusiveOwnerCard(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.exclusiveOwnerSectionClick();
		Thread.sleep(2000);
		TestUtil.waitForPageToLoad(driver);
		reportLogger.info("top localities card");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/propertyDetails", driver),
				"popular owner properties - property card failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 26, description = "Verify Exclusive Owner Section - see all link", testName = "TC_26", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyExclusiveOwnerCardSeeAll(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.exclusiveOwnerSectionSeeAllClick();

		TestUtil.waitForPageToLoad(driver);
		reportLogger.info("top localities card see all link");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-sale/residential-real-estate", driver),
				" popular owner properties - property card sell all failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 27, description = "Verify Advice & Tools Section", testName = "TC_27", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyAdviceToolSection(Map<String, String> data) throws Exception {

		TestUtil.waitForPageToLoad(driver);

		Map<String, String> toolUrls = MsiteHomepage.clickToolsAndGetLandingUrls(driver);

		for (Map.Entry<String, String> entry : toolUrls.entrySet()) {
			String toolName = entry.getKey();
			String toolUrl = entry.getValue();

			// System.out.println(toolName + " -> " + toolUrl);

			if (toolName.contains("EMI Calculator")) {
				softAssert.assertTrue(toolUrl.contains("/homeloan/emi-calculator"),
						"EMI Calculator URL is missing or incorrect");
			}

			else if (toolName.contains("Interiors Budget Estimator")) {
				softAssert.assertTrue(toolUrl.contains("/home-interior/requirments"),
						"Interiors Budget Estimator URL is missing or incorrect");
			}

			else if (toolName.contains("Best Home Loan Offers")) {
				softAssert.assertTrue(toolUrl.contains("/homeloan/compare-offers"),
						"Best Home Loan Offers URL is missing or incorrect");
			}

			else if (toolName.contains("Certified Property Valuation")) {
				softAssert.assertTrue(toolUrl.contains("/propertyservices/property-valuation"),
						"Certified Property Valuation URL is missing or incorrect");
			}

			else if (toolName.contains("Rates & Trends")) {
				softAssert.assertTrue(toolUrl.contains("/advice/trends"), "Rates & Trends URL is missing or incorrect");
			}
		}

		softAssert.assertAll();

	}

	@Test(priority = 28, description = "Verify #PataBadloLifeBadlo Inspiration Section", testName = "TC_28", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyHomePagePataBadloInspirationSection(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.clickPataBadloBanner();
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		reportLogger.info("Clicked pata badlo banner");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/microsite/lp/patabadlolifebadlo", driver),
				"patabadlolifebadlo card failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 29, description = "Verify Your Real Estate Guide Section", testName = "TC_29", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRealEstateGuideSeeAll(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.realEstateSeeAllClick();

		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(TestUtil.isPageDisplayed("/blog/news-in-", driver),
				"Real Estate Guide Section see all failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 30, description = "Verify industry insight section", testName = "TC_30", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyIndustryInsightSeeAll(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.industryInsightSeeAllClick();

		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(TestUtil.isPageDisplayed("/blog/news-in-", driver),
				"industry insight section see all failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 31, description = "Verify  legal update section ", testName = "TC_31", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyLegalUpdateSeeAll(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.legalUpdateeSeeAllClick();

		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(TestUtil.isPageDisplayed("/blog/news-in-", driver),
				" legal update section see all failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 32, description = "verify postProperty section", testName = "TC_32", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyPostPropertyCTA(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.postProprtyBannerCtaClick();

		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(TestUtil.isPageDisplayed("https://post.magicbricks.com", driver),
				" post property lading failed");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 33, description = "Verify  Property Snapshot Section", testName = "TC_33", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyPropertySnapshotSection(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);

		String cityName = MsiteHomepage.propertySnapshotCityChange();

		TestUtil.waitForPageToLoad(driver);

		String currentUrl = driver.getCurrentUrl();
		System.out.println("currentUrlcurrentUrlcurrentUrl" + currentUrl);
		softAssert.assertTrue(currentUrl.contains(cityName));
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 34, description = "Verify Property Options in <City name> - Buy", testName = "TC_34", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyPropertySnapshotBuyUrls(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(MsiteHomepage.propertySnapshotBuyUrls(), " property snapshot buy url has issues");
	}

	@Test(priority = 35, description = "Verify Property Options in <City name> - Rent", testName = "TC_35", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyPropertySnapshotRentUrls(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(MsiteHomepage.propertySnapshotRentUrls(), " property snapshot rent url has issues");
	}

	@Test(priority = 36, description = "Verify residential projects in top 8 cities", testName = "TC_36", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyResidentialProjects(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(MsiteHomepage.residentialProjectTop8SectionURL(),
				" residential Project Top8 Section url has issues");
	}

	@Test(priority = 37, description = "Verify Recommended for You section - Top Blogs", testName = "TC_37", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRecommendedForYouUrls(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(MsiteHomepage.recommendedForYouUrls(), " recommendedForYou url has issues");
	}

	@Test(priority = 38, description = "Verify Area calculator section", testName = "TC_38", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyAreaCalculatorUrls(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(MsiteHomepage.areaCalculatorUrls(), " area calculator url has issues");
	}

	@Test(priority = 39, description = "Verify time now link availability and landing", testName = "TC_39", groups = {
			"P1" })
	public void verifytimesNowLink() throws Exception {

		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(MsiteHomepage.moreFromNetworkLink(), " area calculator url has issues");
	}

	@Test(priority = 40, description = "Verify google play store button availability and landing", testName = "TC_40", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyPlayStoreLink(Map<String, String> data) throws Exception {

		TestUtil.waitForPageToLoad(driver);

		MsiteHomepage.clickPlayStore();
		Thread.sleep(2000);
		TestUtil.waitForPageToLoad(driver);
		TabSwitch.tabswitchchild();
		reportLogger.info("landing on new page");

		String currentUrl = driver.getCurrentUrl();
		softAssert.assertTrue(currentUrl.contains(
				"https://play.google.com/store/apps/details?id=com.timesgroup.magicbricks&referrer=utm_source=MobileAppBanner"),
				"landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 41, description = "Verify Facebook button availability and landing", testName = "TC_41", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyFacebookLink(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.clickFacebook();
		TabSwitch.tabswitchchild();
		reportLogger.info("Landing on Facebook page");

		String currentUrl = driver.getCurrentUrl();
		softAssert.assertTrue(currentUrl.contains("https://www.facebook.com/magicbricks"),
				"Landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 42, description = "Verify Twitter button availability and landing", testName = "TC_42", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyTwitterLink(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.clickTwitter();
		TabSwitch.tabswitchchild();
		reportLogger.info("Landing on Twitter page");

		String currentUrl = driver.getCurrentUrl();
		softAssert.assertTrue(currentUrl.contains("https://x.com/magicbricks"), "Landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 43, description = "Verify LinkedIn button availability and landing", testName = "TC_43", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyLinkedInLink(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.clickLinkedIn();
		TabSwitch.tabswitchchild();
		reportLogger.info("Landing on LinkedIn page");

		String currentUrl = driver.getCurrentUrl();
		softAssert.assertTrue(currentUrl.contains("https://in.linkedin.com/company/magicbricks"),
				"Landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 44, description = "Verify Instagram button availability and landing", testName = "TC_44", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyInstagramLink(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.clickInstagram();
		TabSwitch.tabswitchchild();
		reportLogger.info("Landing on Instagram page");
		softAssert.assertTrue(driver.getCurrentUrl().contains("https://www.instagram.com/magicbricks_official/"),
				"Landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 45, description = "Verify properties in India", testName = "TC_45", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyPropertiesInIndiaLinks(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(MsiteHomepage.propertiesInIndiaLink(), " propties In India Link has issues");
	}

	@Test(priority = 46, description = "Verify Bottom Navigation Bar Visibility- Home Icon", testName = "TC_46", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyHomeIconBottomNavigation(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(MsiteHomepage.searchIconBottomTray(), "home icon is redirecting to different url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 47, description = "Verify Bottom Navigation Bar Visibility- Search Icon", testName = "TC_47", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifySearchIconBottomNavigation(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(MsiteHomepage.searchIconBottomTray(), "search icon failed to open search page");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/mbsrp/homesearchfilter", driver), "search page url mismatch");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 48, description = "Verify Bottom Navigation Bar Visibility- Shortilist Icon", testName = "TC_48", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyShortlistIconBottomTrayNavigation(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.shortlistIconBottomTray();
		softAssert.assertTrue(TestUtil.isPageDisplayed("https://accounts.magicbricks.com/userauth/login", driver),
				"search page url mismatch");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 49, description = "Verify Bottom Navigation Bar Visibility- Propworth Icon", testName = "TC_49", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyPropworthIconBottomTrayNavigation(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.propWorthIconBottomTray();
		softAssert.assertTrue(TestUtil.isPageDisplayed("/propworth", driver), "propWorth url mismatch");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 50, description = "Verify Bottom Navigation Bar Visibility- MbPrime Icon", testName = "TC_50", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyMbPrimeIconBottomTrayNavigation(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.primeIconBottomTray();
		//TabSwitch.setMainWindowHandle();
		//TabSwitch.switchToChildTab();
	
		//Thread.sleep(5000);
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		//TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(TestUtil.isPageDisplayed("https://www.magicbricks.com/mbprime/primePackages", driver),
				"Landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 51, description = "Verify search tray after scrolling down ", testName = "TC_51", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyFloatingSearchTray(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);

		MsiteHomepage.floatingSearchBarClick();
		softAssert.assertTrue(TestUtil.isPageDisplayed("/mbsrp/homesearchfilter", driver), "search page url mismatch");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();

	}

	@Test(priority = 52, description = "Verify floating open app", testName = "TC_52", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyFloatingOpenApp(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);

		MsiteHomepage.floatingOpenappClick();
		softAssert.assertTrue(TestUtil.isPageDisplayed("mbutility/deferredDeepLinkApp", driver),
				"search page url mismatch");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();

	}

	@Test(priority = 53, description = "Verify New Projects in India links", testName = "TC_53", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyNewProjectsInIndiaLinks(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(MsiteHomepage.newProjectsInIndiaLink(), " new Projects In India Link has issues");
	}

	@Test(priority = 54, description = "Verify Home Loan Service Navigation", testName = "TC_54", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyHomeLoanQuickLinks(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(MsiteHomepage.homeLoanUrls(), " homeloan url has issues");
	}

	@Test(priority = 55, description = "Verify Home Interior Service Navigation", testName = "TC_55", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyHomeInteriorLinks(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(MsiteHomepage.homeInteriorUrls(), " home interior url has issues");
	}

	@Test(priority = 56, description = "Verify Sitemap Link Navigation", testName = "TC_56", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifySitemapLinkNavigation(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.clickOnSiteMap();
		TabSwitch.tabswitchchild();
		reportLogger.info("footer section: Clicked on site map link");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/sitemap.html", driver), "Site map page not opened");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 57, description = "Verify Privacy Policy Link Navigation", testName = "TC_57", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyPrivacyPolicyLinkNavigation(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.clickOnPrivacyPolicy();
		TabSwitch.tabswitchchild();
		reportLogger.info("Footer section: Clicked on Privacy Policy link");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/privacy-policy.html", driver),
				"Privacy Policy page not opened");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 58, description = "Verify Terms Link Navigation", testName = "TC_58", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyTermsLinkNavigation(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.clickOnTerms();
		TabSwitch.tabswitchchild();
		reportLogger.info("Footer section: Clicked on Terms link");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/terms.html", driver), "Terms page not opened");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 59, description = "Verify Help Centre Link Navigation", testName = "TC_59", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyHelpCentreLinkNavigation(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.clickOnHelpCentre();
		TabSwitch.tabswitchchild();
		reportLogger.info("Footer section: Clicked on Help Centre link");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/help", driver), "Help Centre page not opened");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 60, description = "Verify Blog Link Navigation", testName = "TC_60", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyBlogLinkNavigation(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.clickOnBlog();
		TabSwitch.tabswitchchild();
		reportLogger.info("Footer section: Clicked on Blog link");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/blog", driver), "Blog page not opened");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 61, description = "Verify Testimonials Link Navigation", testName = "TC_61", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyTestimonialsLinkNavigation(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.clickOnTestimonials();
		TabSwitch.tabswitchchild();
		reportLogger.info("Footer section: Clicked on Testimonials link");
		softAssert.assertTrue(TestUtil.isPageDisplayed("https://property.magicbricks.com/testimonials/testimonials.htm", driver), "Testimonials page not opened");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 62, description = "Verify Whistle Blower Link Navigation", testName = "TC_62", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyWhistleBlowerLinkNavigation(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.clickOnWhistleBlower();
		TabSwitch.tabswitchchild();
		reportLogger.info("Footer section: Clicked on Whistle Blower link");
		softAssert.assertTrue(TestUtil.isPageDisplayed("https://property.magicbricks.com/terms/whistle-blower-policy.html", driver),
				"Whistle Blower page not opened");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 63, description = "Verify Careers Link Navigation", testName = "TC_63", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyCarrersLinkNavigation(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.clickOnCarrers();
		TabSwitch.tabswitchchild();
		reportLogger.info("Footer section: Clicked on Careers link");
		softAssert.assertTrue(TestUtil.isPageDisplayed("https://www.magicbricks.com/careers", driver), "Careers page not opened");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 64, description = "Verify Unsubscribe Link Navigation", testName = "TC_64", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyUnsubscribeLinkNavigation(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.clickOnUnsubscribe();
		TabSwitch.tabswitchchild();
		reportLogger.info("Footer section: Clicked on Unsubscribe link");
		softAssert.assertTrue(TestUtil.isPageDisplayed("https://www.magicbricks.com/mbutility/unSubEmail", driver), "Unsubscribe page not opened");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 65, description = "Verify Sales Enquiry Link Navigation", testName = "TC_65", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifySalesEnquiryLinkNavigation(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.clickOnSalesEnquiry();
		TabSwitch.tabswitchchild();
		reportLogger.info("Footer section: Clicked on Sales Enquiry link");
		softAssert.assertTrue(TestUtil.isPageDisplayed("https://www.magicbricks.com/contactUs", driver), "Sales Enquiry page not opened");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 66, description = "Verify Buy Services Link Navigation", testName = "TC_66", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyBuyServicesLinkNavigation(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.clickOnBuyServices();
		TabSwitch.tabswitchchild();
		reportLogger.info("Footer section: Clicked on Buy Services link");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/advertise-with-us", driver), "Buy Services page not opened");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 67, description = "Verify that in the Buy → Popular Choices section of the side menu, all links are clickable.	Ready to move link ", testName = "TC_67", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyBuyReadyToMoveSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuBuy("Ready to move"); // BUY popular choice
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Ready to Move Flats in "), "text mismatch on srp");

		softAssert.assertTrue(TestUtil.isPageDisplayed("/ready-to-move-flats-in-", driver),
				"landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 68, description = "Verify that in the Buy → Popular Choices section of the side menu, all links are clickable.	Owner Properties", testName = "TC_68", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyBuyOwnerPropertiesSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuBuy("Owner Properties"); // BUY popular choice
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Owner Properties for Sale"), "text mismatch on srp");

		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-sale/residential-real-estate", driver),
				"landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 69, description = "Verify that in the Buy → Popular Choices section of the side menu, all links are clickable.	Budget Homes", testName = "TC_69", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyBuyBudgetHomesSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuBuy("Budget Homes"); // BUY popular choice
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Affordable Flats in")
				&& MsiteHomepage.getSrpText().contains("for Sale"), "srp text mismatch");

		softAssert.assertTrue(TestUtil.isPageDisplayed("/low-budget-flats-for-sale-in-", driver),
				"landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 70, description = "Verify that in the Buy → Popular Choices section of the side menu, all links are clickable.	New projects", testName = "TC_70", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyBuyNewProjectsSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuBuy("Newly Launched"); // BUY popular choice
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/new-projects", driver), "landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 71, description = "Verify that in the Buy → Popular Choices section of the side menu, all links are clickable.	Premium homes", testName = "TC_71", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyBuyPremiumHomesSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuBuy("Premium Homes"); // BUY popular choice
		TestUtil.waitForPageToLoad(driver);
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-sale-rent-in-", driver),
				"landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 72, description = "Verify that in the Buy → Property Types section of the side menu, all links are clickable.	Flat", testName = "TC_72", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyBuyFlatSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuBuy("Flats in"); // BUY Property Types
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Flats for Sale in"), "text mismatch on srp");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/flats-in-", driver), "landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 73, description = "Verify that in the Buy → Property Types section of the side menu, all links are clickable. House", testName = "TC_73", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyBuyHouseSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuBuy("House for sale in"); // BUY Property Types
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "SRP page has no search results");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("House for Sale in"), "Text mismatch on SRP");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/independent-house-for-sale-in-", driver),
				"Landing page has incorrect URL");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 74, description = "Verify that in the Buy → Property Types section of the side menu, all links are clickable. Villa", testName = "TC_74", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyBuyVillaSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuBuy("Villa in"); // BUY Property Types
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "SRP page has no search results");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Villas for Sale in"), "Text mismatch on SRP");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/villa-for-sale", driver), "Landing page has incorrect URL");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 75, description = "Verify that in the Buy → Property Types section of the side menu, all links are clickable. Plot", testName = "TC_75", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyBuyPlotSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuBuy("Plot"); // BUY Property Types
		TestUtil.waitForPageToLoad(driver);
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "SRP page has no search results");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Plots for Sale in"), "Text mismatch on SRP");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-sale/residential-real-estate", driver),
				"Landing page has incorrect URL");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 76, description = "Verify that in the Buy → Property Types section of the side menu, all links are clickable. Office Space", testName = "TC_76", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyBuyOfficeSpaceSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuBuy("Office Space"); // BUY Property Types
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-sale/commercial-real-estate", driver),
				"Landing page has incorrect URL");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 77, description = "Verify that in the Buy → Property Types section of the side menu, all links are clickable. Commercial Space", testName = "TC_77", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyBuyCommercialSpaceSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuBuy("Commercial Shop"); // BUY Property Types
		TestUtil.waitForPageToLoad(driver);
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-sale/commercial-real-estate", driver),
				"Landing page has incorrect URL");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 78, description = "Verify that in the Buy → Budget section of the side menu, all links are clickable. Under ₹ 50 Lac", testName = "TC_78", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyBuyUnder50LacSideMenu(Map<String, String> data) throws Exception {
		MsiteHomepage.getSideMenuBuy("Under ₹ 50 Lac"); // BUY Budget
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "SRP page has no search results");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Properties for Sale in"), "Text mismatch on SRP");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-sale/residential-commercial-real-estate", driver),
				"Landing page has incorrect URL");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		srpPage.validateSrpCardRange("0", "50 Lac");
		softAssert.assertAll();
	}

	@Test(priority = 79, description = "Verify that in the Buy → Budget section of the side menu, all links are clickable. ₹ 50 Lac - ₹ 1 Cr", testName = "TC_79", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyBuy50LacTo1CrSideMenu(Map<String, String> data) throws Exception {
		MsiteHomepage.getSideMenuBuy("₹ 50 Lac - ₹ 1 Cr"); // BUY Budget
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "SRP page has no search results");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Properties for Sale in"), "Text mismatch on SRP");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-sale/residential-commercial-real-estate", driver),
				"Landing page has incorrect URL");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		srpPage.validateSrpCardRange("50 Lac", "1 cr");
		softAssert.assertAll();
	}

	@Test(priority = 80, description = "Verify that in the Buy → Budget section of the side menu, all links are clickable. ₹ 1 Cr - ₹ 1.5 Cr", testName = "TC_80", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyBuy1CrTo15CrSideMenu(Map<String, String> data) throws Exception {

		MsiteHomepage.getSideMenuBuy("₹ 1 Cr - ₹ 1.5 Cr"); // BUY Budget
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "SRP page has no search results");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Properties for Sale in"), "Text mismatch on SRP");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-sale/residential-commercial-real-estate", driver),
				"Landing page has incorrect URL");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		srpPage.validateSrpCardRange("1 cr", "1.5 cr");
		softAssert.assertAll();
	}

	@Test(priority = 81, description = "Verify that in the Buy → Budget section of the side menu, all links are clickable. Above ₹ 1.5 Cr", testName = "TC_81", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyBuyAbove15CrSideMenu(Map<String, String> data) throws Exception {

		MsiteHomepage.getSideMenuBuy("Above ₹ 1.5 Cr"); // BUY Budget
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "SRP page has no search results");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Properties for Sale in"), "Text mismatch on SRP");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-sale/residential-commercial-real-estate", driver),
				"Landing page has incorrect URL");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		srpPage.validateSrpCardRange("1.5 cr", "100 cr");
		softAssert.assertAll();
	}

	@Test(priority = 82, description = "Verify that in the Buy → Explore section of the side menu, all links are clickable. Localities", testName = "TC_82", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyBuyLocalitiesSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuBuy("Localities in"); // BUY Explore
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/localities-in-", driver), "Landing page has incorrect URL");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 83, description = "Verify that in the Buy → Explore section of the side menu, all links are clickable. Projects", testName = "TC_83", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyBuyProjectsSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuBuy("Projects in"); // BUY Explore
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/new-projects-", driver), "Landing page has incorrect URL");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 84, description = "Verify that in the Buy → Explore section of the side menu, all links are clickable. Find an Agent", testName = "TC_84", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyBuyFindAgentSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuBuy("Find an Agent"); // BUY Explore
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/Real-estate-property-top-agents/agent-in-", driver),
				"Landing page has incorrect URL");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 85, description = "Verify that in the Buy → Explore section of the side menu, all links are clickable. Home Interiors", testName = "TC_85", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyBuyHomeInteriorsSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuBuy("Home Interiors"); // BUY Explore
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/home-interiors", driver), "Landing page has incorrect URL");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 86, description = "Verify that in the Buy → Buying Tools section of the side menu, all links are clickable. Propworth", testName = "TC_86", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyBuyPropworthSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuBuy("PropWorth"); // BUY Buying Tools
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/propworth/", driver), "Landing page has incorrect URL");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 87, description = "Verify that in the Buy → Buying Tools section of the side menu, all links are clickable. Rate and Trends", testName = "TC_87", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyBuyRatesTrendsSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuBuy("Rates & Trends"); // BUY Buying Tools
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/advice/trends", driver),
				"Landing page has incorrect URL");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 88, description = "Verify that in the Buy → Buying Tools section of the side menu, all links are clickable. Buy Vs Rent", testName = "TC_88", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyBuyVsRentSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuBuy("Buy vs Rent"); // BUY Buying Tools
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/buy-rent-calculator-financial-advice", driver),
				"Landing page has incorrect URL");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 89, description = "Verify that in the Buy → Buying Tools section of the side menu, all links are clickable. Tips and Guide", testName = "TC_89", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyBuyTipsGuideSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.getSrpSideMenuBuy("Tips and Guides"); // BUY Buying Tools
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/advice", driver), "Landing page has incorrect URL");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 90, description = "Verify that in the Rent →Popular choice section of the side menu, all links are clickable.	Owner Properties", testName = "TC_90", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentOwnerPropertiesSideMenu(Map<String, String> data) throws Exception {

		MsiteHomepage.getSideMenuRent("Owner Properties"); // Rent Popular Choice
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Owner Properties for Rent in"),
				"text mismatch on srp");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-rent/residential-real-estate", driver),
				"landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 91, description = "Verify that in the Rent →Popular choice section of the side menu, all links are clickable. Verified Properties", testName = "TC_91", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentVerifiedPropertiesSideMenu(Map<String, String> data) throws Exception {

		MsiteHomepage.getSideMenuRent("Verified Properties"); // Rent Popular Choice
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("verified Properties for Rent in"),
				"text mismatch on srp");

		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-rent/residential-real-estate", driver),
				"landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");

		softAssert.assertAll();
	}

	@Test(priority = 92, description = "Verify that in the Rent →Popular choice section of the side menu, all links are clickable. Furnished Homes", testName = "TC_92", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentFurnishedHomesSideMenu(Map<String, String> data) throws Exception {

		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuRent("Furnished Homes"); // Rent Popular Choice
		TestUtil.waitForPageToLoad(driver);

		
		softAssert.assertTrue(TestUtil.isPageDisplayed("/furnished-flats-for-rent-in-", driver),
				"landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... Something is missing", driver), "Page 404");
		
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Fully Furnished Flats for Rent in"),
				"text mismatch on srp");


		softAssert.assertAll();
	}

	@Test(priority = 93, description = "Verify that in the Rent →Popular choice section of the side menu, all links are clickable. Bachelor Friendly Homes", testName = "TC_93", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentBachelorFriendlyHomesSideMenu(Map<String, String> data) throws Exception {

		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuRent("Bachelor Friendly Homes"); // Rent Popular Choice

		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);

		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Properties for Rent in"), "text mismatch on srp");

		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-rent/residential-real-estate", driver),
				"landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");

		softAssert.assertAll();
	}

	@Test(priority = 94, description = "Verify that in the Rent →Popular choice section of the side menu, all links are clickable. Immediately Available", testName = "TC_94", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentImmediatelyAvailableSideMenu(Map<String, String> data) throws Exception {

		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuRent("Immediately Available"); // Rent Popular Choice

		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);

		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Flats for Rent in"), "text mismatch on srp");

		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-rent/residential-real-estate", driver),
				"landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");

		softAssert.assertAll();
	}

	@Test(priority = 95, description = "Verify that in the Rent →PropertyTypes section of the side menu, all links are clickable. Flat", testName = "TC_95", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentFlatSideMenu(Map<String, String> data) throws Exception {

		MsiteHomepage.getSideMenuRent("Flat for rent in");
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Flats for Rent in"), "text mismatch on srp");

		softAssert.assertTrue(TestUtil.isPageDisplayed("/flats-for-rent-in-", driver),
				"landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");

		softAssert.assertAll();
	}

	@Test(priority = 96, description = "Verify that in the Rent →PropertyTypes section of the side menu, all links are clickable. House", testName = "TC_96", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentHouseSideMenu(Map<String, String> data) throws Exception {

		MsiteHomepage.getSideMenuRent("House for rent in");
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("House for Rent in"), "text mismatch on srp");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/independent-house-for-rent-in-", driver),
				"landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 97, description = "Verify that in the Rent →PropertyTypes section of the side menu, all links are clickable. Villa", testName = "TC_97", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentVillaSideMenu(Map<String, String> data) throws Exception {

		MsiteHomepage.getSideMenuRent("Villa for rent in");
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Villas for Rent"), "text mismatch on srp");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/villa-for-rent-in-", driver),
				"landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 98, description = "Verify that in the Rent →PropertyTypes section of the side menu, all links are clickable. PG", testName = "TC_98", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentPGSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuRent("PG");
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-rent/residential-paying-guest", driver),
				"landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 99, description = "Verify that in the Rent →PropertyTypes section of the side menu, all links are clickable. Office Space", testName = "TC_99", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentOfficeSpaceSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuRent("Office Space");
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Commercial Properties for Rent in"),
				"text mismatch on srp");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-rent/commercial-real-estate", driver),
				"landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 100, description = "Verify that in the Rent →PropertyTypes section of the side menu, all links are clickable. Commercial Space", testName = "TC_100", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentCommercialSpaceSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuRent("Commercial Shop");
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Commercial Properties for Rent in"),
				"text mismatch on srp");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-rent/commercial-real-estate", driver),
				"landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 101, description = "Verify that in the Rent →PropertyTypes section of the side menu, all links are clickable. Coworking Space", testName = "TC_101", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentCoworkingSpaceSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.clickSrpLogoToMoveHomePage();
		MsiteHomepage.getSideMenuRent("Coworking Space");
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Coworking"), "text mismatch on srp");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/commercial-real-estate/coworking", driver),
				"landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 102, description = "Verify that in the Rent →PropertyTypes section of the side menu, all links are clickable. Coliving Space", testName = "TC_102", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentColivingSpaceSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuRent("Coliving Space");
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Coliving"), "text mismatch on srp");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/coliving-space", driver), "landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 103, description = "Verify that in the Rent →PropertyTypes section of the side menu, all links are clickable. Student Hostel", testName = "TC_103", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentStudentHostelSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuRent("Student Hostel");
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Student Hostel"), "text mismatch on srp");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/student-hostel", driver), "landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 104, description = "Verify that in the Rent →PropertyTypes section of the side menu, all links are clickable. Luxury PG", testName = "TC_104", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentLuxuryPGSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuRent("Luxury PG");
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Luxury PG"), "text mismatch on srp");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/luxury-pg", driver), "landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 105, description = "Verify that in the Rent →Budget section of the side menu, all links are clickable. under 10k", testName = "TC_105", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentBudgetUnder10kSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuRent("Under ₹ 10,000");
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);

		srpPage.validateSrpCardRange("0", "10 k");
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Properties for Rent in"), "text mismatch on srp");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-rent/residential-real-estate", driver),
				"landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 106, description = "Verify that in the Rent →Budget section of the side menu, all links are clickable. 10 to 15", testName = "TC_106", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentBudget10to15SideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuRent("₹ 10,000 - ₹ 15,000");
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);

		srpPage.validateSrpCardRange("10 k", "15 k");
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Properties for Rent"), "text mismatch on srp");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-rent", driver), "landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 107, description = "Verify that in the Rent →Budget section of the side menu, all links are clickable. 15 to 25", testName = "TC_107", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentBudget15to25SideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuRent("₹ 15,000 - ₹ 25,000");
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		srpPage.validateSrpCardRange("15 k", "25 k");
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Properties for Rent"), "text mismatch on srp");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-rent", driver), "landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 108, description = "Verify that in the Rent →Budget section of the side menu, all links are clickable. 25 above", testName = "TC_108", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentBudget25AboveSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuRent("₹ 25,000 & above");
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		srpPage.validateSrpCardRange("25 k", "10 Cr");
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Properties for Rent"), "text mismatch on srp");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-rent", driver), "landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 109, description = "Verify that in the Rent →Explore section of the side menu, all links are clickable. Localities", testName = "TC_109", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentLocalitiesSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuRent("Localities in");
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/localities-in", driver), "landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 110, description = "Verify that in the Rent →Explore section of the side menu, all links are clickable. Buy Vs rent", testName = "TC_110", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentBuyVsRentSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuRent("Buy Vs Rent");
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/advice/buy-rent-calculator-financial-advice", driver),
				"landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 111, description = "Verify that in the Rent →Explore section of the side menu, all links are clickable. Find an Agent", testName = "TC_111", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentFindAnAgentSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuRent("Top Agent");
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/Real-estate-property-top-agents/agent-in-", driver),
				"landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 112, description = "Verify that in the Rent →Explore section of the side menu, all links are clickable. Share Requirement", testName = "TC_112", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentShareRequirementSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuRent("Share Requirement");
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/share-requirement", driver), "landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	//section removed from production
	/*@Test(priority = 113, description = "Verify that in the Rent →Explore section of the side menu, all links are clickable. Property Service", testName = "TC_113", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentPropertyServiceSideMenu(Map<String, String> data) throws Exception {

		MsiteHomepage.getSideMenuRent("Property Service");

		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-services", driver), "landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 114, description = "Verify that in the Rent →Explore section of the side menu, all links are clickable. Rent Agreement", testName = "TC_114", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentAgreementSideMenu(Map<String, String> data) throws Exception {

		MsiteHomepage.getSideMenuRent("Rent Agreement");

		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/rentalagreement/index.html", driver),
				"landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	} */

	@Test(priority = 115, description = "Verify that in the Sell →For Owner section of the side menu, all links are clickable. Post Property", testName = "TC_115", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifySellPostPropertySideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuRent("Post Property");
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("post.magicbricks.com", driver),
				"landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 116, description = "Verify that in the Sell →For Owner section of the side menu, all links are clickable. My Dashboard", testName = "TC_116", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifySellMyDashboardSideMenu(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.getSideMenuRent("My Dashboard");
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/myMagicBox", driver), "landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 117, description = "Verify Collection Count+properties listed for you card", testName = "TC_117", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyPropertyCard(Map<String, String> data) throws Exception {

		MsiteHomepage.searchOnMsite(data.get("CityName"));

		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Flats for Sale in " + data.get("CityName")),
				"city name mismatch");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		MsiteHomepage.clickSrpLogoToMoveHomePage();

		MsiteHomepage.becozYouSearchedCard();
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Flats for Sale in " + data.get("CityName")),
				"city name mismatch");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	@Test(priority = 118, description = "Verify Collection  #PataBadloLifeBadlo card", testName = "TC_118", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyPtaBadloCardReturnJourney(Map<String, String> data) throws Exception {

		MsiteHomepage.searchOnMsite(data.get("CityName"));

		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Flats for Sale in " + data.get("CityName")),
				"city name mismatch");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		MsiteHomepage.clickSrpLogoToMoveHomePage();

		MsiteHomepage.clickPtabadloCard();
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/microsite/lp/patabadlolifebadlo", driver),
				"landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();

	}

	@Test(priority = 119, description = "Verify collection top hand picked projects for you", testName = "TC_119", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyHandPickedCard(Map<String, String> data) throws Exception {

		MsiteHomepage.searchOnMsite(data.get("CityName"));

		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Flats for Sale in " + data.get("CityName")),
				"city name mismatch");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		MsiteHomepage.clickSrpLogoToMoveHomePage();

		MsiteHomepage.clickhandPickedProject();
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/new-projects", driver), "landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();

	}

	@Test(priority = 120, description = "Verify popular exclusive  owner properties - property card", testName = "TC_120", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyExclusiveCard(Map<String, String> data) throws Exception {

		MsiteHomepage.searchOnMsite(data.get("CityName"));

		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Flats for Sale in " + data.get("CityName")),
				"city name mismatch");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		MsiteHomepage.clickSrpLogoToMoveHomePage();

		MsiteHomepage.clickexclusiveOwnerCard();
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Flats for Sale in " + data.get("CityName")),
				"city name mismatch");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-sale/residential-real-estate", driver),
				"landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();

	}

	@Test(priority = 121, description = "Verify  card in trending in <city name > section", testName = "TC_121", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyTredingInCity(Map<String, String> data) throws Exception {

		MsiteHomepage.searchOnMsite(data.get("CityName"));

		MsiteHomepage.clickSrpLogoToMoveHomePage();
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(MsiteHomepage.seeAllTrendTitle().contains("Trending in " + data.get("CityName")),
				"Tredning in city title mismatch");

		softAssert.assertTrue(MsiteHomepage.trendingInCity() > 0, "treding in city section has no cards");
		TabSwitch.tabswitchchild();

		softAssert.assertTrue(TestUtil.isPageDisplayed("/propertyDetails", driver), "landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 122, description = "Verify trending properties properties section - see all link", testName = "TC_122", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyTredingInCityDeatils(Map<String, String> data) throws Exception {

		MsiteHomepage.searchOnMsite(data.get("CityName"));
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Flats for Sale in " + data.get("CityName")),
				"city name mismatch");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		MsiteHomepage.clickSrpLogoToMoveHomePage();

		MsiteHomepage.clickexclusiveOwnerCard();
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Flats for Sale in " + data.get("CityName")),
				"city name mismatch");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-sale/residential-real-estate", driver),
				"landing page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();

	}

	@Test(priority = 123, description = "Verify Multiple Searches (City, Locality, Suburb, Project)", testName = "TC_123", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyMultipleSearchRent(Map<String, String> data) throws Exception {

		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count CITY SEARCH");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		MsiteHomepage.openSearchScreenFromSrp();

		MsiteHomepage.searchOnMsite(data.get("LocalityName"), true);
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count LOCALITY SEARCH");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		MsiteHomepage.openSearchScreenFromSrp();

		MsiteHomepage.searchOnMsite(data.get("SuburbName"), true);
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count SUBURB SEARCH");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		MsiteHomepage.openSearchScreenFromSrp();

		MsiteHomepage.searchOnMsite(data.get("ProjectName"), true);
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count PROJECT SEARCH");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();
	}

	@Test(priority = 124, description = "Verify default Search (Rent)", testName = "TC_124", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentTabSearch(Map<String, String> data) throws Exception {

		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count CITY SEARCH");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Flats for Rent in " + data.get("CityName")),
				"city name mismatch");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		MsiteHomepage.openSearchScreenFromSrp();

		softAssert.assertAll();
	}

	@Test(priority = 125, description = "Verify Search with Budget Filter", testName = "TC_125", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentSearchWithBudget(Map<String, String> data) throws Exception {

		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.clickOnSearchBar();
		MsiteHomepage.selectBudget("10000", "15000");
		MsiteHomepage.viewSearchResultClick();
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count CITY SEARCH");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Flats for Rent in " + data.get("CityName")),
				"city name mismatch");
		srpPage.validateSrpCardRange("10000", "15000");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();
	}

	@Test(priority = 126, description = "Verify Search with Property Type Filter and with BHK Filterand budgetr", testName = "TC_126", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentSearchWithProTypeAndBhk(Map<String, String> data) throws Exception {

		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.clickOnSearchBar();
		MsiteHomepage.selectBudget("10000", "50000");
		softAssert.assertTrue(MsiteHomepage.PropType(), "flat and huse villa are not preselected");
		MsiteHomepage.selectBHK("2");
		MsiteHomepage.viewSearchResultClick();
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count CITY SEARCH");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Residential Properties for Rent in"),
				"city name mismatch");
		srpPage.validateSrpCardRange("10000", "15000");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();
	}

	@Test(priority = 127, description = "Verify Owner properties collection  with count", testName = "TC_127", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRenttabOwnerPropCard(Map<String, String> data) throws Exception {

		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.ownerProperties();

		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count CITY SEARCH");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Flats for rent in")
				&& MsiteHomepage.getSrpText().contains("without brokerage"), "srp text mismatch");
		softAssert.assertTrue(MsiteHomepage.isOwnerFilterSelected(), "owner filter is not selected");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();
	}

	@Test(priority = 128, description = "Verify immediately available with count", testName = "TC_128", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRenttabImmediateltAvailCard(Map<String, String> data) throws Exception {

		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.immediatelyAvailable();
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count CITY SEARCH");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Flats for Rent in"), "srp text mismatch");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		MsiteHomepage.clickSortFilter();
		softAssert.assertTrue(MsiteHomepage.checkImmediatleyCheckBoxSelection(),
				"immediately available checkbox is not selected");

		softAssert.assertAll();
	}

	@Test(priority = 129, description = "Verify #PataBadloLifeBadlo Section", testName = "TC_129", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRenttabPtaBadloCard(Map<String, String> data) throws Exception {

		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.pataBadloCard();
		TabSwitch.tabswitchchild();
		softAssert.assertTrue(TestUtil.isPageDisplayed("/microsite/lp/patabadlolifebadlo", driver),
				"patabadlolifebadlo card failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 130, description = "Verify furnished properties collection", testName = "TC_130", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRenttabFurnishPropCard(Map<String, String> data) throws Exception {

		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.furnishedProp();
		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count CITY SEARCH");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/furnished-flats-for-rent-in-", driver),
				"landing url has issue");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Fully Furnished Flats for Rent in"),
				"srp text mismatch");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		MsiteHomepage.clickSortFilter();
		softAssert.assertTrue(MsiteHomepage.checkFurnishingCheckBoxSelection(),
				"immediately available checkbox is not selected");

		softAssert.assertAll();
	}

	@Test(priority = 131, description = "Verify popular owner properties - property card", testName = "TC_131", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentTabPopularOwnerProprtyCard(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.popularOnwerPropCardClick();
		Thread.sleep(2000);
		TestUtil.waitForPageToLoad(driver);
		reportLogger.info("popular owner property card");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/propertyDetails", driver),
				"popular owner properties - property card failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 132, description = "Verify popular owner properties section - see all link", testName = "TC_132", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentTabPopularOwnerSectionSeeAll(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.popularOwnerPropCardSeeAll();

		TestUtil.waitForPageToLoad(driver);
		reportLogger.info("popular owner property card see all link");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-rent/residential-real-estate", driver),
				" popular owner properties - property card sell all failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 133, description = "Verify Fresh properties section  - property card", testName = "TC_133", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentTabFreshPropCard(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.freshPropCardClick();
		Thread.sleep(2000);
		TestUtil.waitForPageToLoad(driver);
		reportLogger.info("popular owner property card");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/propertyDetails", driver),
				"popular owner properties - property card failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 134, description = "Verify Fresh properties section  - see all link", testName = "TC_134", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentTabFreshPropSeeAll(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.freshPropCardSeeAll();

		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-rent/residential-real-estate", driver),
				" fresh prop casd see all has issue in url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 135, description = "Verify Exclusive Owner Section", testName = "TC_135", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentTabExclusiveOwnerCard(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.exclusiveOwnerSectionClick();
		Thread.sleep(2000);
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(TestUtil.isPageDisplayed("/propertyDetails", driver),
				"popular owner properties - property card failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 136, description = "Verify Exclusive Owner Section - see all link", testName = "TC_136", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentTabExclusiveOwnerCardSeeAll(Map<String, String> data) throws Exception {
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.exclusiveOwnerSectionSeeAllClick();

		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-rent/residential-real-estate", driver),
				" popular owner properties - property card sell all failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 137, description = "Verify count+ properties listed for you", testName = "TC_137", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentContinueLAstSearch(Map<String, String> data) throws Exception {
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.searchOnMsite(data.get("CityName"));

		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Flats for Rent in " + data.get("CityName")),
				"city name mismatch");

		MsiteHomepage.clickSrpLogoToMoveHomePage();

		int count = MsiteHomepage.clickOnContinueLastSearch();
		softAssert.assertTrue(MsiteHomepage.getSearchCount() >= count,
				"srp page count not matching to continue last search card count");

		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-rent/residential-real-estate", driver),
				"pta badlo page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();

	}

	@Test(priority = 138, description = "Verify Collection  #PataBadloLifeBadlo card", testName = "TC_138", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentPtaBadloCardReturnJourney(Map<String, String> data) throws Exception {
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.searchOnMsite(data.get("CityName"));

		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Flats for Rent in " + data.get("CityName")),
				"city name mismatch");

		MsiteHomepage.clickSrpLogoToMoveHomePage();

		MsiteHomepage.clickPtabadloCard();
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/microsite/lp/patabadlolifebadlo", driver),
				"pta badlo page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();

	}

	@Test(priority = 139, description = "Verify count+ properties listed for you", testName = "TC_139", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentOwnerPropCard(Map<String, String> data) throws Exception {
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.searchOnMsite(data.get("CityName"));

		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Flats for Rent in " + data.get("CityName")),
				"city name mismatch");

		MsiteHomepage.clickSrpLogoToMoveHomePage();

		int count = MsiteHomepage.clickOnOwnerPropcard();
		softAssert.assertTrue(MsiteHomepage.getSearchCount() >= count,
				"srp page count not matching to continue last search card count");

		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-rent/residential-real-estate", driver),
				"pta badlo page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 140, description = "Verify properties in popular localities", testName = "TC_140", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyRentPopularLocalityCard(Map<String, String> data) throws Exception {
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.searchOnMsite(data.get("CityName"));

		softAssert.assertTrue(MsiteHomepage.getSearchCount() > 0, "srp page has no search count");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains("Flats for Rent in " + data.get("CityName")),
				"city name mismatch");

		MsiteHomepage.clickSrpLogoToMoveHomePage();

		int count = MsiteHomepage.clickOnPopularLocalityCard();
		softAssert.assertTrue(MsiteHomepage.getSearchCount() >= count,
				"srp page count not matching to continue last search card count");

		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-rent/residential-real-estate", driver),
				"pta badlo page has incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();

	}

	@Test(priority = 145, description = "Verify Get App banner functionality -side menu bar", testName = "TC_145", groups = {
			"P1" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyAppBannerSindeMenu(Map<String, String> data) throws Exception {

		MsiteHomepage.sideMenuGetApp();
		softAssert.assertTrue(TestUtil.isPageDisplayed("https://play.google.com/store/apps/details", driver),
				"side menu get app landing on incorrect url");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();

	}

}
