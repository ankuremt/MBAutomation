package search_testcases;

import java.lang.reflect.Method;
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

import base.TestBase;
import listeners.*;
import pages.HomeInteriorPage;
import utils.DBUtilsUpdated;
import utils.DataProviders;
import utils.TestUtil;

/**
 * HomeInteriorTest — covers TC_01 .. TC_85 for the Home Interior product
 * (https://www.magicbricks.com/home-interior/).
 *
 * Section map:
 *   TC_01-03  Homepage Landing
 *   TC_04-05  SRP Landing
 *   TC_06-15  Homepage: Contact Form (Our Top Interior Designers)
 *   TC_16-21  Quick Estimate: Full house
 *   TC_22-32  Quick Estimate: Kitchen and Wardrobes
 *   TC_33-37  Homepage: Internal Expo Banner
 *   TC_38-48  One Stop Shop section + BHK SRP page
 *   TC_49-74  Interior Design Solutions for You — three carousels
 *   TC_75-81  Homepage: How it works → Get Free Quotation
 *   TC_82-85  Homepage: Have a Question on your mind? → Request Callback
 */
@Listeners({ TestListener.class, DataProviderTransformer.class })

public class HomeInteriorTest extends TestBase implements TestListener.WebDriverProvider {

	private HomeInteriorPage homeInterior;
	private String environment;
	private String homeInteriorUrl;
	private String homepageUrl;
	private Map<String, String> data;

	public HomeInteriorTest() {
		super();
	}

	@Parameters({ "env" })
	@BeforeClass
	public void initializeBrowser(@Optional("prod") String env) {

		if (env == null || env.isEmpty()) {
			env = "stg";
		}
		this.environment = env;
		logger.info("Test class loaded. Environment: {}", environment);

	}

	@Override
	public WebDriver getDriver() {
		return driver;
	}

	@SuppressWarnings("unchecked")
	@BeforeMethod
	public void setup(Method method) {
		super.setup("web");
		homeInterior = new HomeInteriorPage(driver, environment);
		softAssert = new SoftAssert();
		DBUtilsUpdated.setEnvironment(environment);

		switch (environment.toLowerCase()) {
		case "stg":
			homepageUrl = prop.getProperty("urlstaging");
			break;
		case "prod":
			homepageUrl = prop.getProperty("url");
			break;
		default:
			throw new RuntimeException("Unknown environment: " + environment);
		}
		homeInteriorUrl = prop.getProperty("home_interior_url");

        if(homeInteriorUrl == null || homeInteriorUrl.isEmpty()) {
            throw new RuntimeException("Home Interior URL is not configured: " + homeInteriorUrl);
        }

		driver.get(homeInteriorUrl);

		// Load test data
		Object[][] allData = new DataProviders().getData(method);
		data = (Map<String, String>) allData[0][0];
	}

	@AfterMethod(alwaysRun = true)

	public void tearDown()

	{
		if (driver != null)
			driver.quit();
	}

	// =====================================================================
	// Homepage Landing
	// =====================================================================

	// Test: Direct land on Home Interior homepage
	@Test(priority = 1, description = "Verify user can directly land on Home Interior using direct link", testName = "TC_01", groups = { "P0" })
	public void directLandHomeInterior() {
		softAssert.assertTrue(homeInterior.isOnHomeInteriorHomepage(),
				"Did not land on Home Interior homepage via direct URL");
		softAssert.assertTrue(homeInterior.isHeroVisible(), "Hero heading/sub-heading not visible");
		softAssert.assertEquals(homeInterior.getBreadcrumbTail(), "Home Interior",
				"Breadcrumb tail does not read 'Home Interior'");
		softAssert.assertTrue(homeInterior.isWhyChooseUsVisible(), "'Why choose us?' section not visible");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		reportLogger.info("Landed on Home Interior homepage via direct URL");
		softAssert.assertAll();
	}

	// Test: Land on Home Interior via footer link
	@Test(priority = 2, description = "Verify user can land on Home Interior using footer link", testName = "TC_02", groups = { "P1" })
	public void landViaFooter() {
		homeInterior.openViaFooter(homepageUrl);
		softAssert.assertTrue(homeInterior.isOnHomeInteriorHomepage(),
				"Did not land on Home Interior homepage via footer link");
		softAssert.assertTrue(homeInterior.isHeroVisible(), "Hero heading not visible after footer click");
		softAssert.assertEquals(homeInterior.getBreadcrumbTail(), "Home Interior",
				"Breadcrumb tail does not read 'Home Interior'");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		reportLogger.info("Landed on Home Interior homepage via footer link");
		softAssert.assertAll();
	}

	// Test: Land on Home Interior via top navigation
	// Top-nav 'Home Interior Design Services' link goes to /home-interior/home_int_lp,
	// which is the LP variant (not the / homepage). Verify LP-specific markers.
	@Test(priority = 3, description = "Verify user can land on Home Interior from Top Navigation", testName = "TC_03", groups = { "P0" })
	public void landViaTopNav() {
		driver.get(homepageUrl);
		TestUtil.waitForPageToLoad(driver);
		homeInterior.openViaTopNavigation();
		softAssert.assertTrue(homeInterior.getCurrentUrl().contains("/home-interior/home_int_lp"),
				"Did not navigate to Home Interior LP via top-nav");
		softAssert.assertTrue(homeInterior.isBeginYourDreamSpaceVisible(),
				"'Begin your dream space here' form not visible on Home Interior LP");
		String selectedCity = homeInterior.getLpSelectedCity();
		softAssert.assertFalse(selectedCity.isEmpty(),
				"City dropdown does not show a selected city on Home Interior LP");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		reportLogger.info("Landed on Home Interior LP via top navigation; selected city: " + selectedCity);
		softAssert.assertAll();
	}

	// =====================================================================
	// SRP Landing
	// =====================================================================

	// Test: SRP via Top Navigation dropdown (geo-driven city; valid only for Bangalore and NCR)
	@Test(priority = 4, description = "Verify user lands on SRP via Top Navigation dropdown (geo city)", testName = "TC_04", groups = { "P0" })
	public void srpViaTopNavDropdown() {
		driver.get(homepageUrl);
		TestUtil.waitForPageToLoad(driver);
		homeInterior.openSrpViaTopNavigationDropdown();
		String currentUrl = homeInterior.getCurrentUrl().toLowerCase();
		softAssert.assertTrue(currentUrl.contains("/home-interior/interior-designers-in-"),
				"Did not redirect to interior-designers-in-<city> SRP. URL: " + currentUrl);
		softAssert.assertTrue(currentUrl.contains("inc=topnavigation"),
				"Top-nav inc parameter missing on SRP. URL: " + currentUrl);
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		reportLogger.info("Landed on Home Interior SRP via top navigation dropdown: " + currentUrl);
		softAssert.assertAll();
	}

