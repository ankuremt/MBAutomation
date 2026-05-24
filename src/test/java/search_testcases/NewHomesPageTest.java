package search_testcases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import listeners.TestListener;
import pages.NewHomesPage;
import base.TestBase;
import utils.TestUtil;

@Listeners(TestListener.class)
public class NewHomesPageTest extends TestBase implements TestListener.WebDriverProvider {

	private NewHomesPage newHomesPage;

	public NewHomesPageTest() {
		super();
	}

	@BeforeClass
	public void initializeBrowser() {
		logger.info("Test class loaded. Browser will be initialized before each test.");
	}

	@Override
	public WebDriver getDriver() {
		return driver;
	}

	@BeforeMethod
	public void setup() {
		super.setup("");
		driver.get(prop.getProperty("url"));
		newHomesPage = new pages.NewHomesPage(driver);
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

	@Test(priority = 1, description = "Verify user land on new project page", testName = "TC_01", groups = { "PO" })
	public void moveToNewHomesTab() throws Exception {
		newHomesPage.moveToNewHomesTab();

	}

	@Test(priority = 2, description = "Verify the city dropdown.", testName = "TC_02", groups = { "PO" })
	public void newHomesTabCitySelection() throws Exception {
		newHomesPage.moveToNewHomesTab();
		newHomesPage.newHomesTabCitySelection(prop.getProperty("cityName"));

	}

	@Test(priority = 3, description = "Verify three different cart is showing on the screen", testName = "TC_03", groups = {
			"PO" })
	public void newHomesTabThreeCards() throws Exception {
		newHomesPage.moveToNewHomesTab();
		newHomesPage.newHomesTabThreeCards();

	}

	@Test(priority = 4, description = "Verify hotspots city ", testName = "TC_04", groups = { "PO" })
	public void newHomesTabHotSpotCityDropdown() throws Exception {
		newHomesPage.moveToNewHomesTab();
		newHomesPage.newHomesTabCitySelection(prop.getProperty("cityName"));
		newHomesPage.newHomesTabHotSpotCityDropdown(prop.getProperty("cityName"));

	}

	@Test(priority = 5, description = "Verify user is able to change the city from dropdown arrow.", testName = "TC_05", groups = {
			"PO" })
	public void newHomesNewProjectChangeCityDropdown() throws Exception {
		newHomesPage.moveToNewHomesTab();
		newHomesPage.newHomesNewProjectSelectedDefault();
		newHomesPage.newHomesTabHotSpotCityDropdown(prop.getProperty("cityName"));
		// newHomesPage.newHomesTabHotSpotCityDropdown(prop.getProperty("newCityName"));
	}

	//// RECHECK THIS CASE AFTERWARDS
	// @Test(priority = 5, description = "Verify as per city selected hotspot
	//// project cart is displaying.", testName="TC_06",groups = {"PO"})
	// public void newHomesNewProjectChangeCity() throws Exception {
	// newHomesPage.moveToNewHomesTab();
	// newHomesPage.newHomesNewProjectSelectedDefault();
	// newHomesPage.newHomesTabHotSpotCityDropdown(prop.getProperty("cityName"));
	// newHomesPage.newHomesTabHotSpotCityDropdown(prop.getProperty("newCityName"));
	// }

	@Test(priority = 6, description = "Verify as per city selected hotspot project cart is displaying.", testName = "TC_06", groups = {
			"PO" })
	public void verifyAllProjectsAreForCity() throws Exception {
		String selectedCity = prop.getProperty("cityName");
		newHomesPage.moveToNewHomesTab();
		newHomesPage.newHomesTabCitySelection(prop.getProperty("cityName"));
		newHomesPage.verifyAllProjectsAreForCity(selectedCity);
	}

	@Test(priority = 7, description = "Verify if user select any project cart from hotspot..", testName = "TC_07", groups = {
			"PO" })
	public void newHomesProjectHotSpotSrpNavigation() throws Exception {
		String selectedCity = prop.getProperty("cityName");
		newHomesPage.moveToNewHomesTab();
		newHomesPage.newHomesTabCitySelection(prop.getProperty("cityName"));
		newHomesPage.newHomesProjectHotSpotSrpNavigation();
		newHomesPage.assertProjectCardsDisplayed();
		newHomesPage.verifyAllProjectsAreForCity(selectedCity);
	}

	@Test(priority = 8, description = "Verify by default new project cart is select..", testName = "TC_08", groups = {
			"P1" })
	public void newHomesNewProjectSelectedDefault() throws Exception {
		newHomesPage.moveToNewHomesTab();
		newHomesPage.newHomesNewProjectSelectedDefault();
	}

	@Test(priority = 9, description = "Verify on the city basis new project count should be change.", testName = "TC_09", groups = {
			"PO" })
	public void newHomesNewProjectUpdateCity() throws Exception {
		newHomesPage.moveToNewHomesTab();
		// newHomesPage.newHomesTabHotSpotCityDropdown(prop.getProperty("cityName"));
		newHomesPage.newHomesTabCitySelection(prop.getProperty("cityName"));
		int oldCount = newHomesPage.getNewProjectsCount();
		// newHomesPage.newHomesTabHotSpotCityDropdown(prop.getProperty("newCityName"));
		newHomesPage.newHomesTabCitySelection(prop.getProperty("newCityName"));
		int newCount = newHomesPage.getNewProjectsCount();
		if (oldCount != newCount) {
			System.out.println("Project count changed successfully from " + oldCount + " to " + newCount);
			logger.info("Project count changed successfully from " + oldCount + " to " + newCount);
		} else {
			System.out.println("Project count did NOT change after changing city!");
			logger.error("Project count did not change between cities.");
			Assert.fail("Project count did not change after changing city!");
		}

	}

	// @Test(priority = 9, description = "Verify city name and project count heading
	// is displaying.", testName="TC_10",groups = {"PO"})
	// public void newHomesCityandProjectCount() throws Exception {
	// String cityName = prop.getProperty("cityName");
	// newHomesPage.moveToNewHomesTab();
	// newHomesPage.newHomesTabHotSpotCityDropdown(cityName); // Fixed: pass
	// cityName, not city
	// newHomesPage.getNewProjectsCount();
	// }

	@Test(priority = 10, description = "Verify city name and project count heading is displaying.", testName = "TC_10", groups = {
			"PO" })
	public void newHomesCityandProjectNameAndCount() throws Exception {
		String cityName = prop.getProperty("cityName");
		newHomesPage.moveToNewHomesTab();
		newHomesPage.newHomesTabHotSpotCityDropdown(cityName); // Fixed: pass cityName, not city
		// newHomesPage.newHomesTabCitySelection(prop.getProperty("cityName"));
		TestUtil.waitForPageToLoad(driver);
		newHomesPage.newHomesCityandProjectNameAndCount();
	}

	@Test(priority = 11, description = "Verify if user select on any project.", testName = "TC_11", groups = { "PO" })
	public void newHomesProjectCard() throws Exception {
		newHomesPage.moveToNewHomesTab();
		newHomesPage.newHomesSecondProjectCard();
	}

	@Test(priority = 12, description = "Verify if user click on contact seller CTA.", testName = "TC_12", groups = {
			"PO" })
	public void newHomesContactSeller() throws Exception {
		newHomesPage.moveToNewHomesTab();
		newHomesPage.newHomesContactSeller();

	}

	@Test(priority = 13, description = "Verify if the user click on download broucher CTA.", testName = "TC_13", groups = {
			"PO" })
	public void newHomesDownloadBrochure() throws Exception {
		newHomesPage.moveToNewHomesTab();
		newHomesPage.newHomesDownloadBrochure();
	}

	@Test(priority = 14, description = "Verify explore project section.", testName = "TC_16", groups = { "PO" })
	public void newHomesExploreProjects() throws Exception {
		newHomesPage.moveToNewHomesTab();
		newHomesPage.extractFirstTwoJustLaunchedProjectHeadings();
	}

	@Test(priority = 15, description = "Verify Correct PDP Landed through new homes SRP", testName = "TC_20", groups = {
			"PO" })
	public void verifyCorrectPDP() throws Exception {
		newHomesPage.moveToNewHomesTab();
		newHomesPage.verifyCorrectPDP();
	}

	@Test(priority = 16, description = "Verify Image gallery is acessible", testName = "TC_21", groups = { "PO" })
	public void verifyPdpImageGallery() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.verifyPdpImageGallery();

	}

