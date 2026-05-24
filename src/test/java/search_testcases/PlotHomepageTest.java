package search_testcases;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.TestBase;
import listeners.TestListener;
import pages.Homepage;
import pages.PlotHomepage;
import utils.TabSwitch;
import utils.TestUtil;

@Listeners(TestListener.class)
public class PlotHomepageTest extends TestBase implements TestListener.WebDriverProvider {

    private PlotHomepage plotPage;
    private Homepage homepage;
    public PlotHomepageTest() {
        super();
    }

    @Override
    public WebDriver getDriver() {
        return driver;
    }

    @BeforeClass
    public void initializeBrowser() {
        reportLogger.info("PlotHomepageTest loaded. Browser will be initialized before each test.");
    }

    @BeforeMethod
    public void setup() {
    	 super.setup("web");;
        homepage = new Homepage(driver);
        String url = prop.getProperty("url");
        driver.get(url);
        plotPage = new PlotHomepage(driver);
        softAssert = new SoftAssert();
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // PlotSRP_TC-57: Verify Plot tab is visible on homepage
    @Test(priority = 57, description = "Verify Plot tab is visible on homepage", testName = "PlotSRP_TC-57")
    public void verifyPlotTabVisibleOnHomepage() throws Exception {
        TestUtil.waitForPageToLoad(driver);
        boolean visible = plotPage.isPlotTabVisibleOnHome();
        softAssert.assertTrue(visible, "Plot navigation tab should be visible in the top header");
        softAssert.assertAll();
    }

    // PlotSRP_TC-58: Verify user can navigate to Plot home page
    @Test(priority = 58, description = "Verify user can navigate to Plot home page", testName = "PlotSRP_TC-58")
    public void verifyNavigateToPlotHomePage() throws Exception {
        TestUtil.waitForPageToLoad(driver);
        plotPage.clickPlotTabFromHome();
        plotPage.navigateToPlotHomePage(); // ensure correct city URL
        boolean onPlotHome = plotPage.isOnPlotHomePage();
        softAssert.assertTrue(onPlotHome, "Plot Home Page should open with Noida city data");
        softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
        softAssert.assertAll();
    }

    // PlotSRP_TC-59: Verify Presenting Plots and Land in Noida by Magicbricks section
    @Test(priority = 59, description = "Verify Presenting Plots and Land in Noida by Magicbricks section", testName = "PlotSRP_TC-59")
    public void verifyPresentingPlotsSection() throws Exception {
        plotPage.navigateToPlotHomePage();
        boolean sectionVisible = plotPage.isPresentingSectionVisible();
        softAssert.assertTrue(sectionVisible,
                "Presenting Plots and Land in Noida by Magicbricks section should be visible for different Plot category");
        softAssert.assertAll();
    }

    // PlotSRP_TC-60: Verify Plot category cards in Presenting section
	@Test(priority = 60, description = "Verify Plot category cards in Presenting Plots section", testName = "PlotSRP_TC-60")
	public void verifyPlotCategoryCardsInPresentingSection() throws Exception {

		plotPage.navigateToPlotHomePage();
		
		TabSwitch.setMainWindowHandle();
		softAssert.assertTrue(plotPage.openGatedCommunityPlots(), "plot in gated community card title mismatch");
		TabSwitch.tabswitchchild();
		softAssert.assertTrue(homepage.getSearchResultCount(homepage.getSearchCountLocator()) > 0, "No search results found");
		TabSwitch.closeCurrentTabAndSwitchBack();
		//TestUtil.navigateBrowser("refresh", driver);
		Thread.sleep(1000);

		plotPage.navigateToPlotHomePage();
		  TabSwitch.setMainWindowHandle();
		  softAssert.assertTrue(plotPage.openEastFacingPlots(),
		  "east facing card title mismatch"); 
		  TabSwitch.tabswitchchild();
		  softAssert.assertTrue(homepage.getSearchResultCount(homepage.
		  getSearchCountLocator()) > 0, "No search results found");
		  TabSwitch.closeCurrentTabAndSwitchBack(); 
		  TestUtil.navigateBrowser("refresh",
		  driver); Thread.sleep(1000);
		 

		  plotPage.navigateToPlotHomePage();
		  softAssert.assertTrue(plotPage.openAgricultureLandPlots(),
		  "agricultre card title mismatch");
		  
		  TabSwitch.tabswitchchild();
		  
		  softAssert.assertTrue(homepage.getSearchResultCount(homepage.
		  getSearchCountLocator()) > 0, "No search results found");
		  
		  TabSwitch.closeCurrentTabAndSwitchBack(); TestUtil.navigateBrowser("refresh",
		  driver); Thread.sleep(1000);
		  
		  plotPage.navigateToPlotHomePage();
		  softAssert.assertTrue(plotPage.openCornerPlots(),
		  "corner plot  card title mismatch");
		  
		  TabSwitch.switchToChildTab();
		  
		  softAssert.assertTrue(homepage.getSearchResultCount(homepage.
		  getSearchCountLocator()) > 0, "No search results found");
		  
		  TabSwitch.closeCurrentTabAndSwitchBack();
		 

		softAssert.assertAll();
	}

    // PlotSRP_TC-61: Verify Popular Investment Destinations section
    @Test(priority = 61, description = "Verify Popular Investment Destinations section", testName = "PlotSRP_TC-61")
    public void verifyPopularInvestmentDestinationsSection() throws Exception {
        plotPage.navigateToPlotHomePage();
        boolean visible = plotPage.isPopularInvestmentSectionVisible();
        softAssert.assertTrue(visible,
                "Popular Investment Destinations should be visible with different Corridor cards in nearby locations");
        softAssert.assertAll();
    }

    // PlotSRP_TC-62: Verify corridor cards in Popular Investment Destinations section
    @Test(priority = 62, description = "Verify corridor cards in Popular Investment Destinations section", testName = "PlotSRP_TC-62")
    public void verifyCorridorCardsInteractive() throws Exception {
        plotPage.navigateToPlotHomePage();
        boolean interactive = plotPage.areCorridorCardsInteractive();
        softAssert.assertTrue(interactive, "Corridor cards should be scrollable and clickable");
        softAssert.assertAll();
    }

    // PlotSRP_TC-63: Verify See More CTA under Popular Investment Destinations
    @Test(priority = 63, description = "Verify See More CTA under Popular Investment Destinations section", testName = "PlotSRP_TC-63")
    public void verifySeeMoreInvestmentCorridor() throws Exception {
        plotPage.navigateToPlotHomePage();
        boolean navigated = plotPage.clickSeeMoreInvestmentCorridor();
        softAssert.assertTrue(navigated, "Investment Corridor page should open for specific location in new tab/page");
        softAssert.assertAll();
    }

    // PlotSRP_TC-64: Verify View All CTA under Popular Investment Destinations
    @Test(priority = 64, description = "Verify View All CTA under Popular Investment Destinations section", testName = "PlotSRP_TC-64")
    public void verifyViewAllInvestmentCorridor() throws Exception {
        plotPage.navigateToPlotHomePage();
        boolean navigated = plotPage.clickViewAllInvestmentCorridor();
        softAssert.assertTrue(navigated, "Investment Corridor page should open for all locations");
        softAssert.assertAll();
    }

    // PlotSRP_TC-65: Verify Approved by Authorities section below HI banner
    @Test(priority = 65, description = "Verify Approved by Authorities section below HI Banner", testName = "PlotSRP_TC-65")
    public void verifyApprovedByAuthoritiesSection() throws Exception {
        plotPage.navigateToPlotHomePage();
        boolean visible = plotPage.isApprovedByAuthoritiesSectionVisible();
        softAssert.assertTrue(visible, "Approved by Authorities section should be visible");
        softAssert.assertAll();
    }

    // PlotSRP_TC-66: Verify See Plot CTA in Approved by Authorities section
    @Test(priority = 66, description = "Verify See Plot CTA in Approved by Authorities section", testName = "PlotSRP_TC-66")
    public void verifySeePlotsFromApprovedSection() throws Exception {
        plotPage.navigateToPlotHomePage();
        boolean navigated = plotPage.clickSeePlotsInApprovedSection();
        softAssert.assertTrue(navigated, "Should redirect to Plot SRP for selected Authority card");
        softAssert.assertAll();
    }

    // PlotSRP_TC-67: Verify Featured Plot section
    @Test(priority = 67, description = "Verify Featured Plot section", testName = "PlotSRP_TC-67")
    public void verifyFeaturedPlotSection() throws Exception {
        plotPage.navigateToPlotHomePage();
        boolean visible = plotPage.isFeaturedPlotsSectionVisible();
        softAssert.assertTrue(visible, "Featured Plot section should be visible with different Plot cards");
        softAssert.assertAll();
    }

    // PlotSRP_TC-68: Verify Plot cards inside Featured Plot section
    @Test(priority = 68, description = "Verify Plot cards inside Featured Plot section", testName = "PlotSRP_TC-68")
    public void verifyFeaturedPlotCardOpensLdp() throws Exception {
        plotPage.navigateToPlotHomePage();
        boolean navigated = plotPage.openFirstFeaturedPlotLdp();
        softAssert.assertTrue(navigated, "It should open the details page (LDP) for the selected plot");
        softAssert.assertAll();
    }

    // PlotSRP_TC-69: Verify Contact Now CTA in Featured Plot section
    @Test(priority = 69, description = "Verify Contact Now CTA in Featured Plot section", testName = "PlotSRP_TC-69")
    public void verifyFeaturedContactNowOpensForm() throws Exception {
        plotPage.navigateToPlotHomePage();
        boolean clicked = plotPage.clickFeaturedContactNow();
        softAssert.assertTrue(clicked, "Contact form should be open (Contact Now CTA clicked)");
        softAssert.assertAll();
    }

    // PlotSRP_TC-70: Verify Tools and Advice section widgets
	@Test(priority = 70, description = "Verify Tools and Advice section widgets", testName = "PlotSRP_TC-70")
	public void verifyToolsAndAdviceWidgets() throws Exception {
		plotPage.navigateToPlotHomePage();

		boolean emi = plotPage.openEmiCalculatorFromTools();
		softAssert.assertTrue(emi, "EMI Calculator widget navigation failed");
		TabSwitch.closeCurrentTabAndSwitchBack();

		plotPage.navigateToPlotHomePage();
		boolean interior = plotPage.openInteriorBudgetEstimatorFromTools();
		softAssert.assertTrue(interior, "Interior Budget Estimator widget navigation failed");
		TabSwitch.closeCurrentTabAndSwitchBack();

		plotPage.navigateToPlotHomePage();
		boolean rates = plotPage.openRatesAndTrendsFromTools();
		softAssert.assertTrue(rates, "Rates and Trends widget navigation failed");
		TabSwitch.closeCurrentTabAndSwitchBack();

		plotPage.navigateToPlotHomePage();
		boolean research = plotPage.openResearchInsightFromTools();
		softAssert.assertTrue(research, "Research Insight widget navigation failed");

		softAssert.assertAll();
	}

    // PlotSRP_TC-71: Verify “Your Real Estate Guide” section is displayed
    @Test(priority = 71, description = "Verify Your Real Estate Guide section", testName = "PlotSRP_TC-71")
    public void verifyRealEstateGuideSection() throws Exception {
        plotPage.navigateToPlotHomePage();
        boolean visible = plotPage.isRealEstateGuideSectionVisible();
        softAssert.assertTrue(visible, "\"Your Real Estate Guide\" section should be visible on the page");
        softAssert.assertAll();
    }

    // PlotSRP_TC-72: Verify Owner Plot section
    @Test(priority = 72, description = "Verify Owner Plot section", testName = "PlotSRP_TC-72")
    public void verifyOwnerPlotSection() throws Exception {
        plotPage.navigateToPlotHomePage();
        boolean visible = plotPage.isOwnerPlotsSectionVisible();
        softAssert.assertTrue(visible, "Owner Plot section should be visible with different Plot cards");
        softAssert.assertAll();
    }

    // PlotSRP_TC-73: Verify Plot cards inside Owner Plot section
    @Test(priority = 73, description = "Verify Plot cards inside Owner Plot section", testName = "PlotSRP_TC-73")
    public void verifyOwnerPlotCardOpensLdp() throws Exception {
        plotPage.navigateToPlotHomePage();
        boolean navigated = plotPage.openFirstOwnerPlotLdp();
        softAssert.assertTrue(navigated, "It should open the details page (LDP) for the selected owner plot");
        softAssert.assertAll();
    }

    // PlotSRP_TC-74: Verify Contact Now CTA in Owner Plot section
    @Test(priority = 74, description = "Verify Contact Now CTA in Owner Plot section", testName = "PlotSRP_TC-74")
    public void verifyOwnerPlotContactNow() throws Exception {
        plotPage.navigateToPlotHomePage();
        boolean clicked = plotPage.clickOwnerContactNow();
        softAssert.assertTrue(clicked, "Contact form should be open (Contact Now CTA in Owner Plot section)");
        softAssert.assertAll();
    }

    // PlotSRP_TC-75: Verify Plot Investment Guide section
    @Test(priority = 75, description = "Verify the Plot Investment Guide section", testName = "PlotSRP_TC-75")
    public void verifyPlotInvestmentGuideSection() throws Exception {
        plotPage.navigateToPlotHomePage();
        boolean ok = plotPage.isPlotInvestmentGuideScrollableAndClickable();
        softAssert.assertTrue(ok,
                "Plot Investment Guide should be scrollable, clickable and redirect to respective URL in different tab/page");
        softAssert.assertAll();
    }
}