	// Test: SRP via city selection on homepage
	@Test(priority = 5, description = "Verify user lands on SRP using city selection on homepage", testName = "TC_05", groups = { "P0" })
	public void srpViaCitySelection() {
		String city = data.get("CityName");
		homeInterior.selectCityFromHomepage(city);
		String expectedSlug = city.trim().toLowerCase().replace(' ', '-');
		softAssert.assertTrue(homeInterior.isOnHomeInteriorSrp(expectedSlug),
				"Did not redirect to interior-designers-in-" + expectedSlug + " after city selection");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		reportLogger.info("Landed on Home Interior SRP via city selection (" + city + ")");
		softAssert.assertAll();
	}

	// =====================================================================
	// Homepage: Contact Form
	// =====================================================================

	// Test: Select Contact Form CTA from homepage
	// Clicking 'Contact Now' on a 'Our Top Interior Designers' card lands on
	// /home-interior/interior-lead-requirements with the 'Please share your contact details' form.
	@Test(priority = 6, description = "Select Contact Form CTA from homepage", testName = "TC_06", groups = { "P0" })
	public void selectContactFormCTA() {
		homeInterior.clickContactNowFromTopDesigners();
		softAssert.assertTrue(homeInterior.isContactLeadFormOpen(),
				"Contact lead form did not open after clicking 'Contact Now'. URL: "
						+ homeInterior.getCurrentUrl());
		softAssert.assertTrue(homeInterior.areContactFormInputsDisplayed(),
				"Name / Email / Mobile inputs or Continue button not displayed on contact lead form");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		reportLogger.info("Opened contact lead form via 'Contact Now' CTA: " + homeInterior.getCurrentUrl());
		softAssert.assertAll();
	}

	// Test: Submit OTP verification on Contact Form
	// After basic details Continue, the lead form swaps to the OTP step
	// ('Verfiy your number' header + otp__input). Submit clears it.
	@Test(priority = 7, description = "Submit OTP verification on Contact Form", testName = "TC_07", groups = { "P0" })
	public void contactFormOtp() throws InterruptedException {
		homeInterior.clickContactNowFromTopDesigners();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		softAssert.assertTrue(homeInterior.isOtpScreenVisible(),
				"OTP screen did not appear after submitting basic details");
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		softAssert.assertFalse(homeInterior.isOtpScreenVisible(),
				"OTP screen still visible after submitting OTP for mobile " + data.get("Mobile"));
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		reportLogger.info("Submitted OTP for mobile " + data.get("Mobile"));
		softAssert.assertAll();
	}

	// Test: Submit Budget and Timeline via Contact Form
	@Test(priority = 8, description = "Submit Budget and Timeline via Contact Form", testName = "TC_08", groups = { "P0" })
	public void contactFormBudgetTimeline() throws InterruptedException {
		homeInterior.clickContactNowFromTopDesigners();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.submitBudgetAndTimeline(data.get("Budget"), data.get("Timeline"));
		reportLogger.info("Submitted budget and timeline; landed on MIQE flow");
		softAssert.assertAll();
	}

	// Test: Skip Budget and Timeline lands on Thank You
	@Test(priority = 9, description = "Skip Budget and Timeline lands on Thank You", testName = "TC_09", groups = { "P1" })
	public void contactFormSkipBudget() throws InterruptedException {
		homeInterior.clickContactNowFromTopDesigners();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.skipBudgetAndTimeline();
		softAssert.assertTrue(homeInterior.isOnThankYouScreen(),
				"Did not land on Thank You screen after skipping budget/timeline");
		reportLogger.info("Skipped budget/timeline and landed on Thank You screen");
		softAssert.assertAll();
	}

	// Test: MIQE Flow Requirement
	@Test(priority = 10, description = "Submit MIQE Flow: Requirement", testName = "TC_10", groups = { "P0" })
	public void contactFormMiqeRequirement() throws InterruptedException {
		homeInterior.clickContactNowFromTopDesigners();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.submitBudgetAndTimeline(data.get("Budget"), data.get("Timeline"));
		homeInterior.submitMiqeRequirement(data.get("ProjectName"), data.get("LocationName"),
				data.get("Rooms"), data.get("CarpetArea"), data.get("PropertyValue"));
		reportLogger.info("Submitted MIQE Requirement step; landed on Customize step");
		softAssert.assertAll();
	}

	// Test: MIQE Flow Customize
	@Test(priority = 11, description = "Submit MIQE Flow: Customize", testName = "TC_11", groups = { "P0" })
	public void contactFormMiqeCustomize() throws InterruptedException {
		homeInterior.clickContactNowFromTopDesigners();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.submitBudgetAndTimeline(data.get("Budget"), data.get("Timeline"));
		homeInterior.submitMiqeRequirement(data.get("ProjectName"), data.get("LocationName"),
				data.get("Rooms"), data.get("CarpetArea"), data.get("PropertyValue"));
		homeInterior.submitMiqeCustomize(data.get("Customizations"));
		reportLogger.info("Submitted MIQE Customize step; landed on Get Estimate page");
		softAssert.assertAll();
	}

	// Test: Get Estimate after MIQE flow
	@Test(priority = 12, description = "Get Estimate after MIQE flow", testName = "TC_12", groups = { "P0" })
	public void contactFormGetEstimate() throws InterruptedException {
		homeInterior.clickContactNowFromTopDesigners();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.submitBudgetAndTimeline(data.get("Budget"), data.get("Timeline"));
		homeInterior.submitMiqeRequirement(data.get("ProjectName"), data.get("LocationName"),
				data.get("Rooms"), data.get("CarpetArea"), data.get("PropertyValue"));
		homeInterior.submitMiqeCustomize();
		softAssert.assertTrue(homeInterior.areEstimatesDisplayed(),
				"Luxury / Premium / Classic estimates not displayed");
		reportLogger.info("Get Estimate page shows Luxury / Premium / Classic options");
		softAssert.assertAll();
	}