	@Test(priority = 17, description = "Verify share icon", testName = "TC_29", groups = { "PO" })
	public void verifyShareFunctionality() throws Exception {
		newHomesPage.moveToNewHomesTab();
		Thread.sleep(1000);
		newHomesPage.verifyShareFunctionality();

	}

	@Test(priority = 18, description = "Verify popularity section", testName = "TC_30", groups = { "PO" })
	public void verifyPopularity() throws Exception {
		newHomesPage.moveToNewHomesTab();
		Thread.sleep(1000);
		newHomesPage.verifyPopularity();

	}

	@Test(priority = 19, description = "Verify view Amenities link", testName = "TC_31", groups = { "PO" })
	public void viewAmenities() throws Exception {
		newHomesPage.moveToNewHomesTab();
		Thread.sleep(1000);
		newHomesPage.viewAmenities();

	}

	@Test(priority = 20, description = "Verify Properties  section in ATS Pious Orchards", testName = "TC_33", groups = {
			"PO" })
	public void viewProperties() throws Exception {
		newHomesPage.moveToNewHomesTab();
		Thread.sleep(1000);
		newHomesPage.viewProperties();

	}

	@Test(priority = 21, description = "Verify See all properties for sale link on properties section ", testName = "TC_34", groups = {
			"PO" })
	public void viewAllProperties() throws Exception {
		newHomesPage.moveToNewHomesTab();
		Thread.sleep(1000);
		newHomesPage.viewAllProperties();

	}

