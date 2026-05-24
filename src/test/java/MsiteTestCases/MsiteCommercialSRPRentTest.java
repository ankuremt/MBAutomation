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

@Listeners({ TestListener.class, DataProviderTransformer.class })

public class MsiteCommercialSRPRentTest extends TestBase implements TestListener.WebDriverProvider {

	private MsiteCommercialSRPPage comSrpPage;
	private MsiteCommercialFilterPage comFilterPage;
	private String environment;
	private MsiteCommercialHomePage comHomePage;

	public MsiteCommercialSRPRentTest() {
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
		comFilterPage = new MsiteCommercialFilterPage(driver);
		comHomePage = new MsiteCommercialHomePage(driver);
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

	@Test(priority = 1, description = "Verify user lands on Filter page before SRP", testName = "TC_01", groups = {
			"P0" })
	public void verifyLocationSearchAndSRPRedirection() throws InterruptedException {
		comHomePage.serach();
		softAssert.assertTrue(comFilterPage.isCommercialFilterTabActive(),"Filter page did not open OR Commercial tab not selected!");
		softAssert.assertAll();
	}

	@Test(priority = 2, description = "Verify Buy/Rent toggle behavior", testName = "TC_02", groups = { "P0" })
	public void verifyRentToggleBehavior() throws InterruptedException {
		comHomePage.serach();
		comFilterPage.selectRentToggle();
		Assert.assertTrue(comFilterPage.isRentSelected(), "Rent toggle not selected!");
		comHomePage.clickViewPropertiesCTA();
		comSrpPage.waitForSRPPage();
		softAssert.assertTrue(comSrpPage.isRentSRPOpened(), "Rent SRP page did not open!");
		softAssert.assertAll();
	}

	@Test(priority = 3, description = "Verify View Properties redirection", testName = "TC_03", groups = { "P0" })
	public void verifyPropertiesRedirection() throws InterruptedException {
		comHomePage.serach();
		comFilterPage.selectRentToggle();
		comHomePage.clickViewPropertiesCTA();
		comSrpPage.waitForSRPPage();
		softAssert.assertTrue(comSrpPage.isRentSRPOpened(), "Rent SRP page did not open!");
		softAssert.assertAll();
	}

	@Test(priority = 4, description = "Verify Property Type multi-selection", testName = "TC_04", groups = { "P0" })
	public void verifyPropertyTypeMultiSelection() throws InterruptedException {
		comHomePage.serach();
		comFilterPage.selectRentToggle();
		comFilterPage.scrollToPropertyTypeSection();
		Thread.sleep(4000);
		comFilterPage.selectAllPropertyTypes();
		comHomePage.clickViewPropertiesCTA();
		comSrpPage.waitForSRPPage();
		softAssert.assertTrue(comSrpPage.isRentSRPOpened(), "SRP not opened with selected property types!");
		softAssert.assertAll();
	}

	@Test(priority = 5, description = "Verify Budget range filter", testName = "TC_05", groups = { "P1" })
	public void verifyBudgetAndAreaFilter() throws Exception {
		double maxPrice = 700000; 
		String coveredArea ="2000";
		comHomePage.serach();
		comFilterPage.selectRentToggle();
		comFilterPage.scrollToBudgetSection();
		comFilterPage.selectBudgetMax(maxPrice);
		comFilterPage.coverAreaFilter();
		comFilterPage.selectCoveredArea(coveredArea);
		Thread.sleep(4000);
		comFilterPage.clickShowProperties();
		softAssert.assertTrue(comSrpPage.isPropertyListingVisible(), "Properties not visible on SRP");
		softAssert.assertAll();
	}

	@Test(priority = 6, description = "Verify Office configuration filters", testName = "TC_06", groups = { "P1" })
	public void verifyOfficeConfigurationFilterRent() throws Exception {
		comHomePage.serach();
		comFilterPage.selectRentToggle();
		comFilterPage.scrollToPropertyTypeSection();
		Thread.sleep(3000);
		comHomePage.clickViewPropertiesCTA();
		comSrpPage.waitForSRPPage();
		softAssert.assertTrue(comSrpPage.isOfficeSRPOpened(), "Office SRP not opened");
		softAssert.assertAll();
	}

	@Test(priority = 7, description = "Verify Availability & Posted By filters", testName = "TC_07", groups = { "P1" })
	public void verifyAvailabilityAndPostedByFilter() throws Exception {
		comHomePage.serach();
		comFilterPage.selectRentToggle();
		comFilterPage.scrollToAdvanceFilters();
		comFilterPage.clickAdvanceFilters();
		comFilterPage.scrollToPostedBySection();
		Thread.sleep(4000);
		comFilterPage.selectOwnerOnly();
		comHomePage.clickViewPropertiesCTA();
		comSrpPage.waitForSRPPage();
		Thread.sleep(3000);
		softAssert.assertTrue(comSrpPage.isOwnerCTAVisible(), "Owner CTA not showing");
		softAssert.assertAll();
	}

	@Test(priority = 8, description = "Verify Business Type filter", testName = "TC_08", groups = { "P0" })

	public void verifyBusinessTypeFilter() throws InterruptedException {
		comHomePage.serach();
		comFilterPage.selectRentToggle();
		comFilterPage.scrollToPropertyTypeSection();
		Thread.sleep(4000);
		comFilterPage.selectShopShowroomBusinessType();
		Thread.sleep(4000);
		comFilterPage.scrollToBusinessTypeSection();
		softAssert.assertTrue(comFilterPage.isBusinessTypeSectionVisible(), "Business Type section not visible!");
		softAssert.assertAll();
	}

	@Test(priority = 9, description = "Verify SRP header, locality and city change", testName = "TC_09", groups = { "P1" })
	public void verifySrpHeaderLocalityChangeRent() throws Exception {
		String city = "Noida";
		String locality = "Sector 62";
		comHomePage.serach();
		comHomePage.replaceCity(city);
		comHomePage.clickDoneCTA();
		comFilterPage.selectRentToggle();
		comFilterPage.selectLocality(locality);
		comHomePage.clickViewPropertiesCTA();
		softAssert.assertTrue(comSrpPage.isCityPresentInTitle(locality), "Locality not showing in SRP title");
		softAssert.assertAll();
	}

	@Test(priority = 10, description = "Verify SRP quick filters", testName = "TC_10", groups = { "P1" })
	public void verifySrpQuickFilterRent() throws InterruptedException {
		comHomePage.serach();
		comFilterPage.selectRentToggle();
		comHomePage.clickViewPropertiesCTA();
		comSrpPage.waitForSRPPage();
		comSrpPage.clickCabinsFilter();
		comSrpPage.selectCabin2Plus();
		softAssert.assertTrue(comSrpPage.verifyCabinGreaterThan2(), "Cabin less than 2 found on SRP");
		softAssert.assertAll();
	}

	@Test(priority = 13, description = "Verify Contact CTA", testName = "TC_13", groups = { "P0" })
	public void verifyConatactCTA() throws Exception {
		comHomePage.serach();
		comFilterPage.selectRentToggle();
		comHomePage.clickViewPropertiesCTA();
		Thread.sleep(4000);
		comSrpPage.clickContactAgentCTA();
		softAssert.assertTrue(comSrpPage.isContactFormOpened(), "Contact form did not open after clicking Contact CTA");
		softAssert.assertAll();
	}

	@Test(priority = 14, description = "Verify GET PHONE NO CTA", testName = "TC_14", groups = { "P0" })
	public void verifyGetPhoneCTA() throws Exception {
		comHomePage.serach();
		comFilterPage.selectRentToggle();
		comHomePage.clickViewPropertiesCTA();
		Thread.sleep(4000);
		comSrpPage.clickGetPhoneCTA();
		softAssert.assertTrue(comSrpPage.isContactFormOpened(), "Contact form did not open");
		softAssert.assertAll();
	}

	@Test(priority = 15, description = "Verify wishlist Cta Functionality on Property card", testName = "TC_15", groups = {
			"P0" })
	public void verifyWishlistCTA() throws Exception {
		comHomePage.serach();
		comFilterPage.selectRentToggle();
		comHomePage.clickViewPropertiesCTA();
		Thread.sleep(4000);
		comSrpPage.clickWishlistIcon();
		softAssert.assertTrue(comSrpPage.isWishlistFormOpened(), "Wishlist login form did not open");
		softAssert.assertAll();
	}

	@Test(priority = 16, description = "Verify SRP navigation, lazy loading & no-result case", testName = "TC_16", groups = {
			"P0" })
	public void verifySRPLazyLoad() throws InterruptedException {
		String city = "Noida";
		comHomePage.serach();
		comHomePage.replaceCity(city);
		comHomePage.clickDoneCTA();
		comFilterPage.selectRentToggle();
		comHomePage.clickViewPropertiesCTA();
		softAssert.assertTrue(comSrpPage.srpLazyLoad(), "SRP Rent page did not load");
		softAssert.assertAll();
	}
}