	// Test: Save Preference on estimated budget page
	@Test(priority = 13, description = "Save Preference on estimated budget page", testName = "TC_13", groups = { "P1" })
	public void savePreference() throws InterruptedException {
		homeInterior.clickContactNowFromTopDesigners();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.submitBudgetAndTimeline(data.get("Budget"), data.get("Timeline"));
		homeInterior.submitMiqeRequirement(data.get("ProjectName"), data.get("LocationName"),
				data.get("Rooms"), data.get("CarpetArea"), data.get("PropertyValue"));
		homeInterior.submitMiqeCustomize();
		homeInterior.savePreference();
		reportLogger.info("Saved preference on estimated budget page");
		softAssert.assertAll();
	}

	// Test: Open Explore Brand from estimated budget page
	@Test(priority = 14, description = "Open Explore Brand from estimated budget page", testName = "TC_14", groups = { "P1" })
	public void exploreBrand() throws InterruptedException {
		homeInterior.clickContactNowFromTopDesigners();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.submitBudgetAndTimeline(data.get("Budget"), data.get("Timeline"));
		homeInterior.submitMiqeRequirement(data.get("ProjectName"), data.get("LocationName"),
				data.get("Rooms"), data.get("CarpetArea"), data.get("PropertyValue"));
		homeInterior.submitMiqeCustomize();
		homeInterior.clickExploreBrand();
		reportLogger.info("Clicked Explore Brand on estimated budget page");
		softAssert.assertAll();
	}

	// Test: Schedule Experience Center / Online meeting
	@Test(priority = 15, description = "Schedule Experience Center / Online meeting", testName = "TC_15", groups = { "P0" })
	public void scheduleExperienceCenter() throws InterruptedException {
		homeInterior.clickContactNowFromTopDesigners();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.submitBudgetAndTimeline(data.get("Budget"), data.get("Timeline"));
		homeInterior.submitMiqeRequirement(data.get("ProjectName"), data.get("LocationName"),
				data.get("Rooms"), data.get("CarpetArea"), data.get("PropertyValue"));
		homeInterior.submitMiqeCustomize();
		homeInterior.scheduleExperienceCenterVisit(data.get("VisitDate"), data.get("VisitTime"));
		softAssert.assertTrue(homeInterior.isOnThankYouScreen(),
				"Did not land on Thank You after scheduling Experience Center visit");
		reportLogger.info("Scheduled Experience Center visit on " + data.get("VisitDate"));
		softAssert.assertAll();
	}

	// =====================================================================
	// Quick Estimate: Full House
	// =====================================================================

	// Test: Full house estimator OTP verification
	@Test(priority = 16, description = "Full house estimator: OTP Verification", testName = "TC_16", groups = { "P0" })
	public void fullHouseOtp() throws InterruptedException {
		homeInterior.openFullHouseEstimator();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		reportLogger.info("Full house OTP submitted; landed on BHK selection page");
		softAssert.assertAll();
	}

	// Test: Full house 1 BHK selection
	@Test(priority = 17, description = "Full house: 1 BHK selection", testName = "TC_17", groups = { "P0" })
	public void fullHouse1BHK() throws InterruptedException {
		homeInterior.openFullHouseEstimator();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.selectFullHouseBhk("1 BHK");
		reportLogger.info("Submitted 1 BHK selection on full house estimator");
		softAssert.assertAll();
	}

	// Test: Full house 2 BHK selection
	@Test(priority = 18, description = "Full house: 2 BHK selection", testName = "TC_18", groups = { "P0" })
	public void fullHouse2BHK() throws InterruptedException {
		homeInterior.openFullHouseEstimator();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.selectFullHouseBhk("2 BHK");
		reportLogger.info("Submitted 2 BHK selection on full house estimator");
		softAssert.assertAll();
	}

	// Test: Full house 3 BHK selection
	@Test(priority = 19, description = "Full house: 3 BHK selection", testName = "TC_19", groups = { "P1" })
	public void fullHouse3BHK() throws InterruptedException {
		homeInterior.openFullHouseEstimator();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.selectFullHouseBhk("3 BHK");
		reportLogger.info("Submitted 3 BHK selection on full house estimator");
		softAssert.assertAll();
	}

	// Test: Full house 3+ BHK selection
	@Test(priority = 20, description = "Full house: 3+ BHK selection", testName = "TC_20", groups = { "P1" })
	public void fullHouse3PlusBHK() throws InterruptedException {
		homeInterior.openFullHouseEstimator();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.selectFullHouseBhk("3+ BHK");
		reportLogger.info("Submitted 3+ BHK selection on full house estimator");
		softAssert.assertAll();
	}

	// Test: Full house Budget and Timeline -> final Estimate
	@Test(priority = 21, description = "Full house: Budget and Timeline -> final Estimate page", testName = "TC_21", groups = { "P1" })
	public void fullHouseBudgetTimeline() throws InterruptedException {
		homeInterior.openFullHouseEstimator();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.selectFullHouseBhk("1 BHK");
		homeInterior.submitBudgetAndTimeline(data.get("Budget"), data.get("Timeline"));
		softAssert.assertTrue(homeInterior.isOnEstimatePage(),
				"Did not land on the final Estimate page after Budget/Timeline submit");
		reportLogger.info("Submitted budget/timeline on full house estimator; landed on Estimate page");
		softAssert.assertAll();
	}

	// =====================================================================
	// Quick Estimate: Kitchen & Wardrobes
	// =====================================================================

	// Test: Kitchen & Wardrobes OTP Verification
	@Test(priority = 22, description = "Kitchen & Wardrobes: OTP Verification", testName = "TC_22", groups = { "P0" })
	public void kitchenOtp() throws InterruptedException {
		homeInterior.openKitchenWardrobeEstimator();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		reportLogger.info("Kitchen flow OTP submitted; landed on Kitchen type selection page");
		softAssert.assertAll();
	}

	// Test: Kitchen Type L-shape
	@Test(priority = 23, description = "Kitchen Type: L-shape", testName = "TC_23", groups = { "P0" })
	public void kitchenLShape() throws InterruptedException {
		homeInterior.openKitchenWardrobeEstimator();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.selectKitchenType("L - shape");
		reportLogger.info("Selected L - shape kitchen type");
		softAssert.assertAll();
	}

	// Test: Kitchen Type Parallel
	@Test(priority = 24, description = "Kitchen Type: Parallel", testName = "TC_24", groups = { "P1" })
	public void kitchenParallel() throws InterruptedException {
		homeInterior.openKitchenWardrobeEstimator();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.selectKitchenType("Parallel");
		reportLogger.info("Selected Parallel kitchen type");
		softAssert.assertAll();
	}