	@Test(priority = 22, description = "Verify click on property card in properties section ", testName = "TC_35", groups = {
			"PO" })
	public void viewAllPropertiesAndVerify() throws Exception {
		newHomesPage.moveToNewHomesTab();
		newHomesPage.viewAllProperties();
	}

	@Test(priority = 23, description = "Verify Explore sector 150 tab in About Sector 150 section", testName = "TC_68", groups = {
			"PO" })
	public void exploreLocality() throws Exception {
		newHomesPage.moveToNewHomesTab();
		Thread.sleep(1000);
		newHomesPage.verifyCorrectPDP();
		newHomesPage.exploreLocality();
	}

	@Test(priority = 25, description = "Verify most popular project cart is diaplying.", testName = "TC_14", groups = {
			"P1" })
	public void mostPopular() throws Exception {
		newHomesPage.moveToNewHomesTab();
		Thread.sleep(1000);
		newHomesPage.newHomesTabHotSpotCityDropdown(prop.getProperty("cityName"));
		newHomesPage.mostPopular();

	}

	@Test(priority = 26, description = "Verify new launch show case banner is displaying.", testName = "TC_15", groups = {
			"P1" })
	public void newLaunchShowcase() throws Exception {
		newHomesPage.moveToNewHomesTab();
		Thread.sleep(1000);
		newHomesPage.newHomesTabHotSpotCityDropdown(prop.getProperty("cityName"));
		newHomesPage.newLaunchShowcase();

	}

	@Test(priority = 27, description = "Verify explore project just launched tab is showing.", testName = "TC_17", groups = {
			"P1" })
	public void justLaunched() throws Exception {
		newHomesPage.moveToNewHomesTab();
		Thread.sleep(1000);
		newHomesPage.newHomesTabHotSpotCityDropdown(prop.getProperty("cityName"));
		newHomesPage.justLaunched();

	}

	@Test(priority = 28, description = "Verify buy top builder section is displaing in explore project section.", testName = "TC_18", groups = {
			"P1" })
	public void byTopBuilder() throws Exception {
		newHomesPage.moveToNewHomesTab();
		Thread.sleep(1000);
		newHomesPage.newHomesTabHotSpotCityDropdown(prop.getProperty("cityName"));
		newHomesPage.byTopBuilder();

	}

	@Test(priority = 29, description = "Verify Explore Projects by Possession section is displaying..", testName = "TC_19", groups = {
			"P1" })
	public void byTopBuildexr() throws Exception {
		newHomesPage.moveToNewHomesTab();
		Thread.sleep(1000);
		newHomesPage.newHomesTabHotSpotCityDropdown(prop.getProperty("cityName"));
		newHomesPage.projectsByPossession();

	}

	@Test(priority = 30, description = "Verify ₹1.01 Lac EMI Link", testName = "TC_27", groups = { "P1" })
	public void emi() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		Thread.sleep(1000);

