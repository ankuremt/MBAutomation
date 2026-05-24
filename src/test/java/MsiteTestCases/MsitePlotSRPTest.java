package MsiteTestCases;

import java.lang.reflect.Method;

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

import MsitePages.MsitePlotSRPPage;
import base.TestBase;
import listeners.DataProviderTransformer;
import listeners.TestListener;
import pages.ContactPage;
import pages.Homepage;
import pages.Mb_SRP;
import utils.DBUtilsUpdated;
import utils.TabSwitch;

@Listeners({ TestListener.class, DataProviderTransformer.class })

public class MsitePlotSRPTest extends TestBase implements TestListener.WebDriverProvider {

	private MsitePlotSRPPage plotSRPPage;
	private String environment;

	public MsitePlotSRPTest() {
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

		plotSRPPage = new MsitePlotSRPPage(driver);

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

	@Test(priority = 1, description = "Verify Multiple Searches (City, Locality, Suburb,Project)", testName = "TC_01", groups = {
			"P0" })
	public void Verify_MultipleSearch() {
		plotSRPPage.VerifyPlotTab();
		Assert.assertTrue(plotSRPPage.isSearchResultCorrect(), "Plot heading text validation failed");
	}

	@Test(priority = 2, description = "Verify Search Icon ( i.e. change location) ", testName = "TC_02", groups = {
			"P0" })
	public void Verify_SearchIcon() {
		plotSRPPage.VerifyPlotTab();
		Assert.assertTrue(plotSRPPage.isSearchResultCorrect(), "Plot heading text validation failed");
	}

	@Test(priority = 3, description = "Verify Top Filters i.e. Top Localities", testName = "TC_03", groups = { "P0" })
	public void Verify_TopLocality() {
		plotSRPPage.VerifyPlotTab();
		int updatedCount = plotSRPPage.topLocality();
		Assert.assertTrue(updatedCount > 0, "Top filter top locality applied but result count is invalid");
	}

	@Test(priority = 4, description = "Verify Top Filters i.e. Purpose Filter (YES) ", testName = "TC_04", groups = {
			"P0" })
	public void Verify_PurposeFilter() {
		plotSRPPage.VerifyPlotTab();
		int updatedCount = plotSRPPage.topPurpose();
		Assert.assertTrue(updatedCount > 0, "Purpose filter applied but result count is invalid");
	}

	@Test(priority = 5, description = "Verify Top Filters i.e. Purpose Filter (NO) ", testName = "TC_05", groups = {
			"P0" })
	public void Verify_PurposeFilterNo() {
		plotSRPPage.VerifyPlotTab();
		int updatedCount = plotSRPPage.topPurpose();
		Assert.assertTrue(updatedCount > 0, "Purpose filter applied but result count is invalid");
	}

	@Test(priority = 6, description = "Verify Top Filters i.e. Covered Area", testName = "TC_06", groups = { "P0" })
	public void Verify_CoveredArea() throws InterruptedException {
		plotSRPPage.VerifyPlotTab();
		int updatedCount = plotSRPPage.verifyCoveredAreaFilter();
		Assert.assertTrue(updatedCount > 0, "Covered Area filter applied but result count is invalid");
	}

	@Test(priority = 7, description = "Verify Top Filters i.e. Budget", testName = "TC_07", groups = { "P0" })
	public void Verify_Budget() throws InterruptedException {
		plotSRPPage.VerifyPlotTab();
		int updatedCount = plotSRPPage.verifyBudget();
		Assert.assertTrue(updatedCount > 0, "Budget filter applied but result count is invalid");
	}

	@Test(priority = 8, description = "Verify Top Filters i.e. Owner", testName = "TC_08", groups = { "P0" })
	public void Verify_ownerFilter() {
		plotSRPPage.VerifyPlotTab();
		int updatedCount = plotSRPPage.verifyOwner();
		Assert.assertTrue(updatedCount > 0, "Owner filter applied but result count is invalid");
	}

	@Test(priority = 9, description = "Verify Top Filters i.e. Gated Community ", testName = "TC_09", groups = { "P0" })
	public void Verify_GatedCommunity() {
		plotSRPPage.VerifyPlotTab();
		int updatedCount = plotSRPPage.verifyGatedCommunity();
		Assert.assertTrue(updatedCount > 0, "Gated community applied but result count is invalid");
	}

	@Test(priority = 10, description = "Verify Top Filters i.e. Builder Plot ", testName = "TC_10", groups = { "P0" })
	public void Verify_BuilderPlot() {
		plotSRPPage.VerifyPlotTab();
		int updatedCount = plotSRPPage.verifyBuilderPLot();
		Assert.assertTrue(updatedCount > 0, "Builder Plot applied but result count is invalid");
	}

	@Test(priority = 11, description = "Verify Top Filters i.e. East Facing ", testName = "TC_11", groups = { "P0" })
	public void Verify_EastFacing() {
		plotSRPPage.VerifyPlotTab();
		int updatedCount = plotSRPPage.verifyEastFacing();
		Assert.assertTrue(updatedCount > 0, "East facing applied but result count is invalid");
	}

	@Test(priority = 12, description = "Verify Top Filters i.e. Corner Plot", testName = "TC_12", groups = { "P0" })
	public void Verify_cornorPlot() {
		plotSRPPage.VerifyPlotTab();
		int updatedCount = plotSRPPage.verifyCornorPlot();
		Assert.assertTrue(updatedCount > 0, "Cornor Plot applied but result count is invalid");
	}

	@Test(priority = 13, description = "Verify Top Filters i.e. Hide Viewed", testName = "TC_13", groups = { "P0" })
	public void Verify_hideviewed() {
		plotSRPPage.VerifyPlotTab();
		int updatedCount = plotSRPPage.verifyHideViewed();
		Assert.assertTrue(updatedCount > 0, "Hide viewed applied but result count is invalid");
	}

	@Test(priority = 14, description = "Verify Property Card", testName = "TC_14", groups = { "P0" })
	public void Verify_propertyCard() {
		plotSRPPage.VerifyPlotTab();
		boolean priceMatched = plotSRPPage.verifyPriceAfterOpeningCard();
		Assert.assertTrue(priceMatched, "Price mismatch between SRP and LDP");
	}

	@Test(priority = 15, description = "Verify Get Phone No. CTA", testName = "TC_15", groups = { "P0" })
	public void Verify_GetPhoneNO() {
		plotSRPPage.VerifyPlotTab();
		boolean priceMatched = plotSRPPage.verifyGetPhoneNO();
		Assert.assertTrue(priceMatched, "Phone no mismatch from srp to contact form");
	}

	@Test(priority = 16, description = "Verify Contact Owner CTA ", testName = "TC_16", groups = { "P0" })
	public void Verify_contactOwnerCTA() {
		plotSRPPage.VerifyPlotTab();
		boolean priceMatched = plotSRPPage.verifyContactOwner();
		Assert.assertTrue(priceMatched, "Contact owner mismatch from srp to contact form");
	}

	@Test(priority = 17, description = "Verify Floting filter of Budget", testName = "TC_17", groups = { "P0" })
	public void Verify_FloatingFilterBudget() throws InterruptedException {
		plotSRPPage.VerifyPlotTab();
		int updatedCount = plotSRPPage.verifyBudget();
		Assert.assertTrue(updatedCount > 0, "Budget filter applied but result count is invalid");
	}

	@Test(priority = 18, description = "Verify Floating Filter (Select prop approved by Authorities)   ", testName = "TC_18", groups = {
			"P0" })
	public void Verify_FloatingFilterAuthorities() throws InterruptedException {
		plotSRPPage.VerifyPlotTab();
		int updatedCount = plotSRPPage.verifyAuthorities();
		Assert.assertTrue(updatedCount > 0, "Authorities filter applied but result count is invalid");
	}

	@Test(priority = 19, description = "Verify SRP lazy Loading ", testName = "TC_19", groups = { "P0" })
	public void Verify_lazyLoading() {
		plotSRPPage.VerifyPlotTab();
		plotSRPPage.scrollToBottomTwice();
	}

	@Test(priority = 20, description = "Verify Bottom Filter (Budget)", testName = "TC_20", groups = { "P0" })
	public void Verify_bottomBudgetFilter() {
		plotSRPPage.VerifyPlotTab();
		int updatedCount = plotSRPPage.verifyBottomBUdgetFilter();
		Assert.assertTrue(updatedCount > 0, "Bottom Budget filter applied but result count is invalid");
	}

	@Test(priority = 21, description = "Verify Bottom Filter (Plot Type)", testName = "TC_21", groups = { "P0" })
	public void Verify_bottomPlotFilter() throws InterruptedException {
		plotSRPPage.VerifyPlotTab();
		int updatedCount = plotSRPPage.verifyBottomPlotType();
		Assert.assertTrue(updatedCount > 0, "Bottom Plot filter applied but result count is invalid");
	}

	@Test(priority = 22, description = "Verify Bottom Filter (Locality)", testName = "TC_22", groups = { "P0" })
	public void Verify_bottomLocalityFilter() throws InterruptedException {
		plotSRPPage.VerifyPlotTab();
		int updatedCount = plotSRPPage.verifyBottomLocalityfilter();
		Assert.assertTrue(updatedCount > 0, "Bottom Locality filter applied but result count is invalid");
	}

	@Test(priority = 23, description = "Verify Bottom Filter (Sort/Filter)", testName = "TC_23", groups = { "P0" })
	public void Verify_bottomSortFilter() throws InterruptedException {
		plotSRPPage.VerifyPlotTab();
		int updatedCount = plotSRPPage.verifyBottomSortFilter();
		Assert.assertTrue(updatedCount > 0, "sort filter applied but result count is invalid");
	}

	@Test(priority = 24, description = "Verify Post Property Button Functionality", testName = "TC_24", groups = {
			"P1" })
	public void Verify_getAppBanner() {
		plotSRPPage.VerifyPlotTab();
		Assert.assertTrue(plotSRPPage.postProperty(), "Success message is not displayed after clicking button");
	}

	@Test(priority = 25, description = "Verify Shortlist Icon (Property Card)", testName = "TC_25", groups = { "P1" })
	public void Verify_shortListIcon() {
		plotSRPPage.VerifyPlotTab();
		Assert.assertTrue(plotSRPPage.shortlist(), "Shortlist icon is not clicked");
	}

	@Test(priority = 26, description = "Verify Reset Filter after Combination of filter", testName = "TC_26", groups = {
			"P1" })
	public void Verify_resetFilter() {
		plotSRPPage.VerifyPlotTab();
		plotSRPPage.ResetFilter();
	}

	@Test(priority = 27, description = "Verify Shortlist Icon", testName = "TC_27", groups = { "P1" })
	public void Verify_topShortListIcon() {
		plotSRPPage.VerifyPlotTab();
		Assert.assertTrue(plotSRPPage.topShortlist(), "Shortlist icon is not clicked");
	}

	@Test(priority = 28, description = "Verify Share Icon (Prop Card)", testName = "TC_28", groups = { "P1" })
	public void Verify_shareIcon() {
		plotSRPPage.VerifyPlotTab();
		Assert.assertTrue(plotSRPPage.shareIcon(), "Share icon is not clicked");
	}

	@Test(priority = 29, description = "Verify Dropdown to view Property detail (Prop Card)", testName = "TC_29", groups = {
			"P1" })
	public void Verify_viewProperty() {
		plotSRPPage.VerifyPlotTab();
		Assert.assertTrue(plotSRPPage.propertyDetails(), "Add more is  not clicked");
	}

	@Test(priority = 30, description = "Verify View Plot on Map (Prop card)", testName = "TC_30", groups = { "P1" })
	public void Verify_viewMap() {
		plotSRPPage.VerifyPlotTab();
		Assert.assertTrue(plotSRPPage.viewMap(), "corridor is  not clicked");
	}


	@AfterMethod
	public void tearDown() {
		if (driver != null)
			driver.quit();
	}

}