	// Test: Kitchen Type Straight
	@Test(priority = 25, description = "Kitchen Type: Straight", testName = "TC_25", groups = { "P1" })
	public void kitchenStraight() throws InterruptedException {
		homeInterior.openKitchenWardrobeEstimator();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.selectKitchenType("Straight");
		reportLogger.info("Selected Straight kitchen type");
		softAssert.assertAll();
	}

	// Test: Kitchen Type U-shape
	@Test(priority = 26, description = "Kitchen Type: U-shape", testName = "TC_26", groups = { "P1" })
	public void kitchenUShape() throws InterruptedException {
		homeInterior.openKitchenWardrobeEstimator();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.selectKitchenType("U - shape");
		reportLogger.info("Selected U - shape kitchen type");
		softAssert.assertAll();
	}

	// Test: Kitchen Type Island
	@Test(priority = 27, description = "Kitchen Type: Island", testName = "TC_27", groups = { "P1" })
	public void kitchenIsland() throws InterruptedException {
		homeInterior.openKitchenWardrobeEstimator();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.selectKitchenType("Island");
		reportLogger.info("Selected Island kitchen type");
		softAssert.assertAll();
	}

	// Test: Wardrobe count selection (Wardrobe page is reached after Kitchen Continue)
	@Test(priority = 28, description = "Wardrobe: Number of Wardrobes", testName = "TC_28", groups = { "P0" })
	public void wardrobeCount() throws InterruptedException {
		homeInterior.openKitchenWardrobeEstimator();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.selectKitchenType("L - shape");
		homeInterior.selectWardrobeCount(data.get("WardrobeCount"));
		reportLogger.info("Submitted wardrobe count = " + data.get("WardrobeCount"));
		softAssert.assertAll();
	}

	// Test: Wardrobe size Small
	@Test(priority = 29, description = "Wardrobe size: Small", testName = "TC_29", groups = { "P0" })
	public void wardrobeSmall() throws InterruptedException {
		homeInterior.openKitchenWardrobeEstimator();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.selectKitchenType("L - shape");
		homeInterior.selectWardrobeSize("Small");
		reportLogger.info("Selected Small wardrobe size");
		softAssert.assertAll();
	}

	// Test: Wardrobe size Medium
	@Test(priority = 30, description = "Wardrobe size: Medium", testName = "TC_30", groups = { "P0" })
	public void wardrobeMedium() throws InterruptedException {
		homeInterior.openKitchenWardrobeEstimator();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.selectKitchenType("L - shape");
		homeInterior.selectWardrobeSize("Medium");
		reportLogger.info("Selected Medium wardrobe size");
		softAssert.assertAll();
	}

	// Test: Wardrobe size Large
	@Test(priority = 31, description = "Wardrobe size: Large", testName = "TC_31", groups = { "P0" })
	public void wardrobeLarge() throws InterruptedException {
		homeInterior.openKitchenWardrobeEstimator();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.selectKitchenType("L - shape");
		homeInterior.selectWardrobeSize("Large");
		reportLogger.info("Selected Large wardrobe size");
		softAssert.assertAll();
	}

	// Test: Kitchen & Wardrobes Budget and Timeline -> final Estimate
	@Test(priority = 32, description = "Kitchen & Wardrobes: Budget and Timeline -> final Estimate", testName = "TC_32", groups = { "P0" })
	public void kitchenBudgetTimeline() throws InterruptedException {
		homeInterior.openKitchenWardrobeEstimator();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.selectKitchenType("L - shape");
		homeInterior.submitWardrobeRequirement(data.get("WardrobeCount"), "Small");
		homeInterior.submitBudgetAndTimeline(data.get("Budget"), data.get("Timeline"));
		softAssert.assertTrue(homeInterior.isOnEstimatePage(),
				"Did not land on the final Estimate page after Kitchen + Wardrobe + Budget/Timeline submit");
		reportLogger.info("Submitted full Kitchen & Wardrobes flow; landed on Estimate page");
		softAssert.assertAll();
	}

	// =====================================================================
	// Homepage: Internal Expo Banner
	// =====================================================================

	// Test: Expo banner OTP Verification
	@Test(priority = 33, description = "Expo banner: OTP Verification", testName = "TC_33", groups = { "P0" })
	public void expoOtp() throws InterruptedException {
		homeInterior.clickBookYourSpotOnExpoBanner();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		reportLogger.info("Expo banner OTP submitted; landed on budget/timeline");
		softAssert.assertAll();
	}

	// Test: Expo banner Budget and Timeline
	@Test(priority = 34, description = "Expo banner: Budget and Timeline", testName = "TC_34", groups = { "P0" })
	public void expoBudgetTimeline() throws InterruptedException {
		homeInterior.clickBookYourSpotOnExpoBanner();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.submitBudgetAndTimeline(data.get("Budget"), data.get("Timeline"));
		reportLogger.info("Submitted expo banner budget/timeline; landed on MIQE form");
		softAssert.assertAll();
	}

	// Test: Expo banner MIQE Flow Requirement
	@Test(priority = 35, description = "Expo banner: MIQE Flow Requirement", testName = "TC_35", groups = { "P0" })
	public void expoMiqeRequirement() throws InterruptedException {
		homeInterior.clickBookYourSpotOnExpoBanner();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.submitBudgetAndTimeline(data.get("Budget"), data.get("Timeline"));
		homeInterior.submitMiqeRequirement(data.get("ProjectName"), data.get("LocationName"),
				data.get("Rooms"), data.get("CarpetArea"), data.get("PropertyValue"));
		reportLogger.info("Submitted expo MIQE Requirement; landed on Customize");
		softAssert.assertAll();
	}

	// Test: Expo banner MIQE Flow Customize
	@Test(priority = 36, description = "Expo banner: MIQE Flow Customize", testName = "TC_36", groups = { "P0" })
	public void expoMiqeCustomize() throws InterruptedException {
		homeInterior.clickBookYourSpotOnExpoBanner();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.submitBudgetAndTimeline(data.get("Budget"), data.get("Timeline"));
		homeInterior.submitMiqeRequirement(data.get("ProjectName"), data.get("LocationName"),
				data.get("Rooms"), data.get("CarpetArea"), data.get("PropertyValue"));
		homeInterior.submitMiqeCustomize(data.get("Customizations"));
		reportLogger.info("Submitted expo MIQE Customize; landed on Get Estimate");
		softAssert.assertAll();
	}