		newHomesPage.emi();

	}

	@Test(priority = 31, description = "Very rera tag check on hover", testName = "TC_28", groups = { "P1" })
	public void reraIcon() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.reraIcon();

	}

	@Test(priority = 32, description = "Very rera tag check on hover", testName = "TC_32", groups = { "P1" })
	public void viewSpecifications() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		Thread.sleep(1000);
		newHomesPage.viewSpecifications();

	}

	@Test(priority = 34, description = "Verify EMI link on property card in properties section", testName = "TC_36", groups = {
			"P1" })
	public void emiPropertyCard() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		Thread.sleep(1000);
		newHomesPage.emiPropertyCard();

	}

	@Test(priority = 35, description = "Verify top advertisers section", testName = "TC_37", groups = { "P1" })
	public void topAdvertiser() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		Thread.sleep(1000);
		newHomesPage.topAdvertiser();

	}

	@Test(priority = 36, description = "Verify “Top Amenities” card visibility", testName = "TC_38", groups = { "P1" })
	public void topAmeneties() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		Thread.sleep(1000);
		newHomesPage.topAmeneties();

	}

	@Test(priority = 37, description = "Verify “Nearby Landmarks” card visibility", testName = "TC_39", groups = {
			"P1" })
	public void nearbyLandmarks() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		Thread.sleep(1000);
		newHomesPage.nearbyLandmarks();

	}

	@Test(priority = 38, description = "Verify “Legal Certificates” card visibility", testName = "TC_40", groups = {
			"P1" })
	public void legalCertificates() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.legalCertificates();

	}

	@Test(priority = 39, description = "Verify “Project Progress” card visibility", testName = "TC_41", groups = {
			"P1" })
	public void projectProgress() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.projectProgress();

	}

	@Test(priority = 40, description = "Verify “PropWorth Insights” card visibility", testName = "TC_42", groups = {
			"P1" })
	public void propworthInsights() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.propworthInsights();

	}

	@Test(priority = 41, description = "Verify “Project Reviews” card visibility", testName = "TC_43", groups = {
			"P1" })
	public void projectReviews() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.projectReviews();

	}

	@Test(priority = 42, description = "Verify “Detailed Project Plan” link visibility", testName = "TC_44", groups = {
			"P1" })
	public void detailedProjectPlan() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.detailedProjectPlan();

	}

	@Test(priority = 43, description = "Verify About The Project Read More", testName = "TC_45", groups = { "P1" })
	public void aboutTheProjectReadMore() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.aboutTheProjectReadMore();

	}

	@Test(priority = 44, description = "Verify view all  Amenities link", testName = "TC_46", groups = { "P1" })
	public void viewAllAmenities() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.viewAllAmenities();
	}

	@Test(priority = 45, description = "Verify project tab in  Ratings & Reviews section", testName = "TC_47", groups = {
			"P1" })
	public void projectReviewSection() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.projectReviewSection();
	}

	@Test(priority = 46, description = "Verify view all reviews link in  Ratings & Reviews section ", testName = "TC_48", groups = {
			"P1" })
	public void viewAllReviews() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.viewAllReviews();
	}

	@Test(priority = 47, description = "Verify write review in  Ratings & Reviews section", testName = "TC_49", groups = {
			"P1" })
	public void writeProjectReview() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.writeProjectReview();
	}

	@Test(priority = 48, description = "Verify Locality tab in Ratings & Reviews section", testName = "TC_50", groups = {
			"P1" })
	public void localityreview() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.localityreview();
	}

	@Test(priority = 49, description = "Verify Locality tab in Ratings & Reviews section", testName = "TC_51", groups = {
			"P1" })
	public void viewAllReviewsLocality() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.viewAllReviewsLocality();
	}

	@Test(priority = 50, description = "Verify Write Review functionality under Locality tab in Ratings & Reviews section", testName = "TC_52", groups = {
			"P1" })
	public void writeLocalityReview() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.writeLocalityReview();
	}

	@Test(priority = 51, description = "Verify View on Map link under What's Nearby", testName = "TC_53", groups = {
			"P1" })
	public void viewOnMap() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.viewOnMap();
	}

	@Test(priority = 52, description = "Verify “View” button functionality for each certificate in legal certificate section", testName = "TC_54", groups = {
			"P1" })
	public void view() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.view();
	}

	@Test(priority = 53, description = "Verify “View all certificate” button functionality for each certificate in legal certificate section", testName = "TC_55", groups = {
			"P1" })
	public void viewAll() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.viewAll();
	}

	@Test(priority = 54, description = "Verify view more link on Highlights", testName = "TC_56", groups = { "P1" })
	public void viewMore() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.viewMore();
	}

	@Test(priority = 55, description = "Verify RERA Details link", testName = "TC_57", groups = { "P1" })
	public void reraDetails() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.reraDetails();
	}

	@Test(priority = 56, description = "Verify visibility of PropWorth Insights section", testName = "TC_58", groups = {
			"P1" })
	public void pwInsights() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.pwInsights();
	}

	@Test(priority = 57, description = "Verify presence of “Project” and “Locality” tabs", testName = "TC_59", groups = {
			"P1" })
	public void pwInsightsProject() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.pwInsightsProject();
	}

	@Test(priority = 58, description = "Verify default tab selection", testName = "TC_60", groups = { "P1" })
	public void pwInsightsProjectDefault() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.pwInsightsProjectDefault();
	}

	@Test(priority = 59, description = "Verify graph data is displayed for default tab", testName = "TC_61", groups = {
			"P1" })
	public void pwInsightsProjectDefaultSec() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.pwInsightsProjectDefaultSec();
	}

	@Test(priority = 60, description = "Verify “Locality” tab functionality", testName = "TC_62", groups = { "P1" })
	public void pwInsightsLocationSec() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.pwInsightsLocationSec();
	}

	@Test(priority = 61, description = "Verify “Locality” tab functionality", testName = "TC_63", groups = { "P1" })
	public void pwInsightsGraphFilters() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.pwInsightsGraphFilters();
	}

	@Test(priority = 62, description = "Verify “Check Estimate Now” button functionality", testName = "TC_64", groups = {
			"P1" })
	public void checkEstimateNow() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.checkEstimateNow();
	}

	@Test(priority = 63, description = "Verify home loan calculator section", testName = "TC_65", groups = { "P1" })
	public void homeLoan() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.homeLoan();
	}

	@Test(priority = 64, description = "Verify see all photos/videos link in Photos & Videos section", testName = "TC_67", groups = {
			"P1" })
	public void seeAllPhotosVideos() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.seeAllPhotosVideos();
	}

	@Test(priority = 65, description = "Verify \"Explore Builder\" button visibility in About Builder section", testName = "TC_69", groups = {
			"P1" })
	public void exploreBuilder() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.exploreBuilder();
	}

	@Test(priority = 66, description = "Verify call icon click on top advertiser section.", testName = "TC_70", groups = {
			"P1" })
	public void callIcon() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.callIcon();
	}

	@Test(priority = 67, description = "Verify click on Read Reviews link", testName = "TC_22", groups = { "PO" })
	public void readReviews() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.readReviews();

	}

	@Test(priority = 68, description = "Search through keyword on Magichomes", testName = "TC_75", groups = { "PO" })
	public void newHomesTabSearchProject() throws Exception {
		newHomesPage.moveToNewHomesTab();
		newHomesPage.newHomesTabCitySelection(prop.getProperty("cityName"));
		newHomesPage.newHomesTabSearchProject();
		newHomesPage.newHomesTabSearchedProject("M3M Soulitude");

	}

	@Test(priority = 69, description = "Verify Second Project Tab Clicked", testName = "TC_72", groups = { "PO" })
	public void newHomesSecondProjectCard() throws Exception {
		newHomesPage.moveToNewHomesTab();
		newHomesPage.newHomesSecondProjectCard();

	}

	@Test(priority = 70, description = "Verify Correct PDP Landed through new homes SRP", testName = "TC_73", groups = {
			"PO" })
	public void verifySecondProjectCardNavigation() throws Exception {
		newHomesPage.moveToNewHomesTab();
		newHomesPage.newHomesTabHotSpotCityDropdown(prop.getProperty("cityName"));
		newHomesPage.verifySecondProjectCardNavigation();
	}

	@Test(priority = 71, description = "Verify click on price trend  link", testName = "TC_74", groups = { "PO" })
	public void seePriceTrend() throws Exception {
		newHomesPage.navigateToNewHomesPDP();
		newHomesPage.seePriceTrend();

	}

}