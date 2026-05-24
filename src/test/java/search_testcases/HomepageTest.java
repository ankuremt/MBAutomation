package search_testcases;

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
import pages.WebSrp;
import pages.srp.Mb_SRP;
import base.TestBase;
import utils.TabSwitch;
import utils.TestUtil;
import utils.DBUtilsUpdated;
import utils.DataProviders;
import utils.ScrollUtils;

@Listeners({ TestListener.class, DataProviderTransformer.class })

public class HomepageTest extends TestBase implements TestListener.WebDriverProvider {

	private Homepage homepage;
	private Mb_SRP srpPage;
	private ContactPage contact;
	private String environment;
	private Map<String, String> data;
	// protected static final Logger logger =
	// LogManager.getLogger(HomepageTest.class);

	public HomepageTest() {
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
		homepage = new Homepage(driver);
		srpPage = new WebSrp(driver);
		contact = new ContactPage(driver, environment);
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

		// Load test data
		Object[][] allData = new DataProviders().getData(method);
		data = (Map<String, String>) allData[0][0];
	}

	
	  @AfterMethod(alwaysRun = true)
	  
	  public void tearDown()
	  
	  { if (driver != null) driver.quit(); }
	 

	// 🔹 Test: Search through keyword (Buy)

	@Test(priority = 0, description = "Search through keyword on homepage", testName = "TC_01", groups = { "P0" })
	public void search_homepage() throws Exception {

		homepage.searchOnHomepage(data.get("CityName"));
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);
		// Assert.assertTrue(count == 0, "Expected 0 search results for invalid
		// //keyword");

	}

	// 🔹 Test: Default Buy Search

	@Test(priority = 1, description = "Default search for Buy", testName = "TC_02", groups = { "P0" })
	public void defaultSearchBuy() throws Exception {

		homepage.defaultSearchBuy();
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No results found for Buy search");
		TestUtil.navigateBrowser("back", driver);
		TestUtil.waitForPageToLoad(driver);
		reportLogger.info("Default search for Buy module successful with results: " + count);
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	// 🔹 Test: Default Rent Search

	@Test(priority = 2, description = "Default search for Rent", testName = "TC_03", groups = { "P0" })
	public void defaultSearchRent() throws Exception {
		homepage.homepage_SearchRent();
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No results found for Rent search");
		reportLogger.info("Default search for Rent module successful with results: " + count);
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	// 🔹 Test: Magic Homes Search

	@Test(priority = 3, description = "Default search for magicHomes", testName = "TC_04", groups = { "P0" })
	public void defaultMagicHome() throws Exception {
		homepage.homepage_MagicHomes();
		int count = homepage.getSearchResultCount(homepage.getMagicHomeCountLocator());
		softAssert.assertTrue(TestUtil.isPageDisplayed("/new-projects", driver), "magic home page has landing issue");
		softAssert.assertTrue(count > 0, "magic homes project count is ZERO");
		reportLogger.info("Navigated to Magic Homes SRP with results: " + count);
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	// 🔹 Test: PG Search

	@Test(priority = 4, description = "Default search for PG", testName = "TC_05", groups = { "P0" })
	public void defaultPG() throws Exception {
		homepage.homepage_PG();
		int count = homepage.getSearchResultCount(homepage.getPgSearchCountLocator());
		softAssert.assertTrue(count > 0, "pg srp result count is ZERO");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-rent/residential-paying-guest", driver),
				"pg page has landing issue");
		reportLogger.info("Default search for PG successful with results: " + count);
	}

	// 🔹 Test: Plot Search

	@Test(priority = 5, description = "Default search for Plot", testName = "TC_06", groups = { "P0" })
	public void defaultPlot() throws Exception {
		homepage.homepage_Plot();
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No results found for Plot search");
		reportLogger.info("Default search for Plot successful");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-sale/residential-real-estate", driver),
				"plot page has landing issue");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	// 🔹 Test: Commercial Search

	@Test(priority = 6, description = "Default search for Commercial", testName = "TC_07", groups = { "P0" })
	public void defaultCommercial() throws Exception {
		homepage.homepage_Commercial();
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No results found for Commercial search");
		reportLogger.info("Default search for Commercial successful");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-rent/commercial-real-estate", driver),
				"plot page has landing issue");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	// 🔹 Test: Owner Property Widget

	@Test(priority = 8, description = "Owner property widget navigation", testName = "TC_08", groups = { "P0" })
	public void ownerPropertyWidget() throws Exception {

		softAssert.assertTrue(homepage.isFirstWidgetDisplayed(), "First widget not displayed on homepage");
		homepage.clickOwnerProperty();
		TabSwitch.tabswitch();
		reportLogger.info("Clicked on Owner Property widget and switched tab");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	// 🔹 Test: New Project Widget

	@Test(priority = 9, description = "New project widget navigation", testName = "TC_12", groups = { "P0" })
	public void newProjectWidget() throws Exception {
		homepage.clickmagicHomesWidget();
		TabSwitch.tabswitchchild();
		reportLogger.info("Clicked on New Project widget and switched tab");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/new-projects", driver), "magic home page has landing issue");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	// 🔹 Test: Budget Homes Widget

	@Test(priority = 11, description = "Budget Homes widget navigation", testName = "TC_09", groups = { "P0" })
	public void budgetHomeswidgetnavigation() throws Exception {
		homepage.clickBudgetHomes();
		TabSwitch.tabswitchchild();
		reportLogger.info("Clicked on Budget Homes widget and switched tab");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/low-budget-flats-for-sale", driver), "page has landing issue");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 12, description = "Verify Explore Localities Section", testName = "TC_16", groups = { "P0" })
	public void exploreLocalitiesSection() throws Exception {
		String defaultText = homepage.getdeafultSearchText().toLowerCase();
		String boxText = homepage.getTextexploreLocalityBox().toLowerCase().replace("\n", " ").replaceAll("\\s+", " ")
				.trim();
		homepage.exploreLocality();
		
		softAssert.assertTrue(boxText.contains("popular localities in " + defaultText),
				" locality box has text issues");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-sale/residential-real-estate", driver),
				"page has landing issue");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 13, description = "fresh properties", testName = "TC_21", groups = { "P0" })
	public void freshProperties() throws Exception {

		String defaultText = homepage.getdeafultSearchText().toLowerCase();
		String bText = homepage.getTextfreshProperties().toLowerCase();
		homepage.freshProperties();

		softAssert.assertTrue(bText.contains("fresh properties in " + defaultText), " heading has text issues");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-rent/residential-real-estate", driver),
				"page has landing issue");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	// 🔹 Test: Magic Homes Widget

	@Test(priority = 14, description = "property snapshot", testName = "TC_22", groups = { "P0" })
	public void magicHomesWidget() throws Exception {
		String defaultText = homepage.getdeafultSearchText().toLowerCase();
		String bText = homepage.getTextpropertySnapshot().toLowerCase();
		homepage.propertySnapshot();

		softAssert.assertTrue(bText.contains(defaultText + " property snapshot"), " heading has text issues");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-sale-in-" + defaultText + "-pppfs", driver),
				"page has landing issue");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 15, description = "Verify PropWorth Section", testName = "TC_15", groups = { "P0" })
	public void propworthSectionHomePage() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		homepage.searchPropworth(data.get("CityName"));
		TabSwitch.tabswitchchild();
		softAssert.assertTrue(TestUtil.isPageDisplayed("/propworth", driver), "propworth page has url issue");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 16, description = "Home Interiors widget navigation", testName = "TC_14", groups = { "P0" })
	public void propertyServiceHomeInteriorWidget() throws Exception {
		homepage.clickPropertyServiceInterior();
		TabSwitch.tabswitchchild();
		reportLogger.info("Clicked on Home Interiors widget");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/home-interior/requirments", driver),
				"home interior page has url issue");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 18, description = "Exclusive Owner Property widget navigation", testName = "TC_17", groups = {
			"P0" })
	public void exclusiveOwnerPropertyWidget() throws Exception {

		homepage.defaultSearchBuy();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("back", driver);
		TestUtil.waitForPageToLoad(driver);
		homepage.clickExclusiveOwnerProperty();
		TabSwitch.tabswitchchild();
		reportLogger.info("Clicked on Exclusive Owner Property widget");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/propertyDetails", driver),
				"rate and Trends navigation working");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	// 🔹 Test: Rates & Trends Widget

	@Test(priority = 19, description = "advice and tool section Rates & Trends widget navigation", testName = "TC_107", groups = {
			"P1" })
	public void rateTrendsWidget() throws Exception {
		homepage.clickRateTrends();
		TabSwitch.tabswitchchild();
		reportLogger.info("Clicked on Rates & Trends widget");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/advice/trends", driver), "rate and Trends navigation working");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 20, description = "advice and tool section EMI Calculator widget navigation", testName = "TC_106", groups = {
			"P1" })
	public void emiCalculatorWidget() throws Exception {
		TestUtil.waitForPageToLoad(driver);
		homepage.clickEmiCalculator();
		TabSwitch.tabswitchchild();
		reportLogger.info("Clicked on EMI Calculator widget");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/homeloan/emi-calculator", driver),
				"emi calulator navigation working");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	// 🔹 Test: Research Insights Widget

	@Test(priority = 22, description = "Research Insights widget navigation", testName = "TC_18", groups = { "P0" })
	public void researchInsightsWidget() throws Exception {
		homepage.clickResearchInsights();
		TabSwitch.tabswitchchild();
		reportLogger.info("Clicked on Research Insights widget");

		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/microsite/research-insights/index.html", driver),
				"industryInsightsSeeAll failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	// 🔹 Test: Site map footer link

	@Test(priority = 23, description = "Site map footer link", testName = "TC_24", groups = { "P1" })
	public void siteMapLink() throws Exception {

		homepage.siteMap();
		TabSwitch.tabswitchchild();
		reportLogger.info("footer section: Clicked on site map link");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/sitemap.html", driver), "Site map page not opened");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 24, description = "terms and condition footer link", testName = "TC_25", groups = { "P1" })
	public void termsLink() throws Exception {

		homepage.terms();
		TabSwitch.tabswitchchild();
		reportLogger.info("footer section: Clicked on terms link");

		softAssert.assertTrue(TestUtil.isPageDisplayed("https://property.magicbricks.com/terms/terms.html", driver),
				"terms and condition page not opened");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();
		// TabSwitch.switchToMainWindow();
	}

	@Test(priority = 25, description = "privacy policy footer link", testName = "TC_26", groups = { "P1" })
	public void privacyPolicyLink() throws Exception {

		homepage.privacyPolicy();
		TabSwitch.tabswitchchild();
		reportLogger.info("footer section: Clicked on privacy link");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/terms/privacy-policy.html", driver),
				"privacy policy page not opened");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 26, description = "whistleBlower footer link", testName = "TC_27", groups = { "P1" })
	public void whistleBlowerLink() throws Exception {
		homepage.whistleBlower();
		TabSwitch.tabswitchchild();
		reportLogger.info("footer section: Clicked on whistleBlower link");
		softAssert.assertTrue(TestUtil.isPageDisplayed("terms/whistle-blower-policy.html", driver),
				"whistle blower page not opened");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 27, description = "blog footer link", testName = "TC_28", groups = { "P1" })
	public void blogLink() throws Exception {
		homepage.blog();
		TabSwitch.tabswitchchild();
		reportLogger.info("footer section: Clicked on blog link");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/blog", driver), "blog page not opened");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 28, description = "carrers footer link", testName = "TC_29", groups = { "P1" })
	public void carrersLink() throws Exception {
		homepage.carrers();
		TabSwitch.tabswitchchild();
		reportLogger.info("footer section: Clicked on carrers link");
		softAssert.assertTrue(TestUtil.isPageDisplayed("https://www.magicbricks.com/careers", driver),
				"carrers page not opened");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 29, description = "testimonial link", testName = "TC_30", groups = { "P1" })
	public void testimonialsLink() throws Exception {
		homepage.testimonials();
		TabSwitch.tabswitchchild();
		reportLogger.info("footer section: Clicked on testimonials link");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/testimonials/testimonials.htm", driver),
				"testimonials page not opened");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 30, description = "unsubscribe link", testName = "TC_31", groups = { "P1" })
	public void unsubscribeLink() throws Exception {
		homepage.unsubscribe();
		TabSwitch.tabswitchchild();
		reportLogger.info("footer section: Clicked on unsubscribe link");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/mbutility/unSubEmail", driver), "unsubscribe page not opened");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 31, description = "helpCentre footer link", testName = "TC_32", groups = { "P1" })
	public void helpCentreLink() throws Exception {
		homepage.helpCentre();
		TabSwitch.tabswitchchild();
		reportLogger.info("footer section: Clicked on helpCentre link");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/help", driver), "helpCentre page not opened");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 32, description = "salesEnquiry link", testName = "TC_33", groups = { "P1" })
	public void salesEnquiryLink() throws Exception {
		homepage.salesEnquiry();
		TabSwitch.tabswitchchild();
		reportLogger.info("footer section: Clicked on salesEnquiry link");
		softAssert.assertTrue(TestUtil.isPageDisplayed("https://www.magicbricks.com/contactUs", driver),
				"salesEnquiry page not opened");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 33, description = "buyServices link", testName = "TC_34", groups = { "P1" })
	public void buyServicesLink() throws Exception {
		homepage.buyServices();
		TabSwitch.tabswitchchild();
		reportLogger.info("footer section: Clicked on buyServices link");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/advertise-with-us", driver), "buyServices page not opened");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 34, description = "news link", testName = "TC_35", groups = { "P1" })
	public void newsLink() throws Exception {
		homepage.news();
		TabSwitch.tabswitchchild();
		reportLogger.info("footer section: Clicked on news link");
		softAssert.assertTrue(TestUtil.isPageDisplayed("https://www.magicbricks.com/news", driver),
				"news page not opened");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 35, description = "tag line check", testName = "TC_10", groups = { "P0" })
	public void tagLine() throws Exception {
		homepage.tagLineHomePage();
		reportLogger.info("tag line check");
		softAssert.assertTrue(homepage.tagLineHomePage().contains("PataBadloLifeBadlo Journey"),
				"tag line not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 36, description = "inspirationSection", testName = "TC_19", groups = { "P0" })
	public void inspirationSection() throws Exception {
		homepage.inspirationSection();
		reportLogger.info("inspirationSection availability check");
		softAssert.assertTrue(homepage.inspirationSection(), "inspirationSection not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 37, description = "realEstateGuideSection", testName = "TC_20", groups = { "P0" })
	public void realEstateGuideSection() throws Exception {
		homepage.localityVideoSeeAll();
		reportLogger.info("realEstateGuideSection localityVideoSeeAll availability check");
		TabSwitch.tabswitchchild();
		softAssert.assertTrue(TestUtil.isPageDisplayed("type-v2/tag-Locality,Video", driver),
				"locality videos failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 38, description = "Locality Search through keyword on homepage", testName = "TC_36", groups = {
			"P0" })
	public void searchLocality() throws Exception {
		homepage.searchOnHomepage(data.get("LocalityName"));
		TestUtil.waitForPageToLoad(driver);
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found for locality search");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
		reportLogger.info("Locality Search from homepage successful with results: " + count);
	}

	@Test(priority = 39, description = "suburb Search through keyword on homepage", testName = "TC_37", groups = {
			"P0" })
	public void searchSuburb() throws Exception {
		homepage.searchOnHomepage(data.get("SuburbName"));
		TestUtil.waitForPageToLoad(driver);
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found for suburb search");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
		reportLogger.info("suburb Search from homepage successful with results: " + count);
	}

	@Test(priority = 40, description = "project Search through keyword on homepage", testName = "TC_38", groups = {
			"P0" })
	public void searchProject() throws Exception {
		homepage.searchOnHomepage(data.get("ProjectName"));
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found for project search");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
		reportLogger.info("project Search from homepage successful with results: " + count);
	}

	@Test(priority = 41, description = "locality search for Rent", testName = "TC_39", groups = { "P0" })
	public void searchLocalityRent() throws Exception {
		homepage.moveToHomePageRentTab();
		homepage.searchOnHomepage(data.get("LocalityName"));
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No results found for loclaity Rent search");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
		reportLogger.info("Rent project Search from homepage successful with results: " + count);
	}

	@Test(priority = 42, description = "suburb search for Rent", testName = "TC_40", groups = { "P0" })
	public void searchSuburbRent() throws Exception {
		homepage.moveToHomePageRentTab();
		homepage.searchOnHomepage(data.get("SuburbName"));
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No results found for suburb Rent search");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
		reportLogger.info("suburb search for Rent module successful with results: " + count);
	}

	@Test(priority = 43, description = "project search for Rent", testName = "TC_41", groups = { "P0" })
	public void searchProjectRent() throws Exception {
		homepage.moveToHomePageRentTab();
		homepage.searchOnHomepage(data.get("ProjectName"));
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No results found for project Rent search");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
		reportLogger.info("Rent locality search for Rent module successful with results: " + count);
	}

	@Test(priority = 44, description = "filter Title verification", testName = "TC_11", groups = { "P0" })
	public void prefillBudget() throws Exception {
		homepage.moveToHomePageRentTab();
		homepage.searchOnHomepage(data.get("LocalityName"));
		Thread.sleep(3000);
		softAssert.assertTrue(homepage.filterTitle().toLowerCase().equalsIgnoreCase("Add Budget for better results"),
				"Add budget stirp not shown");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 45, description = "We've got properties for everyone section card verifictaion", testName = "TC_42", groups = {
			"P0" })
	public void propertiesForEveryoneC1() throws Exception {

		homepage.postedByOwners();
		TabSwitch.tabswitchchild();
		softAssert.assertTrue(TestUtil.isPageDisplayed("/owner-property-for-sale-in-", driver),
				"owner propertiescard failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 46, description = "We've got properties for everyone section card verifictaion", testName = "TC_43", groups = {
			"P0" })
	public void propertiesForEveryoneC2() throws Exception {

		homepage.projectsLink();
		TabSwitch.tabswitchchild();
		softAssert.assertTrue(TestUtil.isPageDisplayed("/new-projects", driver)

				, "projectsLink card failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 47, description = "We've got properties for everyone section card verifictaion", testName = "TC_44", groups = {
			"P0" })
	public void propertiesForEveryoneC3() throws Exception {

		homepage.pataBadloCard();
		TabSwitch.tabswitchchild();
		softAssert.assertTrue(TestUtil.isPageDisplayed("patabadlolifebadlo", driver),
				"patabadlolifebadlo card failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 48, description = "We've got properties for everyone section card verifictaion", testName = "TC_45", groups = {
			"P0" })

	public void propertiesForEveryoneC4() throws Exception {

		homepage.budgetHomes();
		TabSwitch.tabswitchchild();
		softAssert.assertTrue(TestUtil.isPageDisplayed("/low-budget-flats-for-sale-in-", driver)

				, "budgetHomes card failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 49, description = "tag line check in case of return user", testName = "TC_46", groups = { "P1" })
	public void tagLineReturnUser() throws Exception {
		homepage.defaultSearchBuy();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("back", driver);
		reportLogger.info("tag line check");
		softAssert.assertTrue(
				homepage.tagLineHomePage().contains("Welcome back! Start your #PataBadloLifeBadlo Journey"),
				"tag line not available in return user");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 50, description = "sectionTitle check", testName = "TC_47", groups = { "P1" })
	public void sectionTitle() throws Exception {
		homepage.defaultSearchBuy();
		TestUtil.navigateBrowser("back", driver);
		TestUtil.waitForPageToLoad(driver);
		homepage.sectionTitle();
		softAssert.assertTrue(homepage.sectionTitle().contains("Because you searched"),
				"Because you searched text not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 51, description = "continueLastSearch in case of return user", testName = "TC_48", groups = {
			"P1" })
	public void continueLastSearch() throws Exception {
		homepage.defaultSearchBuy();
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No results found for Buy search");
		TestUtil.navigateBrowser("back", driver);
		TestUtil.waitForPageToLoad(driver);
		homepage.continueLastSearch();
		TabSwitch.tabswitchchild();
		softAssert.assertTrue(TestUtil.isPageDisplayed("property-for-sale/residential-real-estate", driver),
				"continueLastSearch landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
		// softAssert.assertTrue(count==countreturn, "property count matched");
	}

	@Test(priority = 52, description = "pataBadloCardRepeat check", testName = "TC_49", groups = { "P1" })
	public void pataBadloCardRepeat() throws Exception {
		homepage.defaultSearchBuy();
		TestUtil.navigateBrowser("back", driver);
		TestUtil.waitForPageToLoad(driver);
		homepage.pataBadloCardRepeat();
		TabSwitch.tabswitchchild();
		reportLogger.info("landing on new page");

		softAssert.assertTrue(TestUtil.isPageDisplayed("/microsite/lp/patabadlolifebadlo", driver),
				"pataBadloCardRepeat landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 53, description = "hanpickedProjectCard check", testName = "TC_50", groups = { "P1" })
	public void hanpickedProjectCard() throws Exception {
		homepage.defaultSearchBuy();

		TestUtil.navigateBrowser("back", driver);
		TestUtil.waitForPageToLoad(driver);

		homepage.hanpickedProjectCard();
		TestUtil.waitForPageToLoad(driver);
		TabSwitch.tabswitchchild();
		reportLogger.info("landing on new page");

		softAssert.assertTrue(TestUtil.isPageDisplayed("/new-projects", driver), "landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 54, description = "exlusiveOwnerPropCard check", testName = "TC_51", groups = { "P1" })
	public void exlusiveOwnerPropCard() throws Exception {
		homepage.defaultSearchBuy();
		TestUtil.navigateBrowser("back", driver);
		TestUtil.waitForPageToLoad(driver);
		homepage.exlusiveOwnerPropCard();
		TestUtil.waitForPageToLoad(driver);
		TabSwitch.tabswitchchild();
		reportLogger.info("landing on new page");

		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-sale/residential-real-estate", driver),
				"exlusiveOwnerPropCard landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 55, description = "postPropertybanner  check", testName = "TC_23", groups = { "P0" })
	public void postPropertybanner() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		homepage.postPropertybanner();
		TabSwitch.tabswitchchild();
		reportLogger.info("landing on post property page");

		softAssert.assertTrue(TestUtil.isPageDisplayed("https://post.magicbricks.com", driver),
				"postPropertybanner landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 56, description = "postPropertytab  check", testName = "TC_52", groups = { "P1" })
	public void postPropertyTab() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		homepage.postPropertyTab();
		TabSwitch.tabswitchchild();
		reportLogger.info("landing on post property page");

		softAssert.assertTrue(
				TestUtil.isPageDisplayed("https://www.magicbricks.com/ownerdashboard/owners-home", driver),
				"postPropertytab landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 57, description = "realEstateGuideSection industryInsightsSeeAll", testName = "TC_53", groups = {
			"P1" })
	public void industryInsightsSection() throws Exception {
		TestUtil.waitForPageToLoad(driver);

		homepage.industryInsightsSeeAll();
		reportLogger.info("industryInsightsSeeAll  availability check");
		TabSwitch.tabswitchchild();
		softAssert.assertTrue(TestUtil.isPageDisplayed("/type-ind-insight", driver),
				"industryInsightsSeeAll failed to open");
	}

	@Test(priority = 58, description = "realEstateGuideSection legalUpdatesSeeAll", testName = "TC_54", groups = {
			"P1" })
	public void legalUpdatesSection() throws Exception {
		TestUtil.waitForPageToLoad(driver);
		homepage.legalUpdatesSeeAll();
		reportLogger.info("legalUpdatesSeeAll  availability check");
		TabSwitch.tabswitchchild();
		softAssert.assertTrue(TestUtil.isPageDisplayed("/propertyservices/legal-services", driver),
				"legalUpdatesSeeAll failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 59, description = "tag line check in case of PG Tab", testName = "TC_55", groups = { "P1" })
	public void tagLinePG() throws Exception {

		homepage.moveToHomePagePgTab();
		homepage.tagLineHomePage();
		reportLogger.info("tag line check");
		softAssert.assertTrue(homepage.tagLineHomePage().contains("Find a home away from home"),
				"tag line not available on pg tab");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 61, description = "Buy>Popular Choices>Ready to Move", testName = "TC_56", groups = { "P1" })
	public void buyHeaderPopularChoiceReadyToMove() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		homepage.hoverOnBuyHeader();
		String defaultText = homepage.getdeafultSearchText();
		homepage.selectHeader("Popular Choices", "Ready to Move");
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No results found ");
		softAssert.assertTrue(
				homepage.getsTextAppearingWithSeachCount().contains("Ready to Move")
						|| homepage.getsTextAppearingWithSeachCount().contains(defaultText),
				"landing page has text issues");
		softAssert.assertTrue((TestUtil.isPageDisplayed("/ready-to-move-flats-in-", driver))

				, " incorrect url landed ");

		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 62, description = "Buy>Popular Choices>Owner Properties", testName = "TC_57", groups = { "P1" })
	public void buyHeaderPopularChoiceOwnerProperties() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnBuyHeader();
		homepage.selectHeader("Popular Choices", "Owner Properties");
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No results found ");
		softAssert.assertTrue(
				homepage.getsTextAppearingWithSeachCount().contains("Owner Properties for Sale")
						|| homepage.getsTextAppearingWithSeachCount().contains(defaultText),
				"landing page has text issues");
		softAssert.assertTrue((TestUtil.isPageDisplayed("/property-for-rent/residential-real-estate", driver)),
				" incorrect url landed ");

		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 63, description = "Buy>Popular Choices>Budget Homes", testName = "TC_58", groups = { "P1" })
	public void buyHeaderPopularChoiceBudgetHomes() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnBuyHeader();
		homepage.selectHeader("Popular Choices", "Budget Homes");
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No results found ");
		softAssert.assertTrue(
				homepage.getsTextAppearingWithSeachCount().contains("Affordable Flats in for Sale")
						|| homepage.getsTextAppearingWithSeachCount().contains(defaultText),
				"landing page has text issues");
		softAssert.assertTrue((TestUtil.isPageDisplayed("/low-budget-flats-for-sale", driver)),
				" incorrect url landed ");

		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 63, description = "Buy>Popular Choices>Premium Homes", testName = "TC_59", groups = { "P1" })
	public void buyHeaderPopularChoicePremiumHomes() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		homepage.hoverOnBuyHeader();
		homepage.selectHeader("Popular Choices", "Premium Homes");
		TestUtil.waitForPageToLoad(driver);
		// softAssert.assertTrue(homepage.tagLineHomePage().contains("Welcome back!
		// Choose from 3000+ Premium Homes"), "landing page has text issues");
		softAssert.assertTrue((TestUtil.isPageDisplayed("/premium-residential-real-estate-", driver)),
				" incorrect url landed ");
		softAssert.assertAll();

	}

	@Test(priority = 64, description = "Buy>Popular Choices>New Homes", testName = "TC_60", groups = { "P1" })
	public void buyHeaderPopularChoiceNewProjects() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		homepage.hoverOnBuyHeader();
		String defaultText = homepage.getdeafultSearchText();
		homepage.selectHeader("Popular Choices", "New Projects");
		softAssert.assertTrue((TestUtil.isPageDisplayed("/new-projects-" + defaultText, driver)),
				" incorrect url landed ");

		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 65, description = "Buy>Property Types>Flats", testName = "TC_61", groups = { "P1" })
	public void buyHeaderPropertyTypesFlat() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnBuyHeader();
		homepage.selectHeader("Property Types", "Flats in");

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No results found ");
		softAssert.assertTrue(
				homepage.getsTextAppearingWithSeachCount().contains("Ready to Move")
						|| homepage.getsTextAppearingWithSeachCount().contains(defaultText),
				"landing page has text issues");

		softAssert.assertTrue((TestUtil.isPageDisplayed("/flats-in-" + defaultText, driver)), " incorrect url landed ");

		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 66, description = "Buy>Property Types>House for sale", testName = "TC_62", groups = { "P1" })
	public void buyHeaderPropertyTypesHouse() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnBuyHeader();
		homepage.selectHeader("Property Types", "House for sale");

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No results found ");
		softAssert.assertTrue(homepage.getsTextAppearingWithSeachCount().equals("House for Sale in " + defaultText),
				"landing page has text issues");

		softAssert.assertTrue((TestUtil.isPageDisplayed("/independent-house-for-sale", driver)),
				" incorrect url landed ");

		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 67, description = "Buy>Property Types>Villa", testName = "TC_63", groups = { "P1" })
	public void buyHeaderPropertyTypesVilla() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnBuyHeader();
		homepage.selectHeader("Property Types", "Villa", "buy");

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No results found ");
		softAssert.assertTrue(homepage.getsTextAppearingWithSeachCount().equals("Villas for Sale in " + defaultText),
				"landing page has text issues");

		softAssert.assertTrue((TestUtil.isPageDisplayed("/villa-for-sale", driver))

				, " incorrect url landed ");

		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 68, description = "Buy>Property Types>Plot", testName = "TC_64", groups = { "P1" })
	public void buyHeaderPropertyTypesPlot() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnBuyHeader();
		homepage.selectHeader("Property Types", "Plot", "sale");

		TestUtil.waitForPageToLoad(driver);
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No results found ");

		softAssert.assertTrue(homepage.getsTextAppearingWithSeachCount().equals("Plots for Sale in " + defaultText),
				"landing page has text issues");

		softAssert.assertTrue((TestUtil.isPageDisplayed("/residential-plots-land-for-sale", driver)),
				" incorrect url landed ");

		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 69, description = "Buy>Property Types>Office Space", testName = "TC_65", groups = { "P1" })
	public void buyHeaderPropertyTypesOfficeSpace() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnBuyHeader();
		homepage.selectHeader("Property Types", "Office Space", "Buy");

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No results found ");
		softAssert.assertTrue(homepage.getsTextAppearingWithSeachCount().equals("Office Space for Sale in " + defaultText),
				"landing page has text issues");

		softAssert.assertTrue((TestUtil.isPageDisplayed("/office-space-for-sale-in-", driver)),
				" incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	@Test(priority = 70, description = "Buy>Property Types>Commercial Space", testName = "TC_66", groups = { "P1" })
	public void buyHeaderPropertyTypesCommercialSpace() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnBuyHeader();
		homepage.selectHeader("Property Types", "Commercial Space", "Buy");

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No results found ");
		softAssert.assertTrue(
				homepage.getsTextAppearingWithSeachCount().equals("Commercial Property for Sale in " + defaultText),
				"landing page has text issues");

		softAssert.assertTrue((TestUtil.isPageDisplayed("/commercial-property-for-sale-in", driver)),
				" incorrect url landed ");

		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 70, description = "Buy>Budget>under 50", testName = "TC_67", groups = { "P1" })
	public void buyHeaderBudgetUnder50() throws Exception {

		TestUtil.waitForPageToLoad(driver);

		homepage.hoverOnBuyHeader();
		homepage.selectHeader("Budget", "Under ₹ 50 Lac");
		TestUtil.waitForPageToLoad(driver);

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No results found ");
		srpPage.validateSrpCardRange("0", "50 Lac");
		softAssert.assertAll();

	}

	@Test(priority = 71, description = "Buy>Budget>₹ 50 Lac - ₹ 1 Cr", testName = "TC_68", groups = { "P1" })
	public void buyHeaderBudget50to1cr() throws Exception {

		TestUtil.waitForPageToLoad(driver);

		homepage.hoverOnBuyHeader();
		homepage.selectHeader("Budget", "₹ 50 Lac - ₹ 1 Cr");
		TestUtil.waitForPageToLoad(driver);

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No results found ");
		srpPage.validateSrpCardRange("50 Lac", "1 cr");
		softAssert.assertAll();

	}

	@Test(priority = 72, description = "Buy>Budget>₹ 1 Cr - ₹ 1.5 Cr", testName = "TC_69", groups = { "P1" })
	public void buyHeaderBudget1cr() throws Exception {

		TestUtil.waitForPageToLoad(driver);

		homepage.hoverOnBuyHeader();
		homepage.selectHeader("Budget", "₹ 1 Cr - ₹ 1.5 Cr");
		TestUtil.waitForPageToLoad(driver);

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No results found ");
		srpPage.validateSrpCardRange("1 cr", "1.5 cr");
		softAssert.assertAll();

	}

	@Test(priority = 73, description = "Buy>Budget>Above ₹ 1.5 Cr", testName = "TC_70", groups = { "P1" })
	public void buyHeaderBudget2cr() throws Exception {

		TestUtil.waitForPageToLoad(driver);

		homepage.hoverOnBuyHeader();
		homepage.selectHeader("Budget", "Above ₹ 1.5 Cr");
		TestUtil.waitForPageToLoad(driver);

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No results found ");
		srpPage.validateSrpCardRange("1.5 cr", "100 cr");
		softAssert.assertAll();

	}

	@Test(priority = 74, description = "Buy>Explore>Localities", testName = "TC_71", groups = { "P1" })
	public void buyHeaderExploreLocality() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnBuyHeader();
		homepage.selectHeader("Explore", "Localities");
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(TestUtil.isPageDisplayed("/Localities-in-" + defaultText, driver),
				"incorrect url landed ");

		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();
	}

	@Test(priority = 75, description = "Buy>Explore>Projects", testName = "TC_72", groups = { "P1" })
	public void buyHeaderExploreProjects() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnBuyHeader();
		homepage.selectHeader("Explore", "Projects");
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(TestUtil.isPageDisplayed(
				"https://www.magicbricks.com/new-projects/" + defaultText.toLowerCase() + "-residential-projects",
				driver), "incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();
	}

	@Test(priority = 76, description = "Buy>Explore>FindanAgent", testName = "TC_73", groups = { "P1" })
	public void buyHeaderExploreFindanAgent() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnBuyHeader();
		homepage.selectHeader("Explore", "Find an Agent");
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(
				TestUtil.isPageDisplayed("/Real-estate-property-top-agents/agent-in-" + defaultText, driver),
				"incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();
	}

	@Test(priority = 77, description = "Buy>Explore>HomeInteriors", testName = "TC_74", groups = { "P1" })
	public void buyHeaderExploreHomeInteriors() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		homepage.hoverOnBuyHeader();
		homepage.selectHeader("Explore", "Home Interiors");
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(TestUtil.isPageDisplayed("/home-interior", driver), "incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	@Test(priority = 78, description = "Buy>BuyingTools>PropWorth", testName = "TC_75", groups = { "P1" })
	public void buyHeaderBuyingToolsPropWorth() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		homepage.hoverOnBuyHeader();
		homepage.selectHeader("Buying Tools", "PropWorth");
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(TestUtil.isPageDisplayed("/propworth", driver), "incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	@Test(priority = 79, description = "Buy>BuyingTools>Rates & Trends", testName = "TC_76", groups = { "P1" })
	public void buyHeaderBuyingToolsRatesTrends() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnBuyHeader();
		homepage.selectHeader("Buying Tools", "Rates & Trends");
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(TestUtil.isPageDisplayed("/advice/trends/" + defaultText, driver),
				"incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();
	}

	@Test(priority = 80, description = "Buy>BuyingTools>Buy vs Rent", testName = "TC_77", groups = { "P1" })
	public void buyHeaderBuyingToolsBuysRent() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		homepage.hoverOnBuyHeader();
		homepage.selectHeader("Buying Tools", "Buy vs Rent");
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(TestUtil.isPageDisplayed("/buy-rent-calculator-financial-advice", driver),
				"incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	@Test(priority = 81, description = "Buy>BuyingTools>Tips and Guides", testName = "TC_78", groups = { "P1" })
	public void buyHeaderBuyingToolsTipsandGuides() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		homepage.hoverOnBuyHeader();
		homepage.selectHeader("Buying Tools", "Tips and Guides");
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(TestUtil.isPageDisplayed("/advice", driver), "incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	@Test(priority = 82, description = "Rent>PopularChoice>Owner Properties", testName = "TC_79", groups = { "P1" })
	public void rentHeaderPopularChoiceOwnerProeprties() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		homepage.hoverOnRentHeader();
		String defaultText = homepage.getdeafultSearchText();
		homepage.selectHeader("Popular Choices", "Owner Properties");

		TestUtil.waitForPageToLoad(driver);

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found for locality search");

		softAssert.assertTrue(
				homepage.getsTextAppearingWithSeachCount().equals("Owner Properties for Rent in " + defaultText),
				"landing page has text issues");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-rent/residential-real-estate", driver),
				"incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	@Test(priority = 83, description = "Rent>PopularChoice>Verified Properties", testName = "TC_80", groups = { "P1" })
	public void rentHeaderPopularChoiceVerifiedProeprties() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();

		homepage.hoverOnRentHeader();

		homepage.selectHeader("Popular Choices", "Verified Properties");
		TestUtil.waitForPageToLoad(driver);

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found for locality search");
		softAssert.assertTrue(
				homepage.getsTextAppearingWithSeachCount().equals("verified Properties for Rent in " + defaultText),
				"landing page has text issues");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-rent/residential-real-estate", driver),
				"incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	@Test(priority = 84, description = "Rent>PopularChoice>Furnished Homes", testName = "TC_81", groups = { "P1" })
	public void rentHeaderPopularChoiceFurnishedHomes() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnRentHeader();
		homepage.selectHeader("Popular Choices", "Furnished Homes");
		TestUtil.waitForPageToLoad(driver);

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found for locality search");

		softAssert.assertTrue(
				homepage.getsTextAppearingWithSeachCount().equals("Fully Furnished Flats for Rent in " + defaultText),
				"landing page has text issues");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/furnished-flats-for-rent-in-" + defaultText, driver),
				"incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	@Test(priority = 85, description = "Rent>PopularChoice>Bachelor Friendly Homes", testName = "TC_82", groups = {
			"P1" })
	public void rentHeaderPopularChoiceBachelorFriendlyHomes() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnRentHeader();

		homepage.selectHeader("Popular Choices", "Bachelor Friendly Homes");

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found for locality search");

		softAssert.assertTrue(
				homepage.getsTextAppearingWithSeachCount().equals("Properties for Rent in " + defaultText),
				"landing page has text issues");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-rent/residential-real-estate", driver),
				"incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	@Test(priority = 86, description = "Rent>PopularChoice>Immediately Available", testName = "TC_83", groups = {
			"P1" })
	public void rentHeaderPopularChoiceImmediatelyAvailable() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnRentHeader();

		homepage.selectHeader("Popular Choices", "Immediately Available");

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found for locality search");

		softAssert.assertTrue(homepage.getsTextAppearingWithSeachCount().equals("Flats for Rent in " + defaultText),
				"landing page has text issues");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-rent/residential-real-estate", driver),
				"incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	@Test(priority = 87, description = "Rent>PropertyTypes>Flats", testName = "TC_84", groups = { "P1" })
	public void rentHeaderPropertyTypesFlat() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnRentHeader();

		homepage.selectHeader("Property Types", "Flat for rent");

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found for locality search");

		softAssert.assertTrue(homepage.getsTextAppearingWithSeachCount().equals("Flats for Rent in " + defaultText),
				"landing page has text issues");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/flats-for-rent-in-", driver), "incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	@Test(priority = 88, description = "Rent>PropertyTypes>House", testName = "TC_85", groups = { "P1" })
	public void rentHeaderPropertyTypeHouse() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnRentHeader();

		homepage.selectHeader("Property Types", "House for rent");

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found for locality search");

		softAssert.assertTrue(homepage.getsTextAppearingWithSeachCount().equals("House for Rent in " + defaultText),
				"landing page has text issues");
		softAssert.assertTrue(
				TestUtil.isPageDisplayed("/independent-house-for-rent-in-" + defaultText + "-pppfr", driver),
				"incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	@Test(priority = 89, description = "Rent>PropertyTypes>Villa", testName = "TC_86", groups = { "P1" })
	public void rentHeaderPropertyTypeVilla() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnRentHeader();
		Thread.sleep(2000);
		homepage.selectHeader("Property Types", "Villa for rent");

		TestUtil.waitForPageToLoad(driver);

		// int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		// softAssert.assertTrue(count > 0, "No search results found for locality
		// search");

		softAssert.assertTrue(homepage.getsTextAppearingWithSeachCount().equals("Villas for Rent in " + defaultText),
				"landing page has text issues");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/villa-for-rent-in-" + defaultText + "-pppfr", driver),
				"incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	@Test(priority = 90, description = "Rent>PropertyTypes>PG", testName = "TC_87", groups = { "P1" })
	public void rentHeaderPropertyTypePG() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnRentHeader();

		homepage.selectHeader("Property Types", "PG in");

		// int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		// softAssert.assertTrue(count > 0, "No search results found for locality
		// search");

		// softAssert.assertTrue(homepage.getsTextAppearingWithSeachCount().equals("Flats
		// for Rent in " + defaultText),"landing page has text issues");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/luxury-pg-in-" + defaultText + "-pppfr", driver),
				"incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	@Test(priority = 91, description = "Rent>PropertyTypes>OfficeSpace", testName = "TC_88", groups = { "P1" })
	public void rentHeaderPropertyTypeOfficeSpace() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnRentHeader();

		homepage.selectHeader("Property Types", "Office Space");

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found for locality search");

		softAssert.assertTrue(
				homepage.getsTextAppearingWithSeachCount().equals("Office Space for Rent in " + defaultText),
				"landing page has text issues");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/office-space-for-rent-in-" + defaultText + "-pppfr", driver),
				"incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	@Test(priority = 92, description = "Rent>PropertyTypes>CommercialSpace", testName = "TC_89", groups = { "P1" })
	public void rentHeaderPropertyTypeCommercialSpace() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnRentHeader();

		homepage.selectHeader("Property Types", "Commercial Space");

		// int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		// softAssert.assertTrue(count > 0, "No search results found for locality
		// search");

		softAssert.assertTrue(
				homepage.getsTextAppearingWithSeachCount().contains("Commercial Property for Rent in " + defaultText),
				"landing page has text issues");
		softAssert.assertTrue(
				TestUtil.isPageDisplayed(("/commercial-property-for-rent-in-" + defaultText + "-pppfr"), driver),
				"incorrect url landed");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	@Test(priority = 93, description = "Rent>PropertyTypes>CoworkingSpace", testName = "TC_90", groups = { "P1" })
	public void rentHeaderPropertyTypeCoworkingSpace() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnRentHeader();

		homepage.selectHeader("Property Types", "Commercial Space");

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found for locality search");

		softAssert.assertTrue(
				homepage.getsTextAppearingWithSeachCount().equals("Commercial Property for Rent in " + defaultText),
				"landing page has text issues");
		softAssert.assertTrue(
				TestUtil.isPageDisplayed("/commercial-property-for-rent-in-" + defaultText + "-pppfr", driver),
				"incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	@Test(priority = 94, description = "Rent>PropertyTypes>ColivingSpace", testName = "TC_91", groups = { "P1" })
	public void rentHeaderPropertyTypeColivingSpace() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnRentHeader();

		homepage.selectHeader("Property Types", "Coliving Space");

		softAssert.assertTrue(TestUtil.isPageDisplayed("/coliving-spaces-in-" + defaultText + "-pppfr", driver),
				"incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	@Test(priority = 95, description = "Rent>PropertyTypes>StudentHostels", testName = "TC_92", groups = { "P1" })
	public void rentHeaderPropertyTypeStudentHostel() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnRentHeader();

		homepage.selectHeader("Property Types", "Student Hostels");

		// softAssert.assertTrue(homepage.getsTextAppearingWithSeachCount().equals("Commercial
		// Property for Rent in " + defaultText),"landing page has text issues");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/student-hostels-in-" + defaultText + "-pppfr", driver),
				"incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	@Test(priority = 96, description = "Rent>PopularChoice>LuxuryPG", testName = "TC_93", groups = { "P1" })
	public void rentHeaderPropertyTypeLuxuryPG() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnRentHeader();

		homepage.selectHeader("Property Types", "Luxury PG");

		// softAssert.assertTrue(homepage.getsTextAppearingWithSeachCount().equals("Commercial
		// Property for Rent in " + defaultText),"landing page has text issues");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/luxury-pg-in-" + defaultText + "-pppfr", driver),
				"incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	@Test(priority = 97, description = "Rent>Budget>under10", testName = "TC_94", groups = { "P1" })
	public void rentHeaderBudgetUnder10() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnRentHeader();

		homepage.selectHeader("Budget", "Under ₹ 10,000");

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No results found ");
		srpPage.validateSrpCardRange("0", "10 k");
		softAssert.assertTrue(
				homepage.getsTextAppearingWithSeachCount().equals("Properties for Rent in " + defaultText),
				"landing page has text issues");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	@Test(priority = 98, description = "Rent>Budget>10to15", testName = "TC_95", groups = { "P1" })
	public void rentHeaderBudget10to15() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnRentHeader();

		homepage.selectHeader("Budget", "₹ 10,000 - ₹ 15,000");
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No results found ");
		srpPage.validateSrpCardRange("10 k", "15 k");
		softAssert.assertTrue(
				homepage.getsTextAppearingWithSeachCount().equals("Properties for Rent in " + defaultText),
				"landing page has text issues");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	@Test(priority = 99, description = "Rent>Budget>15to25", testName = "TC_96", groups = { "P1" })
	public void rentHeaderBudget15to25() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnRentHeader();

		homepage.selectHeader("Budget", "₹ 15,000 - ₹ 25,000");
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No results found ");
		srpPage.validateSrpCardRange("15 k", "25 k");
		softAssert.assertTrue(
				homepage.getsTextAppearingWithSeachCount().equals("Properties for Rent in " + defaultText),
				"landing page has text issues");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	@Test(priority = 100, description = "Rent>Budget>25Above", testName = "TC_97", groups = { "P1" })
	public void rentHeaderBudget25Above() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnRentHeader();

		homepage.selectHeader("Budget", "Above ₹ 25,000");
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No results found ");
		srpPage.validateSrpCardRange("25 k", "100 Cr");
		softAssert.assertTrue(
				homepage.getsTextAppearingWithSeachCount().equals("Properties for Rent in " + defaultText),
				"landing page has text issues");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	@Test(priority = 101, description = "Rent>Explore>Localities", testName = "TC_98", groups = { "P1" })
	public void rentHeaderExploreLocality() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnRentHeader();
		homepage.selectHeader("Explore", "Localities");
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(TestUtil.isPageDisplayed("Localities-in-" + defaultText, driver),
				"incorrect url landed ");

		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();
	}

	@Test(priority = 102, description = "Rent>Explore>Buy vs Rent", testName = "TC_99", groups = { "P1" })
	public void rentHeaderExploreBuysRent() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		homepage.hoverOnRentHeader();
		homepage.selectHeader("Explore", "Buy Vs Rent");
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(TestUtil.isPageDisplayed("buy-rent-calculator-financial-advice", driver),
				"incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	@Test(priority = 103, description = "Rent>Explore>FindanAgent", testName = "TC_100", groups = { "P1" })
	public void rentHeaderExploreFindanAgent() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		String defaultText = homepage.getdeafultSearchText();
		homepage.hoverOnRentHeader();
		homepage.selectHeader("Explore", "Find an Agent");
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(
				TestUtil.isPageDisplayed("Real-estate-property-top-agents/agent-in-" + defaultText, driver),
				"incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();
	}

	@Test(priority = 104, description = "Rent>Explore>Share Requirement", testName = "TC_101", groups = { "P1" })
	public void rentHeaderExploreShareRequirement() throws Exception {

		TestUtil.waitForPageToLoad(driver);

		homepage.hoverOnRentHeader();
		homepage.selectHeader("Explore", "Share Requirement");
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(
				TestUtil.isPageDisplayed("/property-requirement-to-buy-rent/residential-commercial", driver),
				"incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();
	}
//property services removed from header
	//@Test(priority = 105, description = "Rent>Explore>Property Services", testName = "TC_102", groups = { "P1" })
	public void rentHeaderExplorePropertyServices() throws Exception {

		TestUtil.waitForPageToLoad(driver);

		homepage.hoverOnRentHeader();
		homepage.selectHeader("Explore", "Property Services");
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-services/", driver), "incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();
	}
	//rent agreement removed from header
	//@Test(priority = 106, description = "Rent>Explore>Rent Agreement", testName = "TC_103", groups = { "P1" })
	public void rentHeaderExploreRentAggrement() throws Exception {

		TestUtil.waitForPageToLoad(driver);

		homepage.hoverOnRentHeader();
		homepage.selectHeader("Explore", "Rent Agreement");
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(TestUtil.isPageDisplayed("/rentalagreement/index.html", driver), "incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();
	}

	@Test(priority = 107, description = "Sell>Owner>Post Property", testName = "TC_104", groups = { "P1" })
	public void sellHeaderOwnerPostProperty() throws Exception {

		TestUtil.waitForPageToLoad(driver);

		homepage.hoverOnSellHeader();
		homepage.selectHeader("For Owner", "Post Property");
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(TestUtil.isPageDisplayed("https://post.magicbricks.com", driver),
				"incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();
	}

	@Test(priority = 108, description = "Sell>Owner>MyDashboard", testName = "TC_105", groups = { "P1" })
	public void sellHeaderExploreMyDashboard() throws Exception {

		TestUtil.waitForPageToLoad(driver);

		homepage.hoverOnRentHeader();
		homepage.selectHeader("For Owner", "My Dashboard");
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(TestUtil.isPageDisplayed("/userauth/login", driver), "incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();
	}

	@Test(priority = 109, description = "Sell>Owner>Sell / Rent Ad Packages", testName = "TC_112", groups = { "P1" })
	public void sellHeaderForOwnerSellRentAdPackages() throws Exception {

		TestUtil.waitForPageToLoad(driver);

		homepage.hoverOnRentHeader();
		homepage.selectHeader("For Owner", "Sell / Rent Ad Packages");
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(TestUtil.isPageDisplayed("/advertise-with-us.html", driver), "incorrect url landed ");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();
	}

	@Test(priority = 110, description = "Verify that clicking Directory for All New Projects opens the New Homes SRP under the New Homes section", testName = "TC_108", groups = {
			"P1" })
	public void verifyNewHomesWidgetAllNewProejcts() throws Exception {

		TestUtil.waitForPageToLoad(driver);

		String city = homepage.getdeafultSearchText();
		homepage.defaultSearchBuy();
		TestUtil.navigateBrowser("back", driver);
		TestUtil.waitForPageToLoad(driver);
		homepage.magicHomesDirectoryCard();

		TabSwitch.tabswitchchild();
		reportLogger.info("landing on new page");

		softAssert.assertTrue(TestUtil.isPageDisplayed("/new-projects-" + city, driver), "landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 110, description = "Verify that clicking All Reports from RERA redirects the user to the RERA Reports page under the New Homes section", testName = "TC_109", groups = {
			"P1" })
	public void verifyNewHomesWidgetAllReports() throws Exception {

		TestUtil.waitForPageToLoad(driver);

		String city = homepage.getdeafultSearchText();
		homepage.defaultSearchBuy();
		TestUtil.navigateBrowser("back", driver);
		TestUtil.waitForPageToLoad(driver);
		homepage.magicHomesReraReportCard();
		TabSwitch.tabswitchchild();
		reportLogger.info("landing on new page");

		softAssert.assertTrue(TestUtil.isPageDisplayed("/new-projects-" + city, driver), "landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 0, description = "Verify Recommended for You section", testName = "TC_111", groups = { "P1" })
	public void verifyRentConvertedRecommendedForYou() throws Exception {

		homepage.moveToHomePageRentTab();
		homepage.searchAuto(data.get("CityName"), data.get("UserType"));
		srpPage.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(1);

		contact.contactCTARedDynamicClick(cardID);

		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));

		TestUtil.navigateBrowser("back", driver);

		softAssert.assertTrue(homepage.openAllActiveTabLinksRecommendedSection(), "recomended section url has issue");

		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 0, description = "Verify Get Instant Quote CTA on magicinterior banner", testName = "TC_115", groups = {
			"P1" })
	public void verifyConvertedHomeInterior() throws Exception {

		homepage.moveToHomePageRentTab();
		homepage.searchAuto(data.get("CityName"), data.get("UserType"));
		srpPage.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(1);

		contact.contactCTARedDynamicClick(cardID);

		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		TestUtil.navigateBrowser("back", driver);

		homepage.clickGetInstantQuoteCTA();
		TabSwitch.tabswitchchild();

		softAssert.assertTrue(TestUtil.isPageDisplayed("/home-interior/requirments", driver),
				"landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 0, description = "Verify that after selecting a city, the selected city’s name is displayed correctly", testName = "TC_116", groups = {
			"P1" })
	public void verifyConvertedCityName() throws Exception {

		homepage.moveToHomePageRentTab();
		homepage.searchAuto(data.get("CityName"), data.get("UserType"));
		srpPage.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(1);

		contact.contactCTARedDynamicClick(cardID);

		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));

		contact.fetchandSubmitOTP(data.get("Mobile"));
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		homepage.clickLogo();
		Thread.sleep(10000);

		TestUtil.waitForPageToLoad(driver);
		String headerCity = homepage.defaultCity().replaceAll("[^a-zA-Z0-9 ]", "").trim().toLowerCase();
		System.out.println(headerCity);

		String expectedCity = data.get("CityName").replaceAll("[^a-zA-Z0-9 ]", "").trim();

		System.out.println(expectedCity);

		softAssert.assertTrue(headerCity.contains(expectedCity), "city name mismacth");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 0, description = "Verify that in the Help section, all available links  are clickable and"
			+ " redirect to the correct pages. (Help center, Sales Enquiry, Chat with us)", testName = "TC_117", groups = {
					"P1" })
	public void verifyConvertedHelp() throws Exception {
		homepage.moveToHomePageRentTab();
		homepage.searchAuto(data.get("CityName"), data.get("UserType"));
		srpPage.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(1);

		contact.contactCTARedDynamicClick(cardID);

		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		TestUtil.navigateBrowser("back", driver);

		softAssert.assertTrue(homepage.helpHeader(), "Help header link has issues");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("HTTP Status 404", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 0, description = "Verify Mb prime from header converted", testName = "TC_118", groups = { "P1" })
	public void verifyMbPrimeHeaderConverted() throws Exception {

		homepage.moveToHomePageRentTab();
		homepage.searchAuto(data.get("CityName"), data.get("UserType"));
		srpPage.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(1);

		contact.contactCTARedDynamicClick(cardID);

		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		TestUtil.navigateBrowser("back", driver);
		TestUtil.waitForPageToLoad(driver);
		homepage.clickMBPrime();
		Thread.sleep(2000);
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/mbprime/primePackages", driver),
				"landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 0, description = "Verify Get estimate CTA after entering valid project name", testName = "TC_120", groups = {
			"P1" })
	public void verifyPropworthSectionGetEstimateHomePage() throws Exception {

		homepage.searchAuto(data.get("CityName"), data.get("UserType"));
		srpPage.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(1);

		contact.contactCTARedDynamicClick(cardID);

		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));

		contact.fetchandSubmitOTP(data.get("Mobile"));
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		homepage.clickLogo();
		TestUtil.waitForPageToLoad(driver);

		TestUtil.waitForPageToLoad(driver);
		homepage.searchPropworth(data.get("ProjectName"));
		TabSwitch.tabswitchchild();
		softAssert.assertTrue(TestUtil.isPageDisplayed("/propworth", driver), "propworth page has url issue");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 0, description = "Verify new project gallery section", testName = "TC_121", groups = { "P1" })
	public void verifyNewProjectGallerySectionLinks() throws InterruptedException {

		TestUtil.waitForPageToLoad(driver);
		homepage.defaultSearchBuy();

		TestUtil.navigateBrowser("back", driver);

		TestUtil.waitForPageToLoad(driver);
		Map<String, String> linkMap = homepage.getprojectGalleryLink();

		softAssert.assertTrue(linkMap.size() > 0, "No Properties in India links found in footer");
		for (Map.Entry<String, String> entry : linkMap.entrySet()) {

			String linkText = entry.getKey();
			String url = entry.getValue();

			// reportLogger.info("Validating footer link: " + linkText + " -> " + url);
			TestUtil.navigateBrowser(url, driver);
			TestUtil.waitForPageToLoad(driver);

			String currentUrl = driver.getCurrentUrl();
			String pageSource = driver.getPageSource();

			softAssert.assertTrue(currentUrl.contains("magicbricks.com"),
					" Navigation failed for link: " + linkText + " | Current URL: " + currentUrl);

			softAssert.assertFalse(pageSource.contains("Oops... something is missing"),
					"404 page detected for link: " + linkText);
		}

		softAssert.assertAll();
	}

	@Test(priority = 0, description = "Verify new project gallery section see all projects link", testName = "TC_122", groups = {
			"P1" })
	public void verifyNewProjectGallerySeeAll() throws InterruptedException {

		TestUtil.waitForPageToLoad(driver);
		String city = homepage.getdeafultSearchText();
		homepage.defaultSearchBuy();

		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("back", driver);

		TestUtil.waitForPageToLoad(driver);

		homepage.clickProjectGallerySeeAllLink();
		TabSwitch.tabswitchchild();

		softAssert.assertTrue(TestUtil.isPageDisplayed("/new-projects-" + city, driver), "landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 0, description = "Verify Trending in <City> ", testName = "TC_123", groups = { "P1" })
	public void verifyTredingInCity() throws Exception {

		homepage.searchAuto(data.get("CityName"), data.get("UserType"));
		srpPage.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(1);

		contact.contactCTARedDynamicClick(cardID);

		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		Thread.sleep(10000);
		contact.fetchandSubmitOTP(data.get("Mobile"));
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		homepage.clickLogo();
		TestUtil.waitForPageToLoad(driver);
		homepage.clickNriHomeCanada();
		homepage.repeatSearch();
		homepage.clickLogo();
		Thread.sleep(500000);
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(homepage.seeAllTrendTitle().contains("Trending in"), "Tredning in city title mismatch");

		homepage.seeAllTrendProp();
		TabSwitch.tabswitchchild();

		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-sale/residential-real-estate", driver),
				"landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 0, description = "Verify property card click in trending property section", testName = "TC_124", groups = {
			"P1" })
	public void verifyTredingInCityDeatils() throws Exception {

		homepage.searchAuto(data.get("CityName"), data.get("UserType"));
		srpPage.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(1);

		contact.contactCTARedDynamicClick(cardID);

		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		homepage.clickLogo();
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(homepage.seeAllTrendTitle().contains("Trending in " + data.get("CityName")),
				"Tredning in city title mismatch");

		softAssert.assertTrue(homepage.trendingInCity() > 0, "treding in city section has no cards");
		TabSwitch.tabswitchchild();

		softAssert.assertTrue(TestUtil.isPageDisplayed("/propertyDetails", driver), "landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 0, description = "Verify Recommended for You section Top Blogs", testName = "TC_128", groups = {
			"P1" })
	public void verifyConvertedRecommendedForYou() throws Exception {

		homepage.searchAuto(data.get("CityName"), data.get("UserType"));
		srpPage.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(1);

		contact.contactCTARedDynamicClick(cardID);

		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));

		TestUtil.navigateBrowser("back", driver);

		softAssert.assertTrue(homepage.openAllActiveTabLinksRecommendedSection(), "recomended section url has issue");

		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 36, description = "inspirationSection", testName = "TC_130", groups = { "P1" })
	public void inspirationSectionConverted() throws Exception {
		homepage.moveToHomePageRentTab();
		homepage.searchAuto(data.get("CityName"), data.get("UserType"));
		srpPage.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(1);

		contact.contactCTARedDynamicClick(cardID);

		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		TestUtil.navigateBrowser("back", driver);
		homepage.inspirationSection();
		reportLogger.info("inspirationSection availability check");
		softAssert.assertTrue(homepage.inspirationSection(), "inspirationSection not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 0, description = "Research Insights widget navigation converted", testName = "TC_131", groups = {
			"P1" })
	public void researchInsightsWidgetConverted() throws Exception {

		homepage.moveToHomePageRentTab();
		homepage.searchAuto(data.get("CityName"), data.get("UserType"));
		srpPage.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(1);

		contact.contactCTARedDynamicClick(cardID);

		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		TestUtil.navigateBrowser("back", driver);

		homepage.clickResearchInsights();
		TabSwitch.tabswitchchild();
		reportLogger.info("Clicked on Research Insights widget");

		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/microsite/research-insights/index.html", driver),
				"industryInsightsSeeAll failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 0, description = "Exclusive Owner Property widget navigation", testName = "TC_132", groups = {
			"P1" })
	public void exclusiveOwnerPropertyWidgetConverted() throws Exception {

		homepage.searchAuto(data.get("CityName"), data.get("UserType"));
		srpPage.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(1);

		contact.contactCTARedDynamicClick(cardID);

		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		homepage.clickLogo();
		TestUtil.waitForPageToLoad(driver);

		homepage.searchAuto("Hyderabad", "agent");
		homepage.clickLogo();
		Thread.sleep(2000);

		homepage.clickExclusiveOwnerProperty();
		TabSwitch.tabswitchchild();
		reportLogger.info("Clicked on Exclusive Owner Property widget");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/propertyDetails", driver),
				"rate and Trends navigation working");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 0, description = "Verify MB Preferred Agents section - view detail link", testName = "TC_133", groups = {
			"P1" })
	public void VerifyPreferredAgentConverted() throws Exception {

		homepage.searchAuto(data.get("CityName"), data.get("UserType"));
		srpPage.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(1);

		contact.contactCTARedDynamicClick(cardID);

		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		homepage.clickLogo();
		TestUtil.waitForPageToLoad(driver);
		homepage.clickNriHomeCanada();
		Thread.sleep(5000);

		softAssert.assertTrue(homepage.preferredAgent(), "prefered agent widget not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	// @Test(priority = 0, description = "Verify MB Preferred Agents section - see
	// all link", testName = "TC_135", groups = "P1" })

	public void VerifyPreferredAgentSeeAllConvertd() throws Exception {

		homepage.searchAuto(data.get("CityName"), data.get("UserType"));
		srpPage.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(1);

		contact.contactCTARedDynamicClick(cardID);

		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		homepage.clickLogo();

		homepage.clickPreferredAgentSeeAll();

		softAssert.assertTrue(TestUtil.isPageDisplayed("/Real-estate-property-top-agents", driver),
				"preferred agent seeall landing incorrect");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 0, description = "Verify MB Preferred Agents section - see all link", testName = "TC_135", groups = {
			"P1" })
	public void verifyConvertedPrefreedAgent() throws Exception {

		homepage.moveToHomePageRentTab();
		homepage.searchAuto(data.get("CityName"), data.get("UserType"));
		srpPage.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(1);

		contact.contactCTARedDynamicClick(cardID);

		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		homepage.clickLogo();
		TestUtil.waitForPageToLoad(driver);

		homepage.searchAuto("Hyderabad", "agent");
		homepage.clickLogo();
		Thread.sleep(2000);

		homepage.clickPreferredAgentSeeAll();
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(TestUtil.isPageDisplayed("/Real-estate-property-top-agents/", driver),
				"landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 0, description = "Verify Get Instant Quote CTA on magicinterior banner", testName = "TC_136", groups = {
			"P1" })
	public void verifyConvertedHomeInteriorRent() throws Exception {

		homepage.moveToHomePageRentTab();
		homepage.searchAuto(data.get("CityName"), data.get("UserType"));
		srpPage.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(1);

		contact.contactCTARedDynamicClick(cardID);

		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		TestUtil.navigateBrowser("back", driver);

		homepage.clickGetInstantQuoteCTA();
		TabSwitch.tabswitchchild();

		softAssert.assertTrue(TestUtil.isPageDisplayed("/home-interior/requirments", driver),
				"landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 0, description = "Verify Home Interiors Banner", testName = "TC_137", groups = { "P1" })
	public void verifyConvertedHomeInteriorBannerRent() throws Exception {

		homepage.moveToHomePageRentTab();
		homepage.searchAuto(data.get("CityName"), data.get("UserType"));
		srpPage.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(1);

		contact.contactCTARedDynamicClick(cardID);

		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		TestUtil.navigateBrowser("back", driver);

		homepage.clickInteriorDesignersCTA();
		TabSwitch.tabswitchchild();

		softAssert.assertTrue(TestUtil.isPageDisplayed("/home-interior/", driver), "landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 0, description = "Verify Multiple Searches (City, Locality, Suburb, Project)", testName = "TC_138", groups = {
			"P1" })
	public void verifyMutipleSearch() throws Exception {

		TestUtil.waitForPageToLoad(driver);

		homepage.moveToHomePageRentTab();

		homepage.searchOnHomepage(data.get("LocalityName"));
		TestUtil.waitForPageToLoad(driver);
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found for locality search");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		reportLogger.info("Locality Search from homepage successful with results: " + count);

		TestUtil.navigateBrowser("back", driver);
		homepage.moveToHomePageRentTab();
		homepage.searchOnHomepage(data.get("SuburbName"));
		TestUtil.waitForPageToLoad(driver);
		int count1 = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count1 > 0, "No search results found for suburb search");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		reportLogger.info("suburb Search from homepage successful with results: " + count1);
		TestUtil.navigateBrowser("back", driver);
		homepage.moveToHomePageRentTab();
		homepage.searchOnHomepage(data.get("ProjectName"));
		int count2 = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count2 > 0, "No search results found for project search");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
		reportLogger.info("project Search from homepage successful with results: " + count2);

	}

	@Test(priority = 0, description = "Verify Get Instant Quote CTA on magicinterior banner unconverted", testName = "TC_139", groups = {
			"P1" })
	public void verifyHomeInteriorGetQuoteCTA() throws Exception {

		TestUtil.waitForPageToLoad(driver);

		homepage.moveToHomePageRentTab();
		homepage.searchOnHomepage(data.get("CityName"));

		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("back", driver);

		TestUtil.waitForPageToLoad(driver);

		homepage.clickGetInstantQuoteCTA();
		TabSwitch.tabswitchchild();

		softAssert.assertTrue(TestUtil.isPageDisplayed("/home-interior/requirments", driver),
				"landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 0, description = "Verify Home Interiors Banner unconverted", testName = "TC_140", groups = {
			"P1" })
	public void verifyHomeInteriorDesignerCTA() throws Exception {

		TestUtil.waitForPageToLoad(driver);

		homepage.moveToHomePageRentTab();
		homepage.defaultSearchBuy();

		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("back", driver);

		TestUtil.waitForPageToLoad(driver);

		homepage.clickInteriorDesignersCTA();
		TabSwitch.tabswitchchild();

		softAssert.assertTrue(TestUtil.isPageDisplayed("/home-interior", driver), "landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 0, description = "Verify Mb prime from header", testName = "TC_141", groups = { "P1" })
	public void verifyMbPrimeHeader() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		homepage.clickMBPrime();
		Thread.sleep(2000);
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(TestUtil.isPageDisplayed("/mbprime/primePackages", driver),
				"landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 0, description = "Verify Default Search Prefill budget should not appear", testName = "TC_142", groups = {
			"P0" })
	public void verifyRentDefaultFilters() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		homepage.moveToHomePageRentTab();
		Thread.sleep(2000);
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(homepage.rentBudgetLable().contains("Budget"),
				"budget not set to defaut as per rent tab");
		softAssert.assertTrue(homepage.propertyTypeDefault().contains("Flat"),
				"property type not set to defaut as per rent tab");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 0, description = "tag line check rent tab", testName = "TC_145", groups = { "P1" })
	public void verifyTagLineRentTab() throws Exception {
		homepage.moveToHomePageRentTab();
		homepage.tagLineHomePage();
		reportLogger.info("tag line check");
		softAssert.assertTrue(
				homepage.tagLineHomePage().contains("#PataBadloLifeBadlo - with the perfect rental home!"),
				"tag line not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 0, description = "postPropertytab  check", testName = "TC_146", groups = { "P1" })
	public void verifyPostPropertyBanner() throws Exception {

		TestUtil.waitForPageToLoad(driver);
		homepage.clickPostPropertyBanner();
		TabSwitch.tabswitchchild();
		reportLogger.info("landing on post property page");

		softAssert.assertTrue(TestUtil.isPageDisplayed("https://post.magicbricks.com", driver),
				"postPropertytab landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 0, description = "Verify Your Real Estate Guide Section>locality videos", testName = "TC_147", groups = {
			"P1" })
	public void verifyRentRealEstateGuideSectionVideo() throws Exception {
		// homepage.moveToHomePageRentTab();
		homepage.localityVideoSeeAll();
		reportLogger.info("realEstateGuideSection localityVideoSeeAll availability check");
		TabSwitch.tabswitchchild();
		softAssert.assertTrue(TestUtil.isPageDisplayed("type-v2/tag-Locality,Video", driver),
				"locality videos failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 0, description = "Verify Your Real Estate Guide Section>locality videos", testName = "TC_148", groups = {
			"P1" })
	public void verifyRentRealEstateGuideSection() throws Exception {

		softAssert.assertTrue(homepage.localityVideoSection(), "locality videos failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 0, description = "Verify industry inight section rent tab", testName = "TC_149", groups = { "P1" })
	public void verifyIndustryInsightRentTabLinks() {

		TestUtil.waitForPageToLoad(driver);

		Map<String, String> linkMap = homepage.getindustryInsightsLinks();
		softAssert.assertTrue(linkMap.size() > 0, "No Properties in India links found in footer");
		for (Map.Entry<String, String> entry : linkMap.entrySet()) {

			String linkText = entry.getKey();
			String url = entry.getValue();
			TestUtil.navigateBrowser(url, driver);
			TestUtil.waitForPageToLoad(driver);

			String currentUrl = driver.getCurrentUrl();
			String pageSource = driver.getPageSource();

			softAssert.assertTrue(currentUrl.contains("magicbricks.com"),
					" Navigation failed for link: " + linkText + " | Current URL: " + currentUrl);

			softAssert.assertFalse(pageSource.contains("Oops... something is missing"),
					"404 page detected for link: " + linkText);
		}

		softAssert.assertAll();
	}

	@Test(priority = 0, description = "Verify  legal update section ", testName = "TC_150", groups = { "P1" })
	public void VerifyLegalUpdatesSectionRent() throws Exception {
		TestUtil.waitForPageToLoad(driver);
		homepage.moveToHomePageRentTab();
		homepage.legalUpdatesSeeAll();
		reportLogger.info("legalUpdatesSeeAll  availability check");
		TabSwitch.tabswitchchild();
		softAssert.assertTrue(TestUtil.isPageDisplayed("/propertyservices/legal-services", driver),
				"legalUpdatesSeeAll failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 110, description = "Verify that clicking Expert Reviews & Advice redirects the user to the correct Reviews & Advice page under the New Homes section", testName = "TC_110", groups = {
			"P1" })
	public void verifyNewHomesWidgetExpertReview() throws Exception {

		TestUtil.waitForPageToLoad(driver);

		String city = homepage.getdeafultSearchText();
		homepage.defaultSearchBuy();
		TestUtil.navigateBrowser("back", driver);
		TestUtil.waitForPageToLoad(driver);
		homepage.magicHomesExpertCard();

		TabSwitch.tabswitchchild();
		reportLogger.info("landing on new page");

		softAssert.assertTrue(TestUtil.isPageDisplayed("/new-projects-" + city, driver), "landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 0, description = "Verify YouTube button availability and landing", testName = "TC_151", groups = {
			"P1" })
	public void verifyYouTubeLink() throws Exception {
		TestUtil.waitForPageToLoad(driver);
		homepage.clickYouTube();
		TabSwitch.tabswitchchild();
		reportLogger.info("Landing on YouTube page");

		String currentUrl = driver.getCurrentUrl();
		softAssert.assertTrue(currentUrl.contains("https://www.youtube.com/user/magicbricksvideo"),
				"Landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 0, description = "Verify Properties in India footer links open correctly", testName = "TC_152", groups = {
			"P1" })
	public void verifyPropertiesInIndiaFooterLinks() {

		TestUtil.waitForPageToLoad(driver);

		Map<String, String> linkMap = homepage.propertiesInIndia();

		softAssert.assertTrue(linkMap.size() > 0, "No Properties in India links found in footer");
		for (Map.Entry<String, String> entry : linkMap.entrySet()) {

			String linkText = entry.getKey();
			String url = entry.getValue();

			// reportLogger.info("Validating footer link: " + linkText + " -> " + url);
			TestUtil.navigateBrowser(url, driver);
			TestUtil.waitForPageToLoad(driver);

			String currentUrl = driver.getCurrentUrl();
			String pageSource = driver.getPageSource();

			softAssert.assertTrue(currentUrl.contains("magicbricks.com"),
					" Navigation failed for link: " + linkText + " | Current URL: " + currentUrl);

			softAssert.assertFalse(pageSource.contains("Oops... something is missing"),
					"404 page detected for link: " + linkText);
		}

		softAssert.assertAll();
	}

	@Test(priority = 0, description = "Verify New Proejct in India footer links open correctly", testName = "TC_153", groups = {
			"P1" })
	public void verifyNewProjetsInIndiaFooterLinks() throws InterruptedException {

		TestUtil.waitForPageToLoad(driver);
		Map<String, String> linkMap = homepage.projectsinIndia();

		softAssert.assertTrue(linkMap.size() > 0, "No Projects in India links found in footer");
		for (Map.Entry<String, String> entry : linkMap.entrySet()) {

			String linkText = entry.getKey();
			String url = entry.getValue();

			// reportLogger.info("Validating footer link: " + linkText + " -> " + url);
			TestUtil.navigateBrowser(url, driver);
			TestUtil.waitForPageToLoad(driver);

			String currentUrl = driver.getCurrentUrl();
			String pageSource = driver.getPageSource();

			softAssert.assertTrue(currentUrl.contains("magicbricks.com"),
					" Navigation failed for link: " + linkText + " | Current URL: " + currentUrl);

			softAssert.assertFalse(pageSource.contains("Oops... something is missing"),
					"404 page detected for link: " + linkText);
		}

		softAssert.assertAll();
	}

	@Test(priority = 0, description = "Verify time now link availability and landing", testName = "TC_154", groups = {
			"P1" })
	public void verifytimesNowLink() throws Exception {

		TestUtil.waitForPageToLoad(driver);

		homepage.clicktimesNowLink();
		TabSwitch.tabswitchchild();
		reportLogger.info("landing on new page");

		String currentUrl = driver.getCurrentUrl();
		softAssert.assertTrue(currentUrl.contains("https://www.timesnownews.com/"), "landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 0, description = "Verify etNowLink link availability and landing", testName = "TC_155", groups = {
			"P1" })
	public void verifyetNowLink() throws Exception {

		TestUtil.waitForPageToLoad(driver);

		homepage.clicketNowLink();
		TabSwitch.tabswitchchild();
		reportLogger.info("landing on new page");

		String currentUrl = driver.getCurrentUrl();
		softAssert.assertTrue(currentUrl.contains("https://www.etnownews.com/"), "landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 0, description = "Verify google play store button availability and landing", testName = "TC_156", groups = {
			"P1" })
	public void verifyPlayStoreLink() throws Exception {

		TestUtil.waitForPageToLoad(driver);

		homepage.clickPlayStore();
		TabSwitch.tabswitchchild();
		reportLogger.info("landing on new page");

		String currentUrl = driver.getCurrentUrl();
		softAssert.assertTrue(currentUrl.contains(
				"https://play.google.com/store/apps/details?id=com.timesgroup.magicbricks&referrer=utm_source=MobileAppBanner"),
				"landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 0, description = "Verify Apple App Store button availability and landing", testName = "TC_157", groups = {
			"P1" })
	public void verifyAppStoreLink() throws Exception {
		TestUtil.waitForPageToLoad(driver);
		homepage.clickAppStore();
		TabSwitch.tabswitchchild();
		reportLogger.info("Landing on Apple App Store page");

		String currentUrl = driver.getCurrentUrl();
		softAssert.assertTrue(currentUrl.contains("https://apps.apple.com/us/app/magicbricks-property-search"),
				"Landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 0, description = "Verify Facebook button availability and landing", testName = "TC_158", groups = {
			"P1" })
	public void verifyFacebookLink() throws Exception {
		TestUtil.waitForPageToLoad(driver);
		homepage.clickFacebook();
		TabSwitch.tabswitchchild();
		reportLogger.info("Landing on Facebook page");

		String currentUrl = driver.getCurrentUrl();
		softAssert.assertTrue(currentUrl.contains("https://www.facebook.com/magicbricks"),
				"Landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 0, description = "Verify Twitter button availability and landing", testName = "TC_159", groups = {
			"P1" })
	public void verifyTwitterLink() throws Exception {
		TestUtil.waitForPageToLoad(driver);
		homepage.clickTwitter();
		TabSwitch.tabswitchchild();
		reportLogger.info("Landing on Twitter page");

		String currentUrl = driver.getCurrentUrl();
		softAssert.assertTrue(currentUrl.contains("https://x.com/magicbricks"), "Landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 0, description = "Verify LinkedIn button availability and landing", testName = "TC_160", groups = {
			"P1" })
	public void verifyLinkedInLink() throws Exception {
		TestUtil.waitForPageToLoad(driver);
		homepage.clickLinkedIn();
		TabSwitch.tabswitchchild();
		reportLogger.info("Landing on LinkedIn page");

		String currentUrl = driver.getCurrentUrl();
		softAssert.assertTrue(currentUrl.contains("https://in.linkedin.com/company/magicbricks"),
				"Landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 0, description = "Verify Instagram button availability and landing", testName = "TC_161", groups = {
			"P1" })
	public void verifyInstagramLink() throws Exception {
		TestUtil.waitForPageToLoad(driver);
		homepage.clickInstagram();
		TabSwitch.tabswitchchild();
		reportLogger.info("Landing on Instagram page");

		String currentUrl = driver.getCurrentUrl();
		softAssert.assertTrue(currentUrl.contains("https://www.instagram.com/magicbricks_official/"),
				"Landing page failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 0, description = "Verify “Verified Properties” collection and the heading “We’ve got Properties for NRIs in India” after selecting NRI Home from the header city selection.", testName = "TC_162", groups = {
			"P1" })
	public void verifyNRILink() throws Exception {
		TestUtil.waitForPageToLoad(driver);
		homepage.clickNriHome();
		TestUtil.waitForPageToLoad(driver);
		String city = homepage.getdeafultSearchText();
		softAssert.assertTrue(city.equalsIgnoreCase("Hyderabad"), "In NRI home default city is incorrect");
		softAssert.assertTrue(homepage.tagLineHomePage().contains("Properties for the Global Indian!"),
				"tag line incorrect in NRI");

		homepage.clickverfiedPropertiesLink();
		TabSwitch.tabswitchchild();

		// System.out.println(driver.getCurrentUrl());
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-sale/residential-real-estate", driver),
				"landing page failed to open");
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found");

		softAssert.assertAll();

	}

	@Test(priority = 0, description = "Verify “Upcoming projects” collection and the heading “We’ve got Properties for NRIs in India” after selecting US from the header city selection", testName = "TC_163", groups = {
			"P1" })
	public void verifyUSLink() throws Exception {
		TestUtil.waitForPageToLoad(driver);
		homepage.clickNriHomeUS();
		TestUtil.waitForPageToLoad(driver);
		String city = homepage.getdeafultSearchText();
		softAssert.assertTrue(city.equalsIgnoreCase("Hyderabad"), "In NRI home default city is incorrect");
		softAssert.assertTrue(homepage.tagLineHomePage().contains("Properties for the Global Indian!"),
				"tag line incorrect in NRI");

		homepage.clickupcomingProjectsLink();
		TabSwitch.tabswitchchild();

		// System.out.println(driver.getCurrentUrl());
		softAssert.assertTrue(TestUtil.isPageDisplayed("/new-projects-" + city, driver), "landing page failed to open");
		softAssert.assertAll();

	}

	@Test(priority = 0, description = "Verify “Upcoming projects” collection and the heading “We’ve got Properties for NRIs in India” after selecting US from the header city selection", testName = "TC_164", groups = {
			"P1" })
	public void verifyUAELink() throws Exception {
		TestUtil.waitForPageToLoad(driver);
		homepage.clickNriHomeUAE();
		TestUtil.waitForPageToLoad(driver);
		String city = homepage.getdeafultSearchText();
		softAssert.assertTrue(city.equalsIgnoreCase("Mumbai"), "In NRI home default city is incorrect");
		softAssert.assertTrue(homepage.tagLineHomePage().contains("Properties for the Global Indian!"),
				"tag line incorrect in NRI");

		homepage.clickHouseVillaLink();
		TabSwitch.tabswitchchild();
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-sale/residential-real-estate", driver),
				"landing page failed to open");
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found");

		softAssert.assertAll();

	}

	@Test(priority = 0, description = "Verify “Upcoming projects” collection and the heading “We’ve got Properties for NRIs in India” after selecting US from the header city selection", testName = "TC_165", groups = {
			"P1" })
	public void verifyCandaLink() throws Exception {
		TestUtil.waitForPageToLoad(driver);
		homepage.clickNriHomeCanada();
		TestUtil.waitForPageToLoad(driver);
		String city = homepage.getdeafultSearchText();
		softAssert.assertTrue(city.equalsIgnoreCase("Hyderabad"), "In NRI home default city is incorrect");
		softAssert.assertTrue(homepage.tagLineHomePage().contains("Properties for the Global Indian!"),
				"tag line incorrect in NRI");

		homepage.clickLuxuryPropertyLink();
		TabSwitch.tabswitchchild();
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-sale/residential-real-estate", driver),
				"landing page failed to open");
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found");

		softAssert.assertAll();

	}

	@Test(priority = 0, description = "Verify Top Investment Corridors on selecting  Australia from header", testName = "TC_166", groups = {
			"P1" })
	public void verifyAutraliaLink() throws Exception {
		TestUtil.waitForPageToLoad(driver);
		homepage.clickNriHomeAustralia();
		TestUtil.waitForPageToLoad(driver);
		String city = homepage.getdeafultSearchText();
		softAssert.assertTrue(city.equalsIgnoreCase("Hyderabad"), "In NRI home default city is incorrect");
		softAssert.assertTrue(homepage.tagLineHomePage().contains("Properties for the Global Indian!"),
				"tag line incorrect in NRI");

		Map<String, String> linkMap = homepage.getTopInvestmentCorridors();
		softAssert.assertTrue(linkMap.size() > 0, "No Properties in India links found in footer");

		softAssert.assertAll();

	}

	@Test(priority = 0, description = "Select Singapore from header city selection ", testName = "TC_167", groups = {
			"P1" })
	public void verifySingaporeLink() throws Exception {
		TestUtil.waitForPageToLoad(driver);
		homepage.clickNriHomeSingapore();
		TestUtil.waitForPageToLoad(driver);
		String city = homepage.getdeafultSearchText();
		softAssert.assertTrue(city.equalsIgnoreCase("Chennai"), "In NRI home default city is incorrect");
		softAssert.assertTrue(homepage.tagLineHomePage().contains("Properties for the Global Indian!"),
				"tag line incorrect in NRI");
		softAssert.assertAll();

	}

	@Test(priority = 0, description = "Verify Whatsapp banner on homepage", testName = "TC_168", groups = { "P1" })
	public void verifyWhatsappNriLink() throws Exception {
		TestUtil.waitForPageToLoad(driver);
		homepage.clickNriHomeSingapore();
		TestUtil.waitForPageToLoad(driver);
		String city = homepage.getdeafultSearchText();
		softAssert.assertTrue(city.equalsIgnoreCase("Chennai"), "In NRI home default city is incorrect");
		softAssert.assertTrue(homepage.tagLineHomePage().contains("Properties for the Global Indian!"),
				"tag line incorrect in NRI");
		homepage.clickwhatsappBannerNRI();
		TabSwitch.tabswitchchild();
		softAssert.assertTrue(TestUtil.isPageDisplayed("https://api.whatsapp.com/send", driver),
				"landing page failed to open");

		softAssert.assertAll();

	}

	@Test(priority = 0, description = "Verify Interior Designers in India section - Popular cities", testName = "TC_169", groups = {
			"P1" })
	public void verifyInteriorDesignerPopularCitiesLink() {

		TestUtil.waitForPageToLoad(driver);

		Map<String, String> linkMap = homepage.getPopularCitiesLinks();

		softAssert.assertTrue(linkMap.size() > 0, "page has ZERO result");
		for (Map.Entry<String, String> entry : linkMap.entrySet()) {

			String linkText = entry.getKey();
			String url = entry.getValue();

			// reportLogger.info("Validating footer link: " + linkText + " -> " + url);
			TestUtil.navigateBrowser(url, driver);
			TestUtil.waitForPageToLoad(driver);

			String currentUrl = driver.getCurrentUrl();
			String pageSource = driver.getPageSource();

			softAssert.assertTrue(currentUrl.contains("magicbricks.com"),
					" Navigation failed for link: " + linkText + " | Current URL: " + currentUrl);

			softAssert.assertFalse(pageSource.contains("Oops... something is missing"),
					"404 page detected for link: " + linkText);
		}

		softAssert.assertAll();
	}

	@Test(priority = 0, description = "Verify Interior Designers in India section - Design ideas", testName = "TC_170", groups = {
			"P1" })
	public void verifyInteriorDesignerDesignIdeasLink() {

		TestUtil.waitForPageToLoad(driver);

		Map<String, String> linkMap = homepage.getDesignIdeasLinks();

		softAssert.assertTrue(linkMap.size() > 0, "page has ZERO result");
		for (Map.Entry<String, String> entry : linkMap.entrySet()) {

			String linkText = entry.getKey();
			String url = entry.getValue();
			TestUtil.navigateBrowser(url, driver);
			TestUtil.waitForPageToLoad(driver);

			String currentUrl = driver.getCurrentUrl();
			String pageSource = driver.getPageSource();

			softAssert.assertTrue(currentUrl.contains("magicbricks.com"),
					" Navigation failed for link: " + linkText + " | Current URL: " + currentUrl);

			softAssert.assertFalse(pageSource.contains("Oops... something is missing"),
					"404 page detected for link: " + linkText);
		}

		softAssert.assertAll();
	}

	@Test(priority = 0, description = "Verify Area calculator  section - Quick links", testName = "TC_171", groups = {
			"P1" })
	public void verifyAreaCalculatorLink() {

		TestUtil.waitForPageToLoad(driver);

		Map<String, String> linkMap = homepage.getAreaCalculatorLinks();

		softAssert.assertTrue(linkMap.size() > 0, "Links has ZERO result");
		for (Map.Entry<String, String> entry : linkMap.entrySet()) {

			String linkText = entry.getKey();
			String url = entry.getValue();
			TestUtil.navigateBrowser(url, driver);
			TestUtil.waitForPageToLoad(driver);

			String currentUrl = driver.getCurrentUrl();
			String pageSource = driver.getPageSource();

			softAssert.assertTrue(currentUrl.contains("magicbricks.com"),
					" Navigation failed for link: " + linkText + " | Current URL: " + currentUrl);

			softAssert.assertFalse(pageSource.contains("Oops. some thing went wrong"),
					"404 page detected for link: " + linkText);
		}

		softAssert.assertAll();

	}

}