	// Test: Expo banner Get Estimate
	@Test(priority = 37, description = "Expo banner: Get Estimate", testName = "TC_37", groups = { "P0" })
	public void expoGetEstimate() throws InterruptedException {
		homeInterior.clickBookYourSpotOnExpoBanner();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.submitBudgetAndTimeline(data.get("Budget"), data.get("Timeline"));
		homeInterior.submitMiqeRequirement(data.get("ProjectName"), data.get("LocationName"),
				data.get("Rooms"), data.get("CarpetArea"), data.get("PropertyValue"));
		homeInterior.submitMiqeCustomize();
		softAssert.assertTrue(homeInterior.areEstimatesDisplayed(),
				"Luxury / Premium / Classic estimates not displayed on expo flow");
		reportLogger.info("Expo banner Get Estimate page shows Luxury / Premium / Classic options");
		softAssert.assertAll();
	}

	// =====================================================================
	// One Stop Shop For Home Interiors — section structure & BHK redirection
	// =====================================================================

	// Test: 1 BHK redirection
	@Test(priority = 38, description = "BHK pages: 1 BHK redirection", testName = "TC_38", groups = { "P0" })
	public void bhk1Redirect() {
		assertBhkRedirect("1");
	}

	// Test: 2 BHK redirection
	@Test(priority = 39, description = "BHK pages: 2 BHK redirection", testName = "TC_39", groups = { "P1" })
	public void bhk2Redirect() {
		assertBhkRedirect("2");
	}

	// Test: 3 BHK redirection
	@Test(priority = 40, description = "BHK pages: 3 BHK redirection", testName = "TC_40", groups = { "P1" })
	public void bhk3Redirect() {
		assertBhkRedirect("3");
	}

	// Test: 4 BHK redirection
	@Test(priority = 41, description = "BHK pages: 4 BHK redirection", testName = "TC_41", groups = { "P1" })
	public void bhk4Redirect() {
		assertBhkRedirect("4");
	}

	private void assertBhkRedirect(String bhk) {
		homeInterior.openBhkPage(bhk);
		softAssert.assertTrue(homeInterior.isOnBhkInteriorDesignPage(bhk),
				"Did not redirect to " + bhk + " BHK page. URL: " + homeInterior.getCurrentUrl());
		int cardCount = homeInterior.getBhkResultCardCount();
		softAssert.assertTrue(cardCount > 1,
				"Expected more than one search result card on " + bhk + " BHK page, found: " + cardCount);
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		reportLogger.info("Redirected to " + bhk + " BHK interior design page; URL="
				+ homeInterior.getCurrentUrl() + "; cards=" + cardCount);
		softAssert.assertAll();
	}

	// Test: Section heading is visible on the homepage
	@Test(priority = 42, description = "One Stop Shop section: heading visible on homepage", testName = "TC_42", groups = { "P0" })
	public void oneStopShopHeadingVisible() {
		softAssert.assertTrue(homeInterior.isOneStopShopSectionVisible(),
				"'One Stop Shop For Home Interiors For All Home Sizes' section heading not found on homepage");
		reportLogger.info("One Stop Shop section heading is visible on homepage");
		softAssert.assertAll();
	}

	// Test: All four BHK cards (1/2/3/4) are rendered in the section
	@Test(priority = 43, description = "One Stop Shop section: all four BHK cards present", testName = "TC_43", groups = { "P0" })
	public void oneStopShopAllBhkCardsPresent() {
		int count = homeInterior.getOneStopShopBhkCardCount();
		softAssert.assertEquals(count, 4,
				"Expected 4 BHK cards in One Stop Shop section, found: " + count);
		for (String bhk : new String[] { "1", "2", "3", "4" }) {
			softAssert.assertTrue(homeInterior.isBhkCardPresent(bhk),
					bhk + " BHK card not found in One Stop Shop section");
		}
		reportLogger.info("All 4 BHK cards (1/2/3/4) present in One Stop Shop section; total cards = " + count);
		softAssert.assertAll();
	}

	// Test: Each BHK card displays a non-empty "N Designs" count
	@Test(priority = 44, description = "One Stop Shop section: design count displayed for each BHK card", testName = "TC_44", groups = { "P1" })
	public void oneStopShopDesignCountDisplayed() {
		for (String bhk : new String[] { "1", "2", "3", "4" }) {
			String countText = homeInterior.getBhkDesignCountText(bhk);
			softAssert.assertFalse(countText.isEmpty(),
					"Design count text missing for " + bhk + " BHK card");
			softAssert.assertTrue(countText.toLowerCase(java.util.Locale.ENGLISH).contains("design"),
					bhk + " BHK card design count text does not contain 'Design': '" + countText + "'");
			reportLogger.info(bhk + " BHK card design count: " + countText);
		}
		softAssert.assertAll();
	}

	// Test: BHK SRP page H1 heading reflects the selected BHK (e.g. "4 BHK Home Interior Design Services")
	@Test(priority = 45, description = "BHK SRP: H1 page title reflects the selected BHK", testName = "TC_45", groups = { "P0" })
	public void bhkSrpPageTitle() {
		String bhk = "4";
		homeInterior.openBhkPage(bhk);
		String title = homeInterior.getBhkSrpPageTitle();
		softAssert.assertTrue(title.toLowerCase(java.util.Locale.ENGLISH).contains(bhk + " bhk"),
				"BHK SRP H1 does not contain '" + bhk + " BHK'. Got: '" + title + "'");
		softAssert.assertTrue(title.toLowerCase(java.util.Locale.ENGLISH).contains("home interior"),
				"BHK SRP H1 does not contain 'Home Interior'. Got: '" + title + "'");
		reportLogger.info("BHK SRP H1: " + title);
		softAssert.assertAll();
	}

	// Test: BHK SRP breadcrumb shows correct BHK label
	@Test(priority = 46, description = "BHK SRP: breadcrumb shows correct BHK label", testName = "TC_46", groups = { "P1" })
	public void bhkSrpBreadcrumb() {
		String bhk = "3";
		homeInterior.openBhkPage(bhk);
		String crumb = homeInterior.getBhkSrpBreadcrumb();
		softAssert.assertTrue(crumb.toLowerCase(java.util.Locale.ENGLISH).contains(bhk + " bhk"),
				"BHK SRP breadcrumb does not contain '" + bhk + " BHK'. Got: '" + crumb + "'");
		reportLogger.info("BHK SRP breadcrumb: " + crumb);
		softAssert.assertAll();
	}

