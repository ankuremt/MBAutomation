package MsiteTestCases;

import java.lang.reflect.Method;
import java.util.List;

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

import MsitePages.MsiteCommercialFilterPage;
import MsitePages.MsiteCommercialHomePage;
import MsitePages.MsiteCommercialLDPpage;
import MsitePages.MsiteCommercialSRPPage;
import base.TestBase;
import listeners.DataProviderTransformer;
import listeners.TestListener;
import pages.ContactPage;
import pages.Homepage;
import pages.Mb_SRP;
import utils.DBUtilsUpdated;

@Listeners({ TestListener.class, DataProviderTransformer.class })
public class MsiteCommercialSRPBuyTest extends TestBase implements TestListener.WebDriverProvider {

	private MsiteCommercialSRPPage comSrpPage;
	private MsiteCommercialFilterPage comFilterPage;
	private String environment;
	private MsiteCommercialHomePage comHomePage;

	public MsiteCommercialSRPBuyTest() {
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
	public void verifyLocationSearchAndSRPRedirection() {
		comHomePage.serach();
		softAssert.assertTrue(comFilterPage.verifyFilterPageOpen(),"Verify user lands on Filter page before SRP is not working");
		softAssert.assertAll();
	}

	@Test(priority = 2, description = "Verify Buy/Rent toggle behavior", testName = "TC_02", groups = { "P0" })
	public void verifyRentToggleBehavior() {
		comHomePage.serach();
		comFilterPage.openSRPDirectFlow();
		comSrpPage.waitForSRPPage();
		softAssert.assertTrue(comSrpPage.verifyBuySRPOpen(),"Verify Buy/Rent toggle behavior is not working");
		softAssert.assertAll();
	}

	@Test(priority = 3, description = "Verify View Properties redirection", testName = "TC_03", groups = { "P0" })
	public void verifyPropertiesRedirection() {
		comHomePage.serach();
		comHomePage.clickViewPropertiesCTA();
		comSrpPage.waitForSRPPage();
		softAssert.assertTrue(comSrpPage.isBuySRPOpened(),"Verify View Properties redirection is not working");
		softAssert.assertAll();
	}

	@Test(priority = 4, description = "Verify Business Type filter", testName = "TC_04", groups = { "P0" })
	public void verifyBusinessTypeFilter() {
		comHomePage.serach();
		comFilterPage.waitForFilterPage();
		comFilterPage.selectBusinessTypeFlow();
		softAssert.assertTrue(comFilterPage.isBusinessTypeSectionVisible(),"Verify Business Type filter is not working");
		softAssert.assertAll();
	}

	@Test(priority = 5, description = "Verify Budget & Covered Area filters", testName = "TC_05", groups = { "P0" })
	public void verifyBudgetAndAreaFilter() throws InterruptedException {
		String city = "Noida";
		comHomePage.serach();
		softAssert.assertTrue(comFilterPage.isCommercialFilterTabActive());
		comHomePage.replaceCity(city);
		Thread.sleep(4000);
		comHomePage.clickDoneCTA();
		comFilterPage.applyFilter();
		comFilterPage.clickShowProperties();
		softAssert.assertTrue(comSrpPage.isPropertyListingVisible(),"Verify Budget & Covered Area filters is not working");
		softAssert.assertAll();
	}

	@Test(priority = 6, description = "Verify Office configuration filters", testName = "TC_06", groups = { "P1" })
	public void verifyOfficeConfigurationFilterBuy() throws Exception {
		String city = "Noida";
		comHomePage.serach();
		comHomePage.replaceCity(city);
		comHomePage.clickDoneCTA();
		comFilterPage.scrollToPropertyTypeSection();
		Thread.sleep(3000);
		comHomePage.clickViewPropertiesCTA();
		comSrpPage.waitForSRPPage();
		softAssert.assertTrue(comSrpPage.isOfficeSRPOpened(), "Office SRP not opened");
		softAssert.assertAll();
	}

	@Test(priority = 7, description = "Verify Amenities filters", testName = "TC_07", groups = { "P1" })
	public void verifyAmenitiesFilters() throws Exception {
		comHomePage.serach();
		comFilterPage.verifyAminitiesFilter();
		comHomePage.clickViewPropertiesCTA();
		comSrpPage.waitForSRPPage();
		softAssert.assertTrue(comSrpPage.isPantrySelected(), "Pantry filter not selected");
		softAssert.assertTrue(comSrpPage.isParkingSelected(), "Parking filter not selected");
		softAssert.assertAll();
	}

	@Test(priority = 8, description = "Verify Availability & Possession", testName = "TC_08", groups = { "P1" })
	public void VerifyAvailabilityPossession() throws Exception {
		comHomePage.serach();
		comFilterPage.scrollToAdvanceFilters();
		comFilterPage.clickAdvanceFilters();
		comFilterPage.scrollToPossesionSection();
		comFilterPage.selectUnderconstruction();
		comHomePage.clickViewPropertiesCTA();
		comSrpPage.waitForSRPPage();
		softAssert.assertTrue(comSrpPage.verifyUnderConstruction(),
				"Ready to Move filter is Present in underconstruction filter");
		softAssert.assertAll();
	}

	@Test(priority = 9, description = "Verify Posted By filter", testName = "TC_09", groups = { "P1" })
	public void verifyPostedByFilterBuy() throws Exception {
		comHomePage.serach();
		comFilterPage.scrollToAdvanceFilters();
		comFilterPage.clickAdvanceFilters();
		comFilterPage.scrollToPostedBySection();
		Thread.sleep(4000);
		comFilterPage.selectAgent();
		comHomePage.clickViewPropertiesCTA();
		comSrpPage.waitForSRPPage();
		Thread.sleep(3000);
		softAssert.assertTrue(comSrpPage.isAgentCTAVisible(), "Agent CTA not showing");
		softAssert.assertAll();
	}

	@Test(priority = 10, description = "Verify Apply All Filters", testName = "TC_10", groups = { "P1" })
	public void verifyApplyAllFilters() throws InterruptedException {
		String city = "Noida";
		double maxPrice = 45000000; 
		String coveredarea ="2000";
		comHomePage.serach();
		comHomePage.replaceCity(city);
		comHomePage.clickDoneCTA();
		Thread.sleep(4000);
		comFilterPage.selectBudgetMax(maxPrice);
		comFilterPage.applyFilter();
		comFilterPage.selectCoveredArea(coveredarea);
		comFilterPage.selectUnderconstruction();
		comFilterPage.scrollToPentrySection();
		comFilterPage.selectDry();
		comFilterPage.scrollToParkingSection();
		comFilterPage.select2plus();
		comHomePage.clickViewPropertiesCTA();
		comSrpPage.waitForSRPPage();
		Thread.sleep(3000);
		softAssert.assertTrue(comSrpPage.verifyMultipleFiltersApplied(), "Filters not applied on SRP");
		softAssert.assertAll();
	}

	@Test(priority = 11, description = "Verify SRP header, locality and city change", testName = "TC_11", groups = {
			"P1" })
	public void verifySrpHeaderLocalityChangeBuy() throws Exception {
		String city = "Noida";
		String locality = "Sector 62";
		comHomePage.serach();
		Assert.assertTrue(comFilterPage.isCommercialFilterTabActive(), "Filter page not opened");
		comHomePage.replaceCity(city);
		comHomePage.clickDoneCTA();
		comFilterPage.selectLocality(locality);
		comHomePage.clickViewPropertiesCTA();
		softAssert.assertTrue(comSrpPage.isCityPresentInTitle(locality), "Locality not showing in SRP title");
		softAssert.assertAll();
	}

	@Test(priority = 12, description = "Verify SRP quick filters", testName = "TC_12", groups = { "P1" })
	public void verifySrpQuickFilterBuy() throws InterruptedException {
		comHomePage.serach();
		comHomePage.clickViewPropertiesCTA();
		comSrpPage.waitForSRPPage();
		comSrpPage.clickCabinsFilter();
		comSrpPage.selectCabin2Plus();
		softAssert.assertTrue(comSrpPage.verifyCabinGreaterThan2(), "Cabin less than 2 found on SRP");
		softAssert.assertAll();
	}

	@Test(priority = 15, description = "Verify Contact CTA", testName = "TC_15", groups = { "P0" })
	public void verifyConatactCTA() throws InterruptedException {
		String city = "Noida";
		comHomePage.serach();
		softAssert.assertTrue(comFilterPage.isCommercialFilterTabActive());
		comHomePage.replaceCity(city);
		comHomePage.citySelect();
		softAssert.assertTrue(comSrpPage.isSRPPageLoaded(city));
		softAssert.assertTrue(comSrpPage.isPropertyListingVisible());
		comSrpPage.clickContactAgentCTA();
		softAssert.assertTrue(comSrpPage.isContactFormOpened(), "Verify Contact CTA is not working");
		softAssert.assertAll();
	}

	@Test(priority = 16, description = "Verify GET PHONE NO CTA", testName = "TC_16", groups = { "P0" })
	public void verifyGetPhoneCTA() throws InterruptedException {
		String city = "Noida";
		comHomePage.serach();
		softAssert.assertTrue(comFilterPage.isCommercialFilterTabActive());
		comHomePage.replaceCity(city);
		comHomePage.citySelect();
		softAssert.assertTrue(comSrpPage.isSRPPageLoaded(city));
		comSrpPage.clickGetPhoneCTA();
		softAssert.assertTrue(comSrpPage.verifyGetPhoneWhatsAppRedirection(),"❌ WhatsApp redirection failed");
		softAssert.assertAll();
	}

	@Test(priority = 17, description = "Verify wishlist Cta Functionality on Property card", testName = "TC_17", groups = {
			"P0" })
	public void verifyWishlistCTA() throws InterruptedException {
		String city = "Noida";
		comHomePage.serach();
		softAssert.assertTrue(comFilterPage.isCommercialFilterTabActive());
		comHomePage.replaceCity(city);
		comHomePage.citySelect();
		softAssert.assertTrue(comSrpPage.isSRPPageLoaded(city));
		comSrpPage.clickWishlistIcon();
		softAssert.assertTrue(comSrpPage.isWishlistFormOpened(),"Verify wishlist Cta Functionality on Property card is not working");
		softAssert.assertAll();
	}

	@Test(priority = 18, description = "Verify SRP navigation, lazy loading & no-result case", testName = "TC_18", groups = {
			"P0" })
	public void verifySRPLazyLoad() throws InterruptedException {
		String city = "Noida";
		comHomePage.serach();
		softAssert.assertTrue(comFilterPage.isCommercialFilterTabActive(), "Filter page not opened");
		comHomePage.replaceCity(city);
		comHomePage.citySelect();
		softAssert.assertTrue(comSrpPage.srpLazyLoad(), "SRP Buy page did not load");
		softAssert.assertAll();
	}

	@Test(priority = 19, description = "Validate SRP prices within selected budget for Commercial Office Space",testName = "TC_19", groups = { "P0" })
	public void verifyOfficePriceValidation() throws InterruptedException {

		String city = "Noida";
		double minPrice = 0; 
		double maxPrice = 40000000;  
		String coveredarea ="2000";
		comHomePage.serach();
		comHomePage.replaceCity(city);
		Thread.sleep(3000);
		comHomePage.clickDoneCTA();
		comFilterPage.scrollToBudgetSection();
		comFilterPage.selectBudgetMax(maxPrice);
		comFilterPage.applyFilter();
		comFilterPage.selectCoveredArea(coveredarea);
		comFilterPage.clickShowProperties();
		Thread.sleep(6000);
		softAssert.assertTrue(comSrpPage.verifyPriceInRange(minPrice, maxPrice),"❌ Some properties have price outside selected range");
		softAssert.assertAll();
	}
	@Test(priority = 20, description = "Validate SRP prices within selected budget for Shops Showrooms",testName = "TC_20", groups = { "P0" })
	public void verifyShopsPriceValidation() throws InterruptedException {

		String city = "Noida";
		double minPrice = 0; 
		double maxPrice = 45000000; 
		String coveredarea ="200";
		comHomePage.serach();
		comHomePage.replaceCity(city);
		Thread.sleep(3000);
		comHomePage.clickDoneCTA();
		comFilterPage.selectCommercialOfficeSpaceType();
		comFilterPage.selectShopShowroomBusinessType();
		comFilterPage.scrollToBudgetSection();
		comFilterPage.selectBudgetMax(maxPrice);
		comFilterPage.applyFilter();
		comFilterPage.selectCoveredArea(coveredarea);
		comFilterPage.clickShowProperties();
		Thread.sleep(10000);
		softAssert.assertTrue(comSrpPage.verifyPriceInRange(minPrice, maxPrice),"❌ Some properties have price outside selected range");
		softAssert.assertAll();
	}
	@Test(priority = 21, description = "Validate SRP prices within selected budget for Other Commercial",testName = "TC_21", groups = { "P0" })
	public void verifyOtherPriceValidation() throws InterruptedException {

		String city = "Noida";
		double minPrice = 0; 
		double maxPrice = 45000000; 
		String coveredarea ="200";
		comHomePage.serach();
		comHomePage.replaceCity(city);
		Thread.sleep(3000);
		comHomePage.clickDoneCTA();
		comFilterPage.selectCommercialOfficeSpaceType();
		comFilterPage.selectOtherCommercialType();
		comFilterPage.scrollToBudgetSection();
		comFilterPage.selectBudgetMax(maxPrice);
		comFilterPage.applyFilter();
		comFilterPage.selectCoveredArea(coveredarea);
		comFilterPage.clickShowProperties();
		Thread.sleep(10000);
		softAssert.assertTrue(comSrpPage.verifyPriceInRange(minPrice, maxPrice),"❌ Some properties have price outside selected range");
		softAssert.assertAll();
	}
}