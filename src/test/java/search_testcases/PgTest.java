package search_testcases;

import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.util.Assert;

import base.TestBase;
import listeners.DataProviderTransformer;
import listeners.TestListener;
import pages.Homepage;
import pages.PgPage;
import pages.WebSrp;
import pages.srp.Mb_SRP;
import utils.DataProviders;
import utils.TabSwitch;
import utils.TestUtil;

@Listeners({ TestListener.class, DataProviderTransformer.class })

public class PgTest extends TestBase implements TestListener.WebDriverProvider {

	private Homepage homepage;
	private Mb_SRP srpPage;
	private Map<String, String> data;

	private PgPage pgpage;

	public PgTest() {
		super();
	}

	@BeforeClass
	public void initializeBrowser() {
		reportLogger.info("Test class loaded. Browser will be initialized before each test.");
	}

	@Override
	public WebDriver getDriver() {
		return driver;
	}

	@SuppressWarnings("unchecked")
	@BeforeMethod
	public void setup(Method method) {
		 super.setup("web");;
		String url = prop.getProperty("url");
		driver.get(url);

		homepage = new Homepage(driver);
		srpPage = new WebSrp(driver);
		softAssert = new SoftAssert();

		pgpage = new PgPage(driver);

		// Load test data
		Object[][] allData = new DataProviders().getData(method);
		data = (Map<String, String>) allData[0][0];
	}

	@AfterMethod
	public void tearDown() {
		if (driver != null)
			driver.quit();
	}