	// Test: BHK SRP pagination block is rendered
	@Test(priority = 47, description = "BHK SRP: pagination block visible", testName = "TC_47", groups = { "P1" })
	public void bhkSrpPagination() {
		homeInterior.openBhkPage("4");
		softAssert.assertTrue(homeInterior.isBhkSrpPaginationVisible(),
				"Pagination block not visible on BHK SRP");
		reportLogger.info("BHK SRP pagination block is rendered");
		softAssert.assertAll();
	}

	// Test: BHK SRP "Instantly Estimate your Interiors Budget" right sidebar is rendered
	@Test(priority = 48, description = "BHK SRP: 'Instantly Estimate' right-sidebar widget visible", testName = "TC_48", groups = { "P1" })
	public void bhkSrpInstantlyEstimateWidget() {
		homeInterior.openBhkPage("4");
		softAssert.assertTrue(homeInterior.isInstantlyEstimateWidgetVisible(),
				"'Instantly Estimate' right-sidebar widget not visible on BHK SRP");
		reportLogger.info("'Instantly Estimate' widget is rendered on BHK SRP");
		softAssert.assertAll();
	}

	// =====================================================================
	// Interior Design Solutions for You — three carousels
	// =====================================================================

	// Test: Section main heading visible
	@Test(priority = 49, description = "Interior Design Solutions: section heading visible", testName = "TC_49", groups = { "P0" })
	public void interiorDesignSolutionsHeading() {
		softAssert.assertTrue(homeInterior.isInteriorDesignSolutionsHeadingVisible(),
				"'Interior Design Solutions for You' heading not found");
		reportLogger.info("Interior Design Solutions heading is visible");
		softAssert.assertAll();
	}

	// Test: "Popular Home Interior Design Ideas" sub-heading visible
	@Test(priority = 50, description = "Sub-heading 'Popular Home Interior Design Ideas' visible", testName = "TC_50", groups = { "P0" })
	public void popularInteriorDesignIdeasHeading() {
		softAssert.assertTrue(homeInterior.isInteriorDesignSubHeadingVisible("Popular Home Interior Design Ideas"),
				"'Popular Home Interior Design Ideas' sub-heading not found");
		softAssert.assertAll();
	}

	// Test: "Browse Our Trending Interior Designs" sub-heading visible
	@Test(priority = 51, description = "Sub-heading 'Browse Our Trending Interior Designs' visible", testName = "TC_51", groups = { "P0" })
	public void browseTrendingInteriorDesignsHeading() {
		softAssert.assertTrue(homeInterior.isInteriorDesignSubHeadingVisible("Browse Our Trending Interior Designs"),
				"'Browse Our Trending Interior Designs' sub-heading not found");
		softAssert.assertAll();
	}

	// Test: "Latest Home Interior Design trends" sub-heading visible
	@Test(priority = 52, description = "Sub-heading 'Latest Home Interior Design trends' visible", testName = "TC_52", groups = { "P0" })
	public void latestInteriorDesignTrendsHeading() {
		softAssert.assertTrue(homeInterior.isInteriorDesignSubHeadingVisible("Latest Home Interior Design trends"),
				"'Latest Home Interior Design trends' sub-heading not found");
		softAssert.assertAll();
	}

	// ----- Carousel 1: Popular Home Interior Design Ideas (TC_53–TC_64) -----
	@Test(priority = 53, description = "Popular: Bedroom Design Ideas redirect", testName = "TC_53", groups = { "P0" })
	public void popularBedroomDesignIdeas() {
		assertInteriorDesignCardRedirect("Bedroom Design Ideas", "bedroom-design-idrdip");
	}

	@Test(priority = 54, description = "Popular: TV Unit Design Ideas redirect", testName = "TC_54", groups = { "P0" })
	public void popularTvUnitDesignIdeas() {
		assertInteriorDesignCardRedirect("TV Unit Design Ideas", "tv-unit-design-idcdip");
	}

	@Test(priority = 55, description = "Popular: Kitchen Design Ideas redirect", testName = "TC_55", groups = { "P0" })
	public void popularKitchenDesignIdeas() {
		assertInteriorDesignCardRedirect("Kitchen Design Ideas", "kitchen-designs-idrdip");
	}

	@Test(priority = 56, description = "Popular: Bathroom Design Ideas redirect", testName = "TC_56", groups = { "P0" })
	public void popularBathroomDesignIdeas() {
		assertInteriorDesignCardRedirect("Bathroom Design Ideas", "bathroom-design-idrdip");
	}

	@Test(priority = 57, description = "Popular: False Ceiling Design Ideas redirect", testName = "TC_57", groups = { "P1" })
	public void popularFalseCeilingDesignIdeas() {
		assertInteriorDesignCardRedirect("False Ceiling Design Ideas", "false-ceiling-design-idcdip");
	}

	@Test(priority = 58, description = "Popular: Balcony Design Ideas redirect", testName = "TC_58", groups = { "P1" })
	public void popularBalconyDesignIdeas() {
		assertInteriorDesignCardRedirect("Balcony Design Ideas", "balcony-interior-design-idcdip");
	}

	@Test(priority = 59, description = "Popular: Dining Room Design Ideas redirect", testName = "TC_59", groups = { "P1" })
	public void popularDiningRoomDesignIdeas() {
		assertInteriorDesignCardRedirect("Dining Room Design Ideas", "dining-room-designs-idrdip");
	}

	@Test(priority = 60, description = "Popular: Foyer Room Design Ideas redirect", testName = "TC_60", groups = { "P1" })
	public void popularFoyerRoomDesignIdeas() {
		assertInteriorDesignCardRedirect("Foyer Room Design Ideas", "foyer-room-design-idrdip");
	}

	@Test(priority = 61, description = "Popular: Home office Design Ideas redirect", testName = "TC_61", groups = { "P1" })
	public void popularHomeOfficeDesignIdeas() {
		assertInteriorDesignCardRedirect("Home office Design Ideas", "home-office-design-idrdip");
	}

	@Test(priority = 62, description = "Popular: Kids Room Design Ideas redirect", testName = "TC_62", groups = { "P1" })
	public void popularKidsRoomDesignIdeas() {
		assertInteriorDesignCardRedirect("Kids Room Design Ideas", "kids-bedroom-idrdip");
	}

