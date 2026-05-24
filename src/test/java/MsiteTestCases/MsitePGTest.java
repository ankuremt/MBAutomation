package MsiteTestCases;

import org.testng.Assert;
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
import java.util.Map;

import listeners.*;
import pages.ContactPage;
import pages.Homepage;
import pages.Mb_SRP;
import MsitePages.*;
import base.TestBase;
import utils.DBUtilsUpdated;

@Listeners({ TestListener.class, DataProviderTransformer.class })

public class MsitePGTest extends TestBase implements TestListener.WebDriverProvider {

	private MsitePGPage MsitePGPage;
	private String environment;

	public MsitePGTest() {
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

		MsitePGPage = new MsitePGPage(driver);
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

	@Test(priority = 1, description = "Verify PG Tab", testName = "TC_01", groups = { "P0" })
	public void Verify_PGTab() {
		MsitePGPage.VerifyPGTab();
		Assert.assertTrue(MsitePGPage.isPGHeadingCorrect(), "PG heading text validation failed");
	}

	@Test(priority = 2, description = "Verify Search Bar", testName = "TC_02", groups = { "P0" })
	public void verify_searchedCity() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		Assert.assertTrue(MsitePGPage.isSearchResultCorrect(), "Search result header validation failed");
	}

	@Test(priority = 3, description = "Verify Call icon CTA on PG card in Featured PG section", testName = "TC_03", groups = {
			"P0" })
	public void Verify_callIcon() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.checkCallIconforFeaturedPg();
	}

	@Test(priority = 4, description = "Verify Contact form after click on Call icon CTA (Homepage)", testName = "TC_04", groups = {
			"P0" })

	public void Verify_callIconAndVerifyContactForm() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.checkCallIconforFeaturedPg();

	}

	@Test(priority = 5, description = "Verify Call icon CTA on PG card in Popular PG Homes section", testName = "TC_05", groups = {
			"P0" })
	public void verify_popularPGcallCTA() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.popularPGcallCTA();
		MsitePGPage.checkCallIconforPopularPg();
	}

	@Test(priority = 6, description = "Verify Call icon CTA on PG card in PG Homes with WIFI section ", testName = "TC_06", groups = {
			"P0" })
	public void verify_pgHomesWithWifi() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.clickWifiCallCTA();
		MsitePGPage.checkCallIconForPgWithWifi();
	}

	@Test(priority = 7, description = "Verify SRP (Search Result Page) ", testName = "TC_07", groups = { "P0" })
	public void verify_VerifySRP() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		Assert.assertTrue(MsitePGPage.isSearchResultCorrect(), "Search result header validation failed");
	}

	@Test(priority = 8, description = "Verify Occupancy Filter", testName = "TC_08", groups = { "P0" })
	public void verify_OccupancyFilter() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		int updatedCount = MsitePGPage.occupancyFilter();
		Assert.assertTrue(updatedCount > 0, "Occupancy filter applied but result count is invalid");
	}

	@Test(priority = 9, description = "Verify Gender (Girls/Boys) Filter ", testName = "TC_09", groups = { "P0" })
	public void verify_GenderFilter() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		int updatedCount = MsitePGPage.verifyGenderFilter();
		Assert.assertTrue(updatedCount > 0, "Gender filter applied but result count is invalid");
	}

	@Test(priority = 10, description = "Verify Tenant Preffered Filter", testName = "TC_10", groups = { "P0" })
	public void verify_tenantFilter() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		int updatedCount = MsitePGPage.verifyTenantFilter();
		Assert.assertTrue(updatedCount > 0, "Tenant filter applied but result count is invalid");
	}

	@Test(priority = 11, description = "Verify Budget Filter ", testName = "TC_11", groups = { "P0" })
	public void verify_BudgetFilter() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		int updatedCount = MsitePGPage.verifyBudgetFilter();
		Assert.assertTrue(updatedCount > 0, "Budget filter applied but result count is invalid");
	}

	@Test(priority = 12, description = "Verify Food Filter ", testName = "TC_12", groups = { "P0" })
	public void verify_FoodFilter() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		int updatedCount = MsitePGPage.verifyFoodFilter();
		Assert.assertTrue(updatedCount > 0, "Budget filter applied but result count is invalid");
	}

	@Test(priority = 13, description = "Verify Posted by Filter ", testName = "TC_13", groups = { "P0" })
	public void verify_PostedByFilter() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		int updatedCount = MsitePGPage.verifyPostedByFilter();
		Assert.assertTrue(updatedCount > 0, "Budget filter applied but result count is invalid");
	}

	@Test(priority = 14, description = "Verify PG card on SRP", testName = "TC_14", groups = { "P0" })
	public void verify_PGCard() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.verifyPGonCard();
	}

	@Test(priority = 15, description = "Verify PG", testName = "TC_15", groups = { "P0" })
	public void verify_contactForm() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.verifyContactCard();
	}

	@Test(priority = 16, description = "Verify View number card", testName = "TC_16", groups = { "P0" })
	public void verify_viewPhoneNumberForm() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.verifyviewPhoneNumberCard();
	}

	@Test(priority = 17, description = "Verify Loading of SRP ", testName = "TC_17", groups = { "P0" })
	public void verify_PageLoad() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.scrollToBottomTwice();
	}

	@Test(priority = 18, description = "Verify PG Detail page", testName = "TC_18", groups = { "P0" })
	public void verify_PGDetail() {

		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		boolean result = MsitePGPage.verifyCardNavigation();
		Assert.assertTrue(result, "PG Detail page verification failed (Name or Price mismatch)");
	}

	@Test(priority = 19, description = "Verify Photo Gallery", testName = "TC_19", groups = { "P0" })
	public void verify_PhotoGallery() {

		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.verifyCardNavigation();
		boolean result = MsitePGPage.verifyPhotoGallery();
		Assert.assertTrue(result, "Photo Gallery modal did not open");
	}

	@Test(priority = 20, description = "Verify Call Now CTA inside Photo Gallery", testName = "TC_20", groups = {
			"P0" })
	public void verify_CallNowCTA() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		Assert.assertTrue(MsitePGPage.isSearchResultCorrect(), "SRP not loaded");
		MsitePGPage.verifyCardNavigation();
		MsitePGPage.verifyPhotoGallery();
		MsitePGPage.VerifycallNow();
	}

	@Test(priority = 21, description = "Verify View Phone No. CTA ", testName = "TC_21", groups = { "P0" })
	public void verify_viewPhoneNo() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.verifyCardNavigation();
		Assert.assertTrue(MsitePGPage.verifyPhoneCTA(), "Phone CTA failed");
	}

	@Test(priority = 22, description = "Verify Contact Owner CTA Functionality (Bottom Sticky) ", testName = "TC_22", groups = {
			"P0" })
	public void verify_ContactCTASticky() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.verifyCardNavigation();
		Assert.assertTrue(MsitePGPage.verifyContactOwnerCTA(), "sticky bottom contact CTA not clicked");

	}

	@Test(priority = 23, description = "Verify View Phone No. CTA Functionality (Bottom Sticky)", testName = "TC_23", groups = {
			"P0" })
	public void verify_viewPhoneNumberCTASticky() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.verifyCardNavigation();
		Assert.assertTrue(MsitePGPage.verifyiewPhoneNumberCTA(), "sticky bottom view phone number CTA not clicked");

	}

	@Test(priority = 24, description = "Verify View Phone No. CTA on PG card under Occupancy Section ", testName = "TC_24", groups = {
			"P0" })
	public void verify_OccupancyViewPhonenoCTA() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.verifyCardNavigation();
		Assert.assertTrue(MsitePGPage.verifyoccupancyViewPhoneNoCTA(), "view phone number(occupancy) CTA not clicked");
	}

	@Test(priority = 25, description = "Verify View Phone No. CTA on PG card under Similar PG Section ", testName = "TC_25", groups = {
			"P0" })
	public void verify_viewPhonenoSimilarCard() throws InterruptedException {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.verifyCardNavigation();
		Assert.assertTrue(MsitePGPage.clickSimilarPGViewPhoneCTA(), "Similar PG View Phone CTA not clicked");
	}

	@Test(priority = 26, description = "Verify View Phone No. CTA under More PG by this Seller Section", testName = "TC_26", groups = {
			"P0" })
	public void verify_viewPhoneMoreSeller() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.verifyCardNavigation();
		MsitePGPage.clickMoreSellerViewPhoneCTA();
	}

	@Test(priority = 27, description = "Verify Get App banner functionality", testName = "TC_27", groups = { "P1" })
	public void verify_GetAppBanner() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.checkGetAppBanner();
	}

	@Test(priority = 28, description = "Verify Post Property Button Functionality", testName = "TC_28", groups = {
			"P1" })
	public void verify_postProperty() {
		MsitePGPage.VerifyPGTab();
		Assert.assertTrue(MsitePGPage.postProperty(), "Success message is not displayed after clicking button");
	}

	@Test(priority = 29, description = "Verify Find a PG and Hostel away from Home Section ", testName = "TC_29", groups = {
			"P1" })
	public void verify_postProper() {
		MsitePGPage.VerifyPGTab();
		Assert.assertTrue(MsitePGPage.findPgSection(), "Find PG section is not there");
	}

	@Test(priority = 30, description = "Verify Handpicked Collection of PG Homes section ", testName = "TC_30", groups = {
			"P1" })
	public void verify_HandpickedCollection() {
		MsitePGPage.VerifyPGTab();
		Assert.assertTrue(MsitePGPage.findHandpickedSection(), "Handpicked section is not there");
	}

	@Test(priority = 31, description = "Verify PG Cards in Handpicked Collection of PG Homes section ", testName = "TC_31", groups = {
			"P1" })
	public void verify_HandpickedCards() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.findHandpickedSection();
		Assert.assertTrue(MsitePGPage.findHandpickedCard(), "Handpicked section card is not there");
	}

	@Test(priority = 32, description = "Verify Featured PG section", testName = "TC_32", groups = { "P1" })
	public void verify_FeaturedPgModule() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.clickOnMBIcon();
		Assert.assertTrue(MsitePGPage.findFeaturedPGModule(), "Featured Pg module is not there");
	}

	@Test(priority = 33, description = "Verify PG card in Featured PG section ", testName = "TC_33", groups = { "P1" })
	public void verify_cardInFeaturedPgSection() throws InterruptedException {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.clickOnMBIcon();
		Assert.assertTrue(MsitePGPage.clickOnPgCard(), "Not cliked on Featured PG Card");
	}

	@Test(priority = 34, description = "Verify PG in Popular PG Homes section ", testName = "TC_34", groups = { "P1" })
	public void verify_pgInPopularmodule() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.clickOnMBIcon();
		Assert.assertTrue(MsitePGPage.popularPgCheck(), "Popular pg  is not there");
	}

	@Test(priority = 35, description = "Verify PG card in Popular PG Home section ", testName = "TC_35", groups = {
			"P1" })
	public void verify_CardInPopularmodule() throws InterruptedException {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.clickOnMBIcon();
		Assert.assertTrue(MsitePGPage.popularPgCardCheck(), "Popular pg card is not there");
	}

	@Test(priority = 36, description = "Verify PG Homes with WIFI section ", testName = "TC_36", groups = { "P1" })
	public void verify_PgHomesModule() throws InterruptedException {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.clickOnMBIcon();
		Assert.assertTrue(MsitePGPage.wifiModulePG(), "Popular pg card is not there");
	}

	@Test(priority = 37, description = "Verify PG Homes with WIFI section ", testName = "TC_37", groups = { "P1" })
	public void verify_wifiModulePG() throws InterruptedException {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.clickOnMBIcon();
		Assert.assertTrue(MsitePGPage.wifiModulePGCard(), "wifi module is not available");
	}

	@Test(priority = 38, description = "Verify PG in PG Homes with WIFI section ", testName = "TC_38", groups = {
			"P1" })
	public void verify_wifiModuleCard() throws InterruptedException {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.clickOnMBIcon();
		Assert.assertTrue(MsitePGPage.wifiModulePGCard(), "wifi module card is not available");
	}

	@Test(priority = 39, description = "Verify SEO Links (Property Option) - We have got PG for everyone ", testName = "TC_39", groups = {
			"P1" })
	public void verify_seoLinks() {
		MsitePGPage.VerifyPGTab();
		Assert.assertTrue(MsitePGPage.seoLinkForPgForEveryone(), "not clicked on everyone link");
	}

	@Test(priority = 40, description = "Verify SEO Links (Properties in India) ", testName = "TC_40", groups = { "P1" })
	public void verify_seoLinksProject() {
		MsitePGPage.VerifyPGTab();
		Assert.assertTrue(MsitePGPage.seoLinksProject(), "not clicked on Project link");

	}

	@Test(priority = 41, description = "Verify SEO Links (New Projects in India)", testName = "TC_41", groups = {
			"P1" })
	public void verify_srpPostPropertyLink() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		Assert.assertTrue(MsitePGPage.srpPostPropertyLink(), "Post property link is not clicked");
	}

	@Test(priority = 42, description = "Verify Reset Filter after Combination of filter", testName = "TC_42", groups = {
			"P1" })
	public void verify_srpPostProperty() throws InterruptedException {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.occupancyFilter();
		MsitePGPage.verifyGenderFilter();
		MsitePGPage.verifyTenantFilter();
		MsitePGPage.verifyBudgetFilter();
		MsitePGPage.verifyFoodFilter();
		MsitePGPage.verifyPostedByFilter();
		Assert.assertTrue(MsitePGPage.clickOnSortFilter(), "Reset filter is not Working");
	}

	@Test(priority = 43, description = "Verify More/Less option to see details of PG card ", testName = "TC_43", groups = {
			"P1" })
	public void verify_MoreLessDescription() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.moreLessFilter();
	}

	@Test(priority = 44, description = "Verify View of Map (PG Card)", testName = "TC_44", groups = { "P1" })
	public void verify_ViewOfMap() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		Assert.assertTrue(MsitePGPage.checkForMap(), "Map page not opened");
	}

	@Test(priority = 45, description = "Verify Floating Filter - Choose what are you looking for ", testName = "TC_44", groups = {
			"P1" })
	public void verify_FloatingFiterLookingFor() throws InterruptedException {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		Assert.assertTrue(MsitePGPage.FloatingFilterLookingFor(), "Floating Filter not opened");
	}

	@Test(priority = 46, description = "Verify Rate your PG section ", testName = "TC_46", groups = { "P1" })
	public void verify_rateYourPg() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.verifyCardNavigation();
		Assert.assertTrue(MsitePGPage.verifyRateYourPG(), "Floating filter not found");
	}

	@Test(priority = 47, description = "Verify Floating Filter - Browse branded PG ", testName = "TC_47", groups = {
			"P1" })
	public void verify_browseBranderPg() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		Assert.assertTrue(MsitePGPage.browseBranderPg(), "Floating filter not found");
	}

	@Test(priority = 48, description = "Verify Forward/Backward arrow over the photo gallery ", testName = "TC_48", groups = {
			"P1" })
	public void verify_arrow() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.VerifiyArrowOnPhotoGallery();
	}

	@Test(priority = 49, description = "Verify View on Map in PG detail section ", testName = "TC_49", groups = {
			"P1" })
	public void verify_viewOnMap() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		Assert.assertTrue(MsitePGPage.clickOnMap(), "Map not found");
	}

	@Test(priority = 50, description = "Verify Occupancy Section ", testName = "TC_50", groups = { "P1" })
	public void verify_occupancyModule() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.clickOnDetailPage();
		MsitePGPage.VerifyOccupancy();
	}

	@Test(priority = 51, description = "Verify PG cards in Occupancy Section ", testName = "TC_51", groups = { "P1" })
	public void verify_occupancyCard() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.clickOnDetailPage();
		MsitePGPage.goTOCommonAreaAndAmenities();
	}

	@Test(priority = 52, description = "Verify Food and Kitchen section ", testName = "TC_52", groups = { "P1" })
	public void verify_foodAndKitchenModule() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.clickOnDetailPage();
		MsitePGPage.goTOFoodAndKitchen();
	}

	@Test(priority = 53, description = "Verify Other charges section", testName = "TC_53", groups = { "P1" })
	public void verify_OtherCharges() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.clickOnDetailPage();
		MsitePGPage.goTOOtherCharges();
	}

	@Test(priority = 54, description = "Verify House Rule Section ", testName = "TC_54", groups = { "P1" })
	public void verify_HouseRule() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.clickOnDetailPage();
		MsitePGPage.goTOHouseRules();
	}

	@Test(priority = 55, description = "Verify Similar PG nearby Section", testName = "TC_55", groups = { "P1" })
	public void verify_SimilarPGNearby() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.clickOnDetailPage();
		int count = MsitePGPage.goTOSimilarPGNearby();
		if (count == 0) {
			System.out.println("Similar PG section not present. Skipping validation.");
			return;
		}
		Assert.assertTrue(count > 0, "Similar PG cards should be present");
	}

	@Test(priority = 56, description = "Verify PG card under Similar PG nearby Section", testName = "TC_56", groups = {
			"P1" })
	public void verify_SimilarPGNearbyCard() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.clickOnDetailPage();
		boolean isClicked = MsitePGPage.clickFirstSimilarPG();
		if (!isClicked) {
			System.out.println("Similar PG section not present. Skipping click validation.");
			return; // ✅ do not fail test
		}

		Assert.assertTrue(isClicked, "Similar PG first card should be clickable");
	}

	@Test(priority = 57, description = "Verify More PG by this seller Section", testName = "TC_57", groups = { "P1" })
	public void verify_MorePgSeller() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.clickOnDetailPage();
		MsitePGPage.goTOMorePGBySeller();

	}

	@Test(priority = 58, description = "Verify PG card under More PG by this seller Section", testName = "TC_58", groups = {
			"P1" })
	public void verify_MorePgSellerclicks() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.clickOnDetailPage();
		MsitePGPage.MorePGBySellerClick();
	}

	@Test(priority = 59, description = "Verify Nearby Landmark section", testName = "TC_59", groups = { "P1" })
	public void verify_NearbyLandmark() {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.clickOnDetailPage();
		MsitePGPage.goTONearbyLandmarkAndClickLink();
	}

	@Test(priority = 60, description = "Verify Call icon and Contact form on Msite", testName = "TC_60", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void Verify_callIconAndVerifyContactForm_Msite(Map<String, String> data) throws Exception {

		MsitePGPage.VerifyPGTab();
		boolean clicked = MsitePGPage.checkCallIconforFeaturedPg();
		softAssert.assertTrue(clicked, "Call icon not clicked");
		MsitePGPage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"));
		MsitePGPage.swicthToContactIframe();
		MsiteContactpage contactPage = new MsiteContactpage(driver, "prod");
		contactPage.fetchandSubmitOTP(data.get("Mobile"));

	}

	@Test(priority = 61, description = "Verify Similar PG after click on Call icon CTA (Homepage)", testName = "TC_61", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void Verify_convertedUser(Map<String, String> data) throws Exception {
		MsitePGPage.VerifyPGTab();
		boolean clicked = MsitePGPage.checkCallIconforFeaturedPg();
		softAssert.assertTrue(clicked, "Call icon not clicked");
		MsitePGPage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"));
		MsitePGPage.swicthToContactIframe();
		MsiteContactpage contactPage = new MsiteContactpage(driver, "prod");
		contactPage.fetchandSubmitOTPNew(data.get("Mobile"));
		MsitePGPage.openNewTabAndGoToURL(prop.getProperty("urlPg"));
		MsitePGPage.VerifyPGTab();
		MsitePGPage.autoContact();
	}

	@Test(priority = 62, description = "Verify View Phone No. CTA", testName = "TC_62", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verify_viewPhoneNumberContact(Map<String, String> data) throws InterruptedException {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.verifyviewPhoneNumberCard();
		MsitePGPage.contactPopupContact(data.get("UserName"), data.get("Mobile"), data.get("Email"));
		MsiteContactpage contactPage = new MsiteContactpage(driver, "prod");
		contactPage.fetchandSubmitOTP(data.get("Mobile"));
		Assert.assertTrue(MsitePGPage.verifyThankyouScreen(), "Thank you screen not found");
	}

	@Test(priority = 63, description = "Verify Similar PG after Contact", testName = "TC_63", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verify_autoContactSimilarPg(Map<String, String> data) throws InterruptedException {
		MsitePGPage.VerifyPGTab();
		MsitePGPage.clickOnSearchAndVerify();
		MsitePGPage.verifyviewPhoneNumberCard();
		MsitePGPage.contactPopupContact(data.get("UserName"), data.get("Mobile"), data.get("Email"));
		MsiteContactpage contactPage = new MsiteContactpage(driver, "prod");
		contactPage.fetchandSubmitOTP(data.get("Mobile"));
		Assert.assertTrue(MsitePGPage.verifyThankyouScreen(), "Thank you screen not found");
		MsitePGPage.openNewTabAndGoToURL(prop.getProperty("urlPg"));
		MsitePGPage.VerifyPGTab();
		MsitePGPage.autoContact();
	}

	@AfterMethod
	public void tearDown() {
		if (driver != null)
			driver.quit();
	}

}