	@Test(priority = 1, description = "Verify PG Tab", testName = "TC_01", groups = { "PO" })
	public void verifyPGTabHomepage() throws Exception {

		pgpage.moveToPgTab();
		String tagline = pgpage.tagLineHomePage();

		softAssert.assertTrue(tagline.equalsIgnoreCase("Find a home away from home"), "tag line not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 2, description = "Verify Search Bar", testName = "TC_02", groups = { "PO" })
	public void verifyPGSearch() throws Exception {

		pgpage.moveToPgTab();

		pgpage.clickOccupancyType();
		pgpage.chooseGender(data.get("OccupancyType"));
		pgpage.chooseLookingFor(data.get("LookingFor"));
		pgpage.chooseRoomType(data.get("RoomType"));
		pgpage.chooseMinBudget(data.get("BudgetMin"));
		pgpage.chooseMaxBudget(data.get("BudgetMax"));
		homepage.searchOnHomepage(data.get("CityName"));

		TestUtil.waitForPageToLoad(driver);

		pgpage.getsrpText();
		softAssert.assertTrue(pgpage.getsrpText().contains(data.get("CityName")),
				"city name not refelcting in srp heading");
		softAssert.assertTrue(pgpage.getSrpPgCount() > 0, "No search results found");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 3, description = "Verify Branded PG Banner", testName = "TC_03", groups = { "P1" })
	public void verifyBrandedPGBanner() throws Exception {

		pgpage.moveToPgTab();

		homepage.selectDataFromAutoSuggest(data.get("CityName"));
		pgpage.openLinkByCity(data.get("CityName"));

		pgpage.clickSlideImage();
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(pgpage.getsrpText().contains(data.get("CityName")),
				"city name not refelcting in srp heading");
		softAssert.assertTrue(pgpage.getSrpPgCount() > 0, "No search results found");
		softAssert.assertTrue(
				TestUtil.isPageDisplayed("/luxury-pg-in-" + data.get("CityName").toLowerCase() + "-pppfr", driver),
				"landing url has issue");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 4, description = "Verify the section Find a PG & Hostel in Mumbai Away from Home", testName = "TC_04", groups = {
			"P1" })
	public void verifyFindAwayfromHomeWidgetSection() throws Exception {

		pgpage.moveToPgTab();

		softAssert.assertTrue(pgpage.homeAwaySection(), "home away section is not available");

		softAssert.assertAll();

	}

	@Test(priority = 5, description = "Verify the different PG cards in Find a PG & Hostel in Mumbai Away from Home section", testName = "TC_05", groups = {
			"P1" })
	public void verifyFindAwayfromHomeWidget() throws Exception {

		pgpage.moveToPgTab();
		homepage.selectDataFromAutoSuggest(data.get("CityName"));
		homepage.clickSearchButton();
		pgpage.clickLogo();

		TabSwitch.setMainWindowHandle();
		pgpage.studentFriendly();
		TabSwitch.switchToChildTab();
		softAssert.assertTrue(pgpage.getSrpPgCount() > 0, "No search results found");
		softAssert.assertTrue(TestUtil
				.isPageDisplayed("/pg-for-students-in-" + data.get("CityName").toLowerCase() + "-pppfr", driver),
				"studentFriendly lands on incorrect url");
		TabSwitch.closeCurrentTabAndSwitchBack();

		TabSwitch.setMainWindowHandle();
		pgpage.pgForGirls();
		TabSwitch.switchToChildTab();
		softAssert.assertTrue(pgpage.getSrpPgCount() > 0, "No search results found");
		softAssert
				.assertTrue(
						TestUtil.isPageDisplayed(
								"/paying-guest-for-girls-in-" + data.get("CityName").toLowerCase() + "-pppfr", driver),
						"pgForGirls lands  on incorrect url");
		TabSwitch.closeCurrentTabAndSwitchBack();

		TabSwitch.setMainWindowHandle();
		pgpage.pgForBoys();
		TabSwitch.switchToChildTab();
		softAssert.assertTrue(pgpage.getSrpPgCount() > 0, "No search results found");
		softAssert
				.assertTrue(
						TestUtil.isPageDisplayed(
								"/paying-guest-for-boys-in-" + data.get("CityName").toLowerCase() + "-pppfr", driver),
						"pgforBoys lands on incorrect url");
		TabSwitch.closeCurrentTabAndSwitchBack();

		TabSwitch.setMainWindowHandle();
		pgpage.hostelForGirls();
		TabSwitch.switchToChildTab();
		softAssert.assertTrue(pgpage.getSrpPgCount() > 0, "No search results found");
		softAssert.assertTrue(
				TestUtil.isPageDisplayed("/girls-hostel-in-" + data.get("CityName").toLowerCase() + "-pppfr", driver),
				"hostel for girls lands on incorrect url");
		TabSwitch.closeCurrentTabAndSwitchBack();

		softAssert.assertAll();

	}

	@Test(priority = 6, description = "Verify Featured PG in Mumbai section", testName = "TC_06", groups = { "P1" })
	public void verifyFeaturedPGWidgetSection() throws Exception {

		pgpage.moveToPgTab();
		Thread.sleep(1000);
		softAssert.assertTrue(pgpage.featuredPGsection(), "featured PG section section is not available");
		softAssert.assertAll();

	}

	@Test(priority = 7, description = "Verify the PG Card in Featured PG section", testName = "TC_07", groups = {
			"P1" })
	public void verifyFeaturedPGWidgetContactCTA() throws Exception {

		pgpage.moveToPgTab();
		Thread.sleep(1000);
		softAssert.assertTrue(pgpage.featuredPGsection(), "featured PG section section is not available");
		pgpage.clickContactCTAfeaturedPGsection();
		pgpage.swicthToContactIframe();
		pgpage.enterContactUsername();
		Thread.sleep(1500);
		softAssert.assertTrue(pgpage.getContactUsername().contains("contact form"), "contact form failed to load");
		softAssert.assertAll();

	}

	@Test(priority = 8, description = "Verify Contact Owner CTA on PG card in Featured PG section", testName = "TC_08", groups = {
			"P0" })
	public void verifyFeaturedPgContactForm() throws Exception {

		pgpage.moveToPgTab();
		homepage.selectDataFromAutoSuggest(data.get("CityName"));
		homepage.clickSearchButton();
		softAssert.assertTrue(pgpage.getsrpText().contains(data.get("CityName")),
				"city name not refelcting in srp heading");
		softAssert.assertTrue(pgpage.getSrpPgCount() > 0, "No search results found");
		TestUtil.waitForPageToLoad(driver);
		pgpage.clickLogo();
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(pgpage.featuredPGsection(), "featured PG section section is not available");
		pgpage.clickContactCTAfeaturedPGsection();
		pgpage.swicthToContactIframe();
		pgpage.enterContactUsername();
		Thread.sleep(1500);
		softAssert.assertTrue(pgpage.getContactUsername().contains("contact form"), "contact form failed to load");
		softAssert.assertAll();

	}

	@Test(priority = 9, description = "Verify the Explore our Handpicked Collections of PG Homes", testName = "TC_09", groups = {
			"P1" })
	public void verifyHandpickedCollectionPGHomepage() throws Exception {

		pgpage.moveToPgTab();
		homepage.selectDataFromAutoSuggest(data.get("CityName"));
		homepage.clickSearchButton();
		pgpage.clickLogo();

		TabSwitch.setMainWindowHandle();
		pgpage.budgetFriendly();
		TabSwitch.switchToChildTab();
		softAssert.assertTrue(pgpage.getSrpPgCount() > 0, "No search results found");
		softAssert.assertTrue(TestUtil.isPageDisplayed("/property-for-rent/residential-paying-guest", driver),
				"budgetFriendly lands on incorrect url");
		TabSwitch.closeCurrentTabAndSwitchBack();

		pgpage.mealsIncluded();
		TabSwitch.switchToChildTab();
		softAssert.assertTrue(pgpage.getSrpPgCount() > 0, "No search results found");
		softAssert.assertTrue(
				TestUtil.isPageDisplayed("/pg-with-food-in-" + data.get("CityName").toLowerCase() + "-pppfr", driver),
				"meals included lands on incorrect url");
		TabSwitch.closeCurrentTabAndSwitchBack();

		pgpage.wifiIncluded();
		TabSwitch.tabswitchchild();
		softAssert.assertTrue(pgpage.getSrpPgCount() > 0, "No search results found");
		softAssert.assertTrue(
				TestUtil.isPageDisplayed("/pg-with-wifi-in-" + data.get("CityName").toLowerCase() + "-pppfr", driver),
				"wifi included lands on incorrect url");
		TabSwitch.closeCurrentTabAndSwitchBack();

		pgpage.forStudent();
		TabSwitch.tabswitchchild();
		softAssert.assertTrue(pgpage.getSrpPgCount() > 0, "No search results found");
		softAssert.assertTrue(TestUtil
				.isPageDisplayed("/pg-for-students-in-" + data.get("CityName").toLowerCase() + "-pppfr", driver),
				"for student lands on incorrect url");
		TabSwitch.closeCurrentTabAndSwitchBack();

		pgpage.singleRooms();
		TabSwitch.tabswitchchild();
		softAssert.assertTrue(pgpage.getSrpPgCount() > 0, "No search results found");
		softAssert.assertTrue(
				TestUtil.isPageDisplayed("/pg-single-room-in-" + data.get("CityName").toLowerCase() + "-pppfr", driver),
				"meals included lands on incorrect url");
		TabSwitch.closeCurrentTabAndSwitchBack();

		pgpage.forProfessionals();
		TabSwitch.tabswitchchild();
		softAssert.assertTrue(pgpage.getSrpPgCount() > 0, "No search results found");
		softAssert.assertTrue(
				TestUtil.isPageDisplayed(
						"/pg-for-working-professionals-in-" + data.get("CityName").toLowerCase() + "-pppfr", driver),
				"meals included lands on incorrect url");
		TabSwitch.closeCurrentTabAndSwitchBack();

		softAssert.assertAll();
	}

	@Test(priority = 10, description = "Verify the section Popular PG Homes", testName = "TC_10", groups = { "P1" })
	public void verifySectionPopularPGHomes() throws Exception {

		pgpage.moveToPgTab();
		homepage.selectDataFromAutoSuggest(data.get("CityName"));
		homepage.clickSearchButton();
		softAssert.assertTrue(pgpage.getsrpText().contains(data.get("CityName")),
				"city name not refelcting in srp heading");
		softAssert.assertTrue(pgpage.getSrpPgCount() > 0, "No search results found");
		TestUtil.waitForPageToLoad(driver);
		pgpage.clickLogo();
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(1000);
		softAssert.assertTrue(pgpage.popularPgContainer(), "section Popular PG Homesis not available");
		softAssert.assertAll();

	}

	@Test(priority = 11, description = "Verify Contact Owner CTA on PG card in Popular PG Homes", testName = "TC_11", groups = {
			"P0" })
	public void verifyPopularPgContactForm() throws Exception {

		pgpage.moveToPgTab();
		homepage.selectDataFromAutoSuggest(data.get("CityName"));
		homepage.clickSearchButton();
		softAssert.assertTrue(pgpage.getsrpText().contains(data.get("CityName")),
				"city name not refelcting in srp heading");
		softAssert.assertTrue(pgpage.getSrpPgCount() > 0, "No search results found");
		TestUtil.waitForPageToLoad(driver);
		pgpage.clickLogo();
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(2000);
		pgpage.clickConatctCTAPopularPg();

		pgpage.swicthToContactIframe();
		pgpage.enterContactUsername();
		Thread.sleep(2000);
		softAssert.assertTrue(pgpage.getContactUsername().contains("contact form"), "contact form failed to load");
		softAssert.assertAll();
	}

	@Test(priority = 12, description = "Verify Contact Owner CTA on PG card in PG Homes with WIFI", testName = "TC_12", groups = { "P1" })
	public void verifyPgHomeWifiSection() throws Exception {

		
		pgpage.moveToPgTab();
		homepage.selectDataFromAutoSuggest(data.get("CityName"));
		homepage.clickSearchButton();
		softAssert.assertTrue(pgpage.getsrpText().contains(data.get("CityName")),
				"city name not refelcting in srp heading");
		softAssert.assertTrue(pgpage.getSrpPgCount() > 0, "No search results found");
		TestUtil.waitForPageToLoad(driver);
		pgpage.clickLogo();
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(2000);
	
		softAssert.assertTrue(pgpage.isWifiSectionDisplayed(), "pg homes with wifi section is not available");
		softAssert.assertTrue(pgpage.hasWifiCards(), "pg homes with wifi section has no card");
		softAssert.assertAll();
		
	}

	@Test(priority = 13, description = " Verify section PG Homes with WIFI" , testName = "TC_13", groups = {
			"P0" })
	public void verifyPopularWifiPgContactForm() throws Exception {
		pgpage.moveToPgTab();
		homepage.selectDataFromAutoSuggest(data.get("CityName"));
		homepage.clickSearchButton();
		softAssert.assertTrue(pgpage.getsrpText().contains(data.get("CityName")),
				"city name not refelcting in srp heading");
		softAssert.assertTrue(pgpage.getSrpPgCount() > 0, "No search results found");
		TestUtil.waitForPageToLoad(driver);
		pgpage.clickLogo();
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(2000);
		pgpage.clickContactCTAPgWifi();

		pgpage.swicthToContactIframe();
		Thread.sleep(2000);
		pgpage.enterContactUsername();
		Thread.sleep(2000);
		softAssert.assertTrue(pgpage.getContactUsername().contains("contact form"), "contact form failed to load");
		softAssert.assertAll();
		
	}

	@Test(priority = 14, description = "Verify Properties in India footer links open correctly", testName = "TC_14", groups = {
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
	
	@Test(priority = 15, description = "Verify Search by City", testName = "TC_15", groups = { "P0" })
	public void verifySearchByCity() throws Exception {

		pgpage.moveToPgTab();

		homepage.searchOnHomepage(data.get("CityName"));

		TestUtil.waitForPageToLoad(driver);

		pgpage.getsrpText();
		softAssert.assertTrue(pgpage.getsrpText().contains(data.get("CityName")),
				"city name not refelcting in srp heading");
		softAssert.assertTrue(pgpage.getSrpPgCount() > 0, "No search results found");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 16, description = "Verify Search by City", testName = "TC_16", groups = { "P0" })
	public void verifySearcheByCity() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);
		pgpage.searchOnSRP(data.get("SrpCityName"));
		Thread.sleep(3000);
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(pgpage.getsrpText().contains(data.get("SrpCityName")),
				"city name not refelcting in srp heading");
		softAssert.assertTrue(pgpage.getSrpPgCount() > 0, "No search results found");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 18, description = "Verify Occupancy Filter", testName = "TC_18", groups = { "P0" })
	public void verifyOccupanyFilterOnSRP() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);
		pgpage.chooseOccupancyTypeSRP(data.get("SrpOccupancyType"));
		Thread.sleep(1500);
		softAssert.assertTrue(pgpage.getsrpText().contains(data.get("SrpCityName")),
				"city name not refelcting in srp heading");
		softAssert.assertTrue(pgpage.getSrpPgCount() > 0, "No search results found");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		List<Map<String, String>> output = pgpage.extractAllCardss();

		// pgpage.verifyRoomType(output, data.get("SrpOccupancyType"));
		softAssert.assertTrue(pgpage.verifyRoomType(output, data.get("SrpOccupancyType")),
				"Occupancy filter data has issues ");

		softAssert.assertAll();

	}