	@Test(priority = 63, description = "Popular: Pooja Room Design Ideas redirect", testName = "TC_63", groups = { "P1" })
	public void popularPoojaRoomDesignIdeas() {
		assertInteriorDesignCardRedirect("Pooja Room Design Ideas", "pooja-room-design-idrdip");
	}

	@Test(priority = 64, description = "Popular: Study room Design Ideas redirect", testName = "TC_64", groups = { "P1" })
	public void popularStudyRoomDesignIdeas() {
		assertInteriorDesignCardRedirect("Study room Design Ideas", "study-room-design-idrdip");
	}

	// ----- Carousel 2: Browse Our Trending Interior Designs (TC_65–TC_68) -----

	@Test(priority = 65, description = "Trending: Island kitchen Design Ideas redirect", testName = "TC_65", groups = { "P0" })
	public void trendingIslandKitchen() {
		assertInteriorDesignCardRedirect("Island kitchen Design Ideas", "island-kitchen-design-idrdip");
	}

	@Test(priority = 66, description = "Trending: Latest Bathroom Designs in Bangalore redirect", testName = "TC_66", groups = { "P1" })
	public void trendingBathroomBangalore() {
		assertInteriorDesignCardRedirect("Latest Bathroom Interior Designs in Bangalore", "bathroom-designs-bangalore-idrdip");
	}

	@Test(priority = 67, description = "Trending: Latest Bedroom Designs in Bangalore redirect", testName = "TC_67", groups = { "P1" })
	public void trendingBedroomBangalore() {
		assertInteriorDesignCardRedirect("Latest Bedroom Interior Designs in Bangalore", "bedroom-designs-bangalore-idrdip");
	}

	@Test(priority = 68, description = "Trending: Latest Living Room Designs in Bangalore redirect", testName = "TC_68", groups = { "P1" })
	public void trendingLivingRoomBangalore() {
		assertInteriorDesignCardRedirect("Latest Living Room Interior Designs in Bangalore", "living-room-designs-bangalore-idrdip");
	}

	// ----- Carousel 3: Latest Home Interior Design trends (TC_69–TC_74) -----

	@Test(priority = 69, description = "Latest trends: L Shape kitchen redirect", testName = "TC_69", groups = { "P0" })
	public void latestLShapeKitchen() {
		assertInteriorDesignCardRedirect("L Shape kitchen Design Ideas", "l-shape-kitchen-design-idrdip");
	}

	@Test(priority = 70, description = "Latest trends: Open kitchen redirect", testName = "TC_70", groups = { "P1" })
	public void latestOpenKitchen() {
		assertInteriorDesignCardRedirect("Open kitchen Design Ideas", "open-kitchen-design-idrdip");
	}

	@Test(priority = 71, description = "Latest trends: Parallel kitchen redirect", testName = "TC_71", groups = { "P1" })
	public void latestParallelKitchen() {
		assertInteriorDesignCardRedirect("Parallel kitchen Design Ideas", "parallel-kitchen-design-idrdip");
	}

	@Test(priority = 72, description = "Latest trends: U Shape kitchen redirect", testName = "TC_72", groups = { "P1" })
	public void latestUShapeKitchen() {
		assertInteriorDesignCardRedirect("U Shape kitchen Design Ideas", "u-shaped-kitchen-design-idrdip");
	}

	@Test(priority = 73, description = "Latest trends: Bathroom Cabinet Design Ideas redirect", testName = "TC_73", groups = { "P1" })
	public void latestBathroomCabinet() {
		assertInteriorDesignCardRedirect("Bathroom Cabinet Design Ideas", "bathroom-cabinets-idrdip");
	}

	@Test(priority = 74, description = "Latest trends: Modular kitchen Cabinets redirect", testName = "TC_74", groups = { "P1" })
	public void latestModularKitchenCabinets() {
		assertInteriorDesignCardRedirect("Modular kitchen Cabinets Design Ideas", "kitchen-cabinets-idcdip");
	}

	private void assertInteriorDesignCardRedirect(String cardTitle, String expectedSlug) {
		homeInterior.clickInteriorDesignCard(cardTitle);
		softAssert.assertTrue(homeInterior.isOnInteriorDesignSlugPage(expectedSlug),
				"Card '" + cardTitle + "' did not redirect to expected slug '" + expectedSlug
						+ "'. URL: " + homeInterior.getCurrentUrl());
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		int cardCount = homeInterior.getDesignIdeasCardCount();
		softAssert.assertTrue(cardCount > 10,
				"Expected more than 10 design cards on '" + cardTitle + "' destination page, found: " + cardCount);
		reportLogger.info("Card '" + cardTitle + "' redirected to: " + homeInterior.getCurrentUrl()
				+ " (cards rendered: " + cardCount + ")");
		softAssert.assertAll();
	}

	// =====================================================================
	// Homepage: How it works → Get Free Quotation (TC_75 - TC_81)
	// =====================================================================

	// TC_75: Click 'Get Free Quotation' → basic details form appears
	@Test(priority = 75, description = "Get Free Quotation: basic details form appears", testName = "TC_75", groups = { "P0" })
	public void getQuotationFormAppears() {
		homeInterior.clickGetFreeQuotation();
		softAssert.assertTrue(homeInterior.areContactFormInputsDisplayed(),
				"Basic details form did not appear after clicking 'Get Free Quotation'");
		reportLogger.info("Basic details form appeared after Get Free Quotation CTA");
		softAssert.assertAll();
	}

	// TC_76: Get Free Quotation → fill basics → OTP verified
	@Test(priority = 76, description = "Get Free Quotation: OTP verification", testName = "TC_76", groups = { "P0" })
	public void getQuotationOtp() throws InterruptedException {
		homeInterior.clickGetFreeQuotation();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		softAssert.assertTrue(homeInterior.isOtpScreenVisible(), "OTP screen not visible after basic details submit");
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		softAssert.assertFalse(homeInterior.isOtpScreenVisible(),
				"OTP screen still visible after OTP submit for " + data.get("Mobile"));
		reportLogger.info("OTP submitted via Get Free Quotation for " + data.get("Mobile"));
		softAssert.assertAll();
	}

	// TC_77: Get Free Quotation → OTP → budget/timeline submitted
	@Test(priority = 77, description = "Get Free Quotation: budget and timeline", testName = "TC_77", groups = { "P0" })
	public void getQuotationBudgetTimeline() throws InterruptedException {
		homeInterior.clickGetFreeQuotation();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.submitBudgetAndTimeline(data.get("Budget"), data.get("Timeline"));
		reportLogger.info("Submitted budget/timeline via Get Free Quotation");
		softAssert.assertAll();
	}