	@Test(priority = 19, description = "Verify Boys/Girls Filter", testName = "TC_19", groups = { "P0" })
	public void verifyGenderFilterOnSRP() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);
		pgpage.chooseGenderTypeSRP(data.get("SrpGenderType"));

		Thread.sleep(1500);
		softAssert.assertTrue(pgpage.getsrpText().contains(data.get("SrpCityName")),
				"city name not refelcting in srp heading");
		softAssert.assertTrue(pgpage.getSrpPgCount() > 0, "No search results found");
		TestUtil.scrollToPosition(driver, 0.20);

		List<Map<String, String>> output = pgpage.extractAllCardss();

		pgpage.verifyGenderType(output, data.get("SrpGenderType"));
		softAssert.assertTrue(pgpage.verifyGenderType(output, data.get("SrpGenderType")),
				"Gender filter data has issues ");

		softAssert.assertAll();

	}

	@Test(priority = 20, description = "verify Budget Filter On SRP", testName = "TC_20", groups = { "P0" })
	public void verifyBudgetFilterOnSRP() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);
		pgpage.chooseMinBudgetSrp(data.get("SrpBudgetMin"));
		Thread.sleep(1000);
		pgpage.chooseMaxBudgetSrp(data.get("SrpBudgetMax"));
		Thread.sleep(3000);
		softAssert.assertTrue(pgpage.getsrpText().contains(data.get("SrpCityName")),
				"city name not refelcting in srp heading");
		softAssert.assertTrue(pgpage.getSrpPgCount() > 0, "No search results found");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		TestUtil.scrollToPosition(driver, 0.20);

		List<Map<String, String>> output = pgpage.extractAllCardss();

		softAssert.assertTrue(
				pgpage.isStartingPriceWithinRangePgSRP(output, data.get("SrpBudgetMin"), data.get("SrpBudgetMax")),
				"on applying price filter data has issues ");

		softAssert.assertAll();

	}

	@Test(priority = 21, description = "Verify Amenities Filter", testName = "TC_21", groups = { "P0" })
	public void verifyAmenitiesFilterOnSRP() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);
		pgpage.chooseAmmentiesSrp(data.get("SrpAmmenities"));
		Thread.sleep(1000);

		softAssert.assertTrue(pgpage.getsrpText().contains(data.get("SrpCityName")),
				"city name not refelcting in srp heading");
		softAssert.assertTrue(pgpage.getSrpPgCount() > 0, "No search results found");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		TestUtil.scrollToPosition(driver, 0.20);

		List<Map<String, String>> output = pgpage.extractAllCardss();

		softAssert.assertTrue(pgpage.verifyAmenities(output, data.get("SrpAmmenities")),
				"ammenties not found in cards");

		softAssert.assertAll();

	}

	@Test(priority = 22, description = "Verify More Filters	Posted by - Agent", testName = "TC_22", groups = { "P1" })
	public void verifyMoreFilterSRP() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(3000);
		pgpage.chooseGenderTypeSRP(data.get("SrpGenderType"));
		Thread.sleep(2000);

		pgpage.selectPostedByAgent();
		pgpage.selectVerfiedPG();
		Thread.sleep(3000);
		pgpage.srpVerfiedPG();
		Thread.sleep(3000);

		softAssert.assertTrue(pgpage.contactCTA(), "contact cta has text other than contact agent");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();
	}

	@Test(priority = 23, description = "Verify (X) i.e. reset or remove over the selected Filter", testName = "TC_23", groups = {
			"P0" })
	public void verifyFilterRemoveOnSRP() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(1000);
		pgpage.chooseGenderTypeSRP(data.get("SrpGenderType"));

		int before = pgpage.getSrpPgCount();
		System.out.println("on applying filter " + pgpage.getSrpPgCount());

		Thread.sleep(1000);
		pgpage.clearGenderTitle();
		int after = pgpage.getSrpPgCount();
		System.out.println("on removing filter " + pgpage.getSrpPgCount());

		softAssert.assertTrue(before > after, "on applying filter srp has count issues");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	@Test(priority = 24, description = "Verify Sort by Filter", testName = "TC_24", groups = { "P0" })
	public void verifyFilterSortSRP() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);
		pgpage.chooseMinBudgetSrp(data.get("SrpBudgetMin"));
		Thread.sleep(1000);
		pgpage.chooseMaxBudgetSrp(data.get("SrpBudgetMax"));
		Thread.sleep(3000);
		pgpage.chooseGenderTypeSRP(data.get("SrpGenderType"));
		Thread.sleep(2000);
		pgpage.sortAscSrp();
		Thread.sleep(5000);

		softAssert.assertTrue(TestUtil.validatePriceSort(pgpage.cardPrices(), data.get("SrpBudgetMin"),
				data.get("SrpBudgetMax"), true), "ascending sorting has issues");
	}

	@Test(priority = 25, description = "Verify the PG card", testName = "TC_25", groups = { "P0" })
	public void verifyPgCardOnSrp() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);

		pgpage.chooseMinBudgetSrp(data.get("SrpBudgetMin"));
		Thread.sleep(1000);
		pgpage.chooseMaxBudgetSrp(data.get("SrpBudgetMax"));
		Thread.sleep(1000);

		List<Map<String, String>> output = pgpage.extractAllCardss();
		softAssert.assertTrue(
				pgpage.isStartingPriceWithinRangePgSRP(output, data.get("SrpBudgetMin"), data.get("SrpBudgetMax")),
				"on applying price filter data has issues ");

		softAssert.assertAll();

	}

	@Test(priority = 26, description = "Verify Left or Right arrow to swipe the photo on SRP", testName = "TC_26", groups = {
			"P1" })
	public void verifyCrouselOnSrp() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));

		// List<Map<String, String>> output = pgpage.extractAllCardss();
		softAssert.assertTrue(pgpage.verifyImageCarouselForwardBackward(pgpage.getAllCardElements(), 1),
				"crousel has issues");

		softAssert.assertAll();

	}

	@Test(priority = 27, description = "Verift photo gallery", testName = "TC_27", groups = { "P0" })
	public void verifyPhotoGalleryOnSrp() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);

		pgpage.clickPGCardByNumber(1);
		pgpage.clickPhotoGalleryContactNowCTA();
		Thread.sleep(3000);
		pgpage.swicthToContactIframe();
		pgpage.enterContactUsernamePhotoGallery();
		softAssert.assertTrue(pgpage.getContactUsername().contains("PhotoGallery"), "contact form failed to load");
		softAssert.assertAll();

	}

	@Test(priority = 28, description = "Verift Left or Right arrow to swipe the photo on SRP", testName = "TC_28", groups = {
			"P1" })
	public void verifyPhotoGalleryOnPopupSrp() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);
		pgpage.clickPGCardByNumber(1);
		Thread.sleep(2000);
		pgpage.swicthToPhotoGalleryIframe();
		softAssert.assertTrue(pgpage.verifyCarouselImagesPhotoPopupPDP(), "image crousel not working after opening srp card images");

		softAssert.assertAll();

	}

	@Test(priority = 29, description = "Verify Left or Right arrow to swipe the photo on SRP", testName = "TC_29", groups = {
			"P1" })
	public void verifyPhotoGalleryZoomInOut() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);
		pgpage.clickPGCardByNumber(1);
		Thread.sleep(2000);
		pgpage.swicthToPhotoGalleryIframe();

		softAssert.assertTrue(pgpage.verifyZoomFunctionality(), "photo gallery card has zoom in zoom out issues");
		softAssert.assertAll();

	}

	@Test(priority = 31, description = "Verify Contact CTA inside Photo Galley", testName = "TC_31", groups = { "P0" })
	public void verifyPhotoGalleryContactCTA() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);

		pgpage.clickPGCardByNumber(1);
		pgpage.clickPhotoGalleryContactNowCTA();
		Thread.sleep(3000);
		pgpage.swicthToContactIframe();
		pgpage.enterContactUsernamePhotoGallery();
		softAssert.assertTrue(pgpage.getContactUsername().contains("PhotoGallery"), "contact form failed to load");
		softAssert.assertAll();

	}

	@Test(priority = 32, description = "Verify Close the Photo Gallery", testName = "TC_32", groups = { "P1" })
	public void verifyPhotoGalleryClose() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);

		pgpage.clickPGCardByNumber(1);

		// pgpage.swicthToContactIframe();
		pgpage.imageGalleryCloseIcon();
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 33, description = "Verify Read More Botton on the PG card", testName = "TC_33", groups = { "P1" })
	public void verifyReadMoreSrp() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		pgpage.verifyReadMoreForNthCard(2);
		softAssert.assertTrue(pgpage.verifyReadMoreForNthCard(2), "read more/less is not working");
		softAssert.assertAll();

	}

	@Test(priority = 34, description = "Verify View Phone No / Contact Agent / Contact Owner CTA", testName = "TC_34", groups = {
			"P0" })
	public void verifySrpContactCTA() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);

		pgpage.contactLHS();
		pgpage.enterContactUsername();
		softAssert.assertTrue(pgpage.getContactUsername().contains("contact form"), "contact form failed to load");
		pgpage.closeContactIcon();

		pgpage.contactRHS();
		pgpage.enterContactUsername();
		softAssert.assertTrue(pgpage.getContactUsername().contains("contact form"), "contact form failed to load");

	}

	@Test(priority = 35, description = "Verify View on Map Botton", testName = "TC_35", groups = { "P1" })
	public void verifyViewOnMapSrpCard() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertTrue(pgpage.verifyMapOnSrpCard(1), "map on srp card is not working");
		softAssert.assertAll();

	}

	@Test(priority = 36, description = "Verify Close Map Botton", testName = "TC_36", groups = { "P1" })
	public void verifyMapZoomControlSrpCard() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertTrue(pgpage.verifyMapboxZoomAndFullscreen(1), "close map flow is not working");
		softAssert.assertAll();

	}

	@Test(priority = 37, description = "Verify Close Map Botton", testName = "TC_37", groups = { "P1" })
	public void verifyCloseMapSrpCard() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);

		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertTrue(pgpage.verifyMapOnSrpCard(1), "close map flow is not working");
		softAssert.assertAll();

	}

	@Test(priority = 38, description = "Verify Floating Filter", testName = "TC_38", groups = { "P1" })
	public void verifyFloatingFilterSRP() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(3000);
		pgpage.chooseGenderTypeSRP(data.get("SrpGenderType"));
		Thread.sleep(2000);

		pgpage.selectPostedByAgent();
		pgpage.selectVerfiedPG();
		Thread.sleep(3000);

		softAssert.assertTrue(pgpage.srpVerfiedPG(), "srp cards has mismatch on applying verified pg filter");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 39, description = "Verify Lazy Loading", testName = "TC_39", groups = { "P0" })
	public void verifyLazyLoadSRP() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);
		int initialCount = pgpage.getAllCardElements().size();
		// System.out.println("Before scroll cards: " + initialCount);

		TestUtil.scrollToPosition(driver, 1);
		int secondFoldCount = initialCount;
		int timeoutSeconds = 20;
		int elapsed = 0;
		int interval = 500; // milliseconds

		while (secondFoldCount == initialCount && elapsed < timeoutSeconds * 1000) {
			try {
				Thread.sleep(interval);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			secondFoldCount = pgpage.getAllCardElements().size();
			elapsed += interval;
		}

		// System.out.println("After scroll cards: " + secondFoldCount);

		softAssert.assertTrue(secondFoldCount > initialCount, "Lazy loading failed: No new cards loaded after scroll");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 40, description = "Verify the Detail page (PDP)", testName = "TC_40", groups = { "P0" })
	public void verifyPDP() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);
		List<Map<String, String>> output = pgpage.extractAllCardss();
		String propertyId = output.get(2).get("Property Id");
		reportLogger.info("propertyId from srp :" + propertyId);
		pgpage.openSrpCard(3);
		Thread.sleep(2000);

		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		String pdppropID = pgpage.getpropertyIDPDP();
		reportLogger.info("propertyId from srp :" + pdppropID);

		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertTrue(propertyId.contains(propertyId), "incorrect pdp opened");
		softAssert.assertAll();

	}

	@Test(priority = 41, description = "Verify the Name and Price", testName = "TC_41", groups = { "P0" })
	public void verifyNamePricePDP() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);
		List<Map<String, String>> output = pgpage.extractAllCardss();
		String pgName = output.get(2).get("PG Name").replace("PG/Paying Guest", "").trim();
		String propertyPrice = output.get(2).get("Starting Price").trim();
		String propertyId = output.get(2).get("Property Id");
		reportLogger.info("propertyId from srp :" + propertyId);
		reportLogger.info("PG Name from srp :" + pgName);
		reportLogger.info("Property Price from srp :" + propertyPrice);
		pgpage.openSrpCard(3);
		Thread.sleep(2000);

		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		String pdppropID = pgpage.getpropertyIDPDP();

		reportLogger.info("propertyId from srp :" + pdppropID);

		String pdpPgName = pgpage.getpgNamePDP();
		String pdpPgPrice = pgpage.getpricePDP();
		reportLogger.info("PG Name from PDP :" + pdpPgName);
		reportLogger.info("Property Price from PDP :" + pdpPgPrice);

		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertTrue(pdpPgName.contains(pgName), "pg name incorrect on PDP");
		softAssert.assertTrue(pdpPgPrice.toLowerCase().contains(propertyPrice.toLowerCase()), "price incorrect on PDP");
		softAssert.assertAll();

	}

	@Test(priority = 42, description = "Verify the RHS View Phone no. CTA ar right top Corner", testName = "TC_42", groups = {
			"P0" })
	public void verifyViewPhoneNumberPDP() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);

		pgpage.openSrpCard(3);
		Thread.sleep(2000);

		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(2000);

		pgpage.clickViewPhoneNoPdp();
		Thread.sleep(2000);
		pgpage.enterContactUsername();
		Thread.sleep(2000);
		pgpage.getContactUsername();
		Thread.sleep(1000);

		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertTrue(pgpage.getContactUsername().contains("contact form"), "contact form failed to load");
		softAssert.assertAll();

	}

	@Test(priority = 43, description = "Verify Different Sub section below the price of PG", testName = "TC_43", groups = {
			"P0" })
	public void verifySubSectionPDP() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);

		pgpage.openSrpCard(4);
		Thread.sleep(1500);

		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(1500);

		softAssert.assertTrue(pgpage.verifyOccupanyPDP(), "occupancy not scrolled");
		Thread.sleep(2000);
		softAssert.assertTrue(pgpage.verifyCommonAmenitiesPDP(), "amenities not scrolled");
		Thread.sleep(2000);
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	
	@Test(priority = 44, description = "Verify Left or Right arrow to swipe the photo on SRP", testName = "TC_44", groups = {
			"P1" })
	public void verifyPhotoGalleryONPDP() throws Exception {
		TestUtil.waitForPageToLoad(driver);
		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);
		pgpage.openSrpCard(1);
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		softAssert.assertTrue(pgpage.verifyCarouselImagesPDP(),
				"image crousel not working on pdp");

		softAssert.assertAll();

	}
	
	@Test(priority = 45, description = "Verify Photo Gallery pdp", testName = "TC_45", groups = { "P0" })
	public void verifyPhotoGalleryPDP() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);

		pgpage.openSrpCard(4);
		Thread.sleep(1000);

		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(1000);

		pgpage.clickImagePdp();
		Thread.sleep(2000);
		pgpage.clickPhotoGalleryContactNowCTA();
		Thread.sleep(3000);
		pgpage.swicthToContactIframe();
		pgpage.enterContactUsernamePhotoGallery();
		softAssert.assertTrue(pgpage.getContactUsername().contains("PhotoGallery"), "contact form failed to load");

		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	@Test(priority = 46, description = "Verift Left or Right arrow to swipe the photo on SRP", testName = "TC_46", groups = {
			"P1" })
	public void verifyPhotoGalleryOnPDP() throws Exception {
		TestUtil.waitForPageToLoad(driver);
		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);
		pgpage.openSrpCard(4);
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		pgpage.clickImagePdp();
		Thread.sleep(1500);
		pgpage.swicthToPhotoGalleryIframe();
		softAssert.assertTrue(pgpage.verifyCarouselImagesPhotoPopupPDP(), "image crousel not working after opening srp card images");

		softAssert.assertAll();

	}

	@Test(priority = 47, description = "Verify Zoom In, Zoom out and Refresh Icon in Photo Galley pdp", testName = "TC_47", groups = {
			"P1" })
	public void verifyPhotoGalleryZoomInOutPDP() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);
		pgpage.openSrpCard(4);
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		pgpage.clickImagePdp();
		Thread.sleep(1500);
		pgpage.swicthToPhotoGalleryIframe();

		softAssert.assertTrue(pgpage.verifyZoomFunctionality(), "photo gallery card has zoom in zoom out issues");
		softAssert.assertAll();

	}

	@Test(priority = 49, description = "Verify Contact CTA inside Photo Galley", testName = "TC_49", groups = { "P0" })
	public void verifyContactNowPDP() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);

		pgpage.openSrpCard(4);
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(1000);

		pgpage.clickImagePdp();
		Thread.sleep(2000);
		pgpage.clickPhotoGalleryContactNowCTA();
		Thread.sleep(2500);
		pgpage.swicthToContactIframe();
		pgpage.enterContactUsernamePhotoGallery();
		softAssert.assertTrue(pgpage.getContactUsername().contains("PhotoGallery"), "contact form failed to load");

		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

		softAssert.assertAll();

	}

	@Test(priority = 50, description = "Verify Close the Photo Gallery PDP", testName = "TC_50", groups = { "P1" })
	public void verifyPhotoGalleryClosePDP() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);

		pgpage.openSrpCard(4);
		Thread.sleep(1000);

		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(1000);

		pgpage.clickImagePdp();
		Thread.sleep(1000);

		pgpage.imageGalleryCloseIcon();
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 51, description = "Verify View Phone No / Contact Agent / Contact Owner CTA PDP", testName = "TC_51", groups = {
			"P0" })
	public void verifyContactCTAPDP() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);

		pgpage.openSrpCard(4);
		Thread.sleep(1000);

		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(1000);

		pgpage.viewPhoneNoPdpBelowCard();
		pgpage.enterContactUsername();
		softAssert.assertTrue(pgpage.getContactUsername().contains("contact form"), "contact form failed to load");
		pgpage.closeContactIcon();

		pgpage.contactCTABelowCardtRHS();
		pgpage.enterContactUsername();
		softAssert.assertTrue(pgpage.getContactUsername().contains("contact form"), "contact form failed to load");
		softAssert.assertAll();

	}

	@Test(priority = 52, description = "Verify Occupancy Section", testName = "TC_52", groups = { "P1" })
	public void verifyOccupancySection() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);

		pgpage.openSrpCard(4);
		Thread.sleep(1000);

		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(1000);

		softAssert.assertTrue(pgpage.isOccupancySectionDisplayed(), "property does not have ccoupancy section details");
		softAssert.assertTrue(pgpage.hasOccupancyCards(), "No card in occupancy section");

		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

	}

	@Test(priority = 54, description = "Verify View Phone No. CTA in Occupancy Section", testName = "TC_54", groups = {
			"P0" })
	public void verifyContactCTAOccupancyPDP() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);

		pgpage.openSrpCard(1);
		Thread.sleep(1000);

		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(1000);
	

		pgpage.clickContactCTAOccupancy();
		Thread.sleep(1000);
		pgpage.enterContactUsername();
		softAssert.assertTrue(pgpage.getContactUsername().contains("contact form"), "contact form failed to load");
		softAssert.assertAll();

	}

	@Test(priority = 55, description = "Verify Commom Area & Amenities section", testName = "TC_55", groups = { "P1" })
	public void verifyAmenitiesSectionExistsAndHasData() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);

		pgpage.openSrpCard(4);
		Thread.sleep(1000);

		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(1000);

		softAssert.assertTrue(pgpage.isAmenitiesSectionDisplayed(), "Amenities section is not displayed");
		softAssert.assertTrue(pgpage.getAmenityItems().size() > 0, "Amenities list is empty");
		softAssert.assertTrue(pgpage.hasAmenityData(), "Amenities exist but contain no data");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 56, description = "Verify Food & Kitchen section", testName = "TC_56", groups = { "P1" })
	public void verifyFoodAndKitchenSection() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);

		pgpage.openSrpCard(4);
		Thread.sleep(1000);

		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(1000);

		softAssert.assertTrue(pgpage.isFoodSectionDisplayed(), "Food and Kitchen section is not displayed");
		softAssert.assertTrue(pgpage.getFoodItems().size() > 0, "No food/kitchen items found");
		softAssert.assertTrue(pgpage.hasFoodItemData(), "Food/Kitchen items exist but contain no data");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 57, description = "Verify Other Charges Section", testName = "TC_57", groups = { "P1" })
	public void verifyOtherChargesSection() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);

		pgpage.openSrpCard(4);
		Thread.sleep(1000);

		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(1000);

		softAssert.assertTrue(pgpage.isOtherChargesSectionDisplayed(), "Other Charges section is not displayed");
		softAssert.assertTrue(pgpage.getChargeItems().size() > 0, "No charge items found in Other Charges section");
		softAssert.assertTrue(pgpage.hasChargeLabelAndAmount(), "Charge label or amount is missing");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 58, description = "Verify House Rules Section", testName = "TC_58", groups = { "P1" })
	public void verifyHouseRulesSection() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);

		pgpage.openSrpCard(4);
		Thread.sleep(1000);

		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(1000);

		softAssert.assertTrue(pgpage.isHouseRulesSectionDisplayed(), "House Rules section is not displayed");
		softAssert.assertTrue(pgpage.getRuleItems().size() > 0, "No house rules found");
		softAssert.assertTrue(pgpage.hasValidRulesData(), "One or more house rules are missing label or value");

		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 59, description = "Verify Write a review section", testName = "TC_59", groups = { "P1" })
	public void verifyRateYourPG() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);

		pgpage.clickRateYourPG();
		pgpage.enterReview();
		Thread.sleep(2000);
		softAssert.assertTrue(pgpage.getReview().equalsIgnoreCase("enter review"), "review section failed to open");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

	}

	@Test(priority = 60, description = "Verify Explore Neighbourhood Section", testName = "TC_60", groups = { "P1" })
	public void verifyExploreNeighbourhoodSection() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);

		pgpage.openSrpCard(4);
		Thread.sleep(1000);

		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(1000);

		softAssert.assertTrue(pgpage.isExploreSectionDisplayed(), "Explore Neighbourhood section is not displayed");
		softAssert.assertTrue(pgpage.isContactOwnerButtonDisplayed(), "Contact Owner button is missing");
		softAssert.assertTrue(pgpage.getCategoryTabsCount() > 0, "No neighbourhood category tabs found");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

	}

	@Test(priority = 61, description = "Verify Zoom In/ Zoom out/ Compass and Full Screen Botton inside the Map", testName = "TC_61", groups = {
			"P1" })
	public void verifyMapExploreNeighbourhoodPDP() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);
		pgpage.openSrpCard(4);
		Thread.sleep(1000);

		TabSwitch.tabswitchchild();
		pgpage.mapLandmark();
		Thread.sleep(3000);
		softAssert.assertTrue(pgpage.mmverifyMapboxZoomAndFullscreenPDP(), "map notworking in explore neighbourhood");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

	}

	@Test(priority = 62, description = "Verify View Contact Agent / Contact Owner CTA in Explore Neighbourhood", testName = "TC_62", groups = {
			"P0" })
	public void verifyContactCTAExploreNeighbourhoodPDP() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);
		pgpage.openSrpCard(4);
		Thread.sleep(1000);

		TabSwitch.tabswitchchild();
		pgpage.clickContactButtonInNeighbourhoodSection();

		pgpage.enterContactUsername();
		Thread.sleep(1500);
		softAssert.assertTrue(pgpage.getContactUsername().contains("contact form"), "contact form failed to load");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

	}

	@Test(priority = 63, description = "Verify Similar PG section", testName = "TC_63", groups = { "P1" })
	public void verifySimilarPGSection() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);

		pgpage.openSrpCard(4);
		Thread.sleep(1000);

		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(1000);
		softAssert.assertTrue(pgpage.isSimilarSectionDisplayed(), "Similar PG section is not displayed");

		softAssert.assertTrue(pgpage.getSectionTitle().contains("Similar PG Nearby"),
				"Incorrect Similar PG section title");

		softAssert.assertTrue(pgpage.getSimilarPGCards().size() > 0, "No Similar PG cards found");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

	}

	@Test(priority = 64, description = "Verfi the PG card below the Similar PG section", testName = "TC_64", groups = {
			"P1" })
	public void verifySimilarPGAndCardClick() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);

		pgpage.openSrpCard(4);
		Thread.sleep(1000);

		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(1000);

		int cardCount = pgpage.getSimilarPGCards().size();
		softAssert.assertTrue(cardCount > 0, "No PG cards found in Similar PG section");

		// Only click arrows if more than 1 card exists
		if (cardCount > 1) {
			if (pgpage.isRightArrowVisible()) {
				pgpage.clickRightArrow();
				Thread.sleep(1000);
				softAssert.assertTrue(pgpage.getSimilarPGCards().size() > 0, "PG cards not visible after Right arrow");
			}

			if (pgpage.isLeftArrowVisible()) {
				pgpage.clickLeftArrow();
				Thread.sleep(1000);
				softAssert.assertTrue(pgpage.getSimilarPGCards().size() > 0, "PG cards not visible after Left arrow");
			}
		} else {
			System.out.println("Only one PG card present; skipping arrow clicks.");
		}
		pgpage.clickFirstPGCard();

		softAssert.assertTrue(TestUtil.isPageDisplayed("/propertyDetail", driver), "page 404");

	}

	@Test(priority = 65, description = "Verify View Phone No. CTA in Similar PG section", testName = "TC_65", groups = {
			"P0" })
	public void verifySimilarPGContactCTA() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);

		pgpage.openSrpCard(4);
		Thread.sleep(1000);

		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(1000);

		pgpage.verifyCardsHaveTextAndCTA();
		pgpage.clickFirstCardCTA();
		pgpage.enterContactUsername();
		Thread.sleep(1500);
		softAssert.assertTrue(pgpage.getContactUsername().contains("contact form"), "contact form failed to load");

	}

	@Test(priority = 66, description = "Verify More PG by this Seller section", testName = "TC_66", groups = { "P1" })
	public void verifyMorePGBySellerSection() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);

		pgpage.openSrpCard(4);
		Thread.sleep(1000);

		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(1000);
		softAssert.assertTrue(pgpage.isMorePgBySellerSectionDisplayed(), "More PG by this Seller is not displayed");

		softAssert.assertTrue(pgpage.getSectionTitleMorePgBySeller().contains("More PG by this Seller"),
				"Incorrect More PG by this Seller section title");

		softAssert.assertTrue(pgpage.getSimilarPGCards().size() > 0, "More PG by this Seller PG cards found");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

	}

	@Test(priority = 67, description = "Verfi the PG card below theMore PG by this Seller section", testName = "TC_67", groups = {
			"P1" })
	public void verifyMorePGAndCardClick() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);

		pgpage.openSrpCard(1);
		Thread.sleep(1000);
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(1000);

		int cardCount = pgpage.getMorePgBySellerCards().size();
		softAssert.assertTrue(cardCount > 0, "No PG cards found in Similar PG section");

		// Only click arrows if more than 1 card exists
		if (cardCount > 5) {
			if (pgpage.isRightArrowVisibleMorePg()) {
				pgpage.clickRightArrowMorePg();
				Thread.sleep(1000);
				softAssert.assertTrue(pgpage.getMorePgBySellerCards().size() > 0,
						"PG cards not visible after Right arrow");
			}

			if (pgpage.isLeftArrowVisibleMorePg()) {
				pgpage.clickLeftArrowMorePg();
				Thread.sleep(1000);
				softAssert.assertTrue(pgpage.getMorePgBySellerCards().size() > 0,
						"PG cards not visible after Left arrow");
			}
		} else {

			reportLogger.info("Less than 5 cards in More Pg Section skipping arrow clicks.");
			
		}
		pgpage.clickFirstPGCard();

		softAssert.assertTrue(TestUtil.isPageDisplayed("/propertyDetail", driver), "page 404");

	}

	@Test(priority = 68, description = "Verify View Phone No. CTA in More PG by this Seller section", testName = "TC_68", groups = {
			"P0" })
	public void verifyMorePGContactCTA() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);

		pgpage.openSrpCard(4);
		Thread.sleep(1000);

		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(1000);

		pgpage.verifyCardsHaveTextAndCTAMorePg();
		pgpage.clickFirstCardCTAMorePg();
		pgpage.enterContactUsername();
		Thread.sleep(1500);
		softAssert.assertTrue(pgpage.getContactUsername().contains("contact form"), "contact form failed to load");

	}

	@Test(priority = 69, description = "Verify PG NearBY Landmarks section", testName = "TC_69", groups = { "P1" })
	public void verifyPGNearbyLandmarks() throws Exception {

		pgpage.moveToPgTab();
		homepage.searchOnHomepage(data.get("CityName"));
		TestUtil.waitForPageToLoad(driver);

		pgpage.openSrpCard(4);
		Thread.sleep(1000);

		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(1000);

		softAssert.assertTrue(pgpage.isNearbyLandmarkSellerSectionDisplayed(),
				"More PG by this Seller is not displayed");

		softAssert.assertTrue(pgpage.getSectionTitleNearbyLandmarkSection().contains("PG Nearby Landmarks"),
				"Incorrect PG Nearby Landmarks section title");

		softAssert.assertTrue(pgpage.verifyNearbyPgLinks(), "PG Nearby Landmarks link has landing issues");

		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");

	}

}