	// TC_78: Get Free Quotation → MIQE Requirement + Customize
	@Test(priority = 78, description = "Get Free Quotation: MIQE flow", testName = "TC_78", groups = { "P0" })
	public void getQuotationMiqe() throws InterruptedException {
		homeInterior.clickGetFreeQuotation();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.submitBudgetAndTimeline(data.get("Budget"), data.get("Timeline"));
		homeInterior.submitMiqeRequirement(data.get("ProjectName"), data.get("LocationName"),
				data.get("Rooms"), data.get("CarpetArea"), data.get("PropertyValue"));
		homeInterior.submitMiqeCustomize(data.get("Customizations"));
		reportLogger.info("Completed MIQE Requirement + Customize via Get Free Quotation");
		softAssert.assertAll();
	}

	// TC_79: Get Free Quotation → estimate page shows Luxury/Premium/Classic
	@Test(priority = 79, description = "Get Free Quotation: estimate page with three brand cards", testName = "TC_79", groups = { "P0" })
	public void getQuotationEstimatePage() throws InterruptedException {
		homeInterior.clickGetFreeQuotation();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.submitBudgetAndTimeline(data.get("Budget"), data.get("Timeline"));
		homeInterior.submitMiqeRequirement(data.get("ProjectName"), data.get("LocationName"),
				data.get("Rooms"), data.get("CarpetArea"), data.get("PropertyValue"));
		homeInterior.submitMiqeCustomize(data.get("Customizations"));
		softAssert.assertTrue(homeInterior.areEstimatesDisplayed(),
				"Luxury / Premium / Classic estimates not displayed on Get Free Quotation flow");
		reportLogger.info("Estimate page shows Luxury/Premium/Classic via Get Free Quotation");
		softAssert.assertAll();
	}

	// TC_80: Get Free Quotation → estimate → schedule Experience Center / Online meeting
	@Test(priority = 80, description = "Get Free Quotation: schedule Experience Center / Online meeting", testName = "TC_80", groups = { "P0" })
	public void getQuotationSchedule() throws InterruptedException {
		homeInterior.clickGetFreeQuotation();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.submitBudgetAndTimeline(data.get("Budget"), data.get("Timeline"));
		homeInterior.submitMiqeRequirement(data.get("ProjectName"), data.get("LocationName"),
				data.get("Rooms"), data.get("CarpetArea"), data.get("PropertyValue"));
		homeInterior.submitMiqeCustomize(data.get("Customizations"));
		homeInterior.scheduleExperienceCenterVisit(data.get("VisitDate"), data.get("VisitTime"));
		softAssert.assertTrue(homeInterior.isOnThankYouScreen(),
				"Did not land on Thank You screen after scheduling via Get Free Quotation");
		reportLogger.info("Scheduled visit via Get Free Quotation on " + data.get("VisitDate"));
		softAssert.assertAll();
	}

	// TC_81: Get Free Quotation → Skip at budget/timeline step
	@Test(priority = 81, description = "Get Free Quotation: Skip button functionality", testName = "TC_81", groups = { "P1" })
	public void getQuotationSkip() throws InterruptedException {
		homeInterior.clickGetFreeQuotation();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.skipBudgetAndTimeline();
		softAssert.assertTrue(homeInterior.isOnThankYouScreen() || homeInterior.areEstimatesDisplayed(),
				"Skip did not advance the flow (no Thank You / Estimate page reached)");
		reportLogger.info("Skip button worked via Get Free Quotation flow");
		softAssert.assertAll();
	}

	// =====================================================================
	// Homepage: Have a Question on your mind? → Request Callback (TC_82 - TC_85)
	// =====================================================================

	// TC_82: Click 'Request Callback' → basic details form appears
	@Test(priority = 82, description = "Request Callback: basic details form appears", testName = "TC_82", groups = { "P1" })
	public void requestCallbackFormAppears() {
		homeInterior.clickRequestCallback();
		softAssert.assertTrue(homeInterior.areContactFormInputsDisplayed(),
				"Basic details form did not appear after clicking 'Request Callback'");
		reportLogger.info("Basic details form appeared after Request Callback CTA");
		softAssert.assertAll();
	}

	// TC_83: Request Callback → fill basics → OTP verified
	@Test(priority = 83, description = "Request Callback: OTP verification", testName = "TC_83", groups = { "P0" })
	public void requestCallbackOtp() throws InterruptedException {
		homeInterior.clickRequestCallback();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		softAssert.assertTrue(homeInterior.isOtpScreenVisible(), "OTP screen not visible after basic details submit");
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		softAssert.assertFalse(homeInterior.isOtpScreenVisible(),
				"OTP screen still visible after OTP submit for " + data.get("Mobile"));
		reportLogger.info("OTP submitted via Request Callback for " + data.get("Mobile"));
		softAssert.assertAll();
	}

	// TC_84: Request Callback → OTP → budget/timeline submitted
	@Test(priority = 84, description = "Request Callback: budget and timeline", testName = "TC_84", groups = { "P0" })
	public void requestCallbackBudgetTimeline() throws InterruptedException {
		homeInterior.clickRequestCallback();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.submitBudgetAndTimeline(data.get("Budget"), data.get("Timeline"));
		reportLogger.info("Submitted budget/timeline via Request Callback");
		softAssert.assertAll();
	}

	// TC_85: Request Callback → MIQE Requirement + Customize
	@Test(priority = 85, description = "Request Callback: MIQE flow", testName = "TC_85", groups = { "P0" })
	public void requestCallbackMiqe() throws InterruptedException {
		homeInterior.clickRequestCallback();
		homeInterior.fillBasicDetails(data.get("UserName"), data.get("Email"), data.get("Mobile"));
		homeInterior.fetchAndSubmitOtp(data.get("Mobile"));
		homeInterior.submitBudgetAndTimeline(data.get("Budget"), data.get("Timeline"));
		homeInterior.submitMiqeRequirement(data.get("ProjectName"), data.get("LocationName"),
				data.get("Rooms"), data.get("CarpetArea"), data.get("PropertyValue"));
		homeInterior.submitMiqeCustomize(data.get("Customizations"));
		reportLogger.info("Completed MIQE Requirement + Customize via Request Callback");
		softAssert.assertAll();
	}
}
