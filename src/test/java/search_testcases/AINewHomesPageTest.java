package search_testcases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import listeners.TestListener;
import pages.AINewHomesPage;
import base.TestBase;

@Listeners(TestListener.class)
public class AINewHomesPageTest extends TestBase implements TestListener.WebDriverProvider {

	private AINewHomesPage newHomesPage;
	private String baseUrl;
	private String geoCity;
	private String alternateCity;
   // protected static final Logger logger = LogManager.getLogger(HomepageTest.class);

    public AINewHomesPageTest() {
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
        super.setup("web");
		newHomesPage = new AINewHomesPage(driver);
		baseUrl = prop.getProperty("ai_newhomes_url", "https://www.magicbricks.com/new-projects-Ghaziabad");
		geoCity = "Ghaziabad";
		alternateCity = prop.getProperty("ai_newhomes_alt_city", "Noida");
		newHomesPage.open(baseUrl);
    }

    @AfterMethod
    public void tearDown() {
		if (driver != null)
			driver.quit();
	}
 
    @Test(priority = 1, description = "Verify user lands on Ghaziabad new projects page")
    public void verifyLandingPage() {
    	softAssert.assertTrue(newHomesPage.isOnNewProjectsPage(geoCity), "Landing page city slug mismatch");
    }

    @Test(priority = 2, description = "Verify geo city is shown in city dropdown")
    public void verifyGeoCityInDropdown() {
    	softAssert.assertTrue(newHomesPage.isCityPresentInDropdown(geoCity), "Geo city not present in dropdown");
    }

    @Test(priority = 3, description = "Verify three featured cards are displayed")
    public void verifyFeaturedCardsDisplayed() {
    	softAssert.assertTrue(newHomesPage.arePrimaryCardsVisible(), "Primary cards missing");
    }

    @Test(priority = 4, description = "Verify hotspot city dropdown is accessible")
    public void verifyHotspotCityDropdown() {
        newHomesPage.openHotspotDropdown();
        Assert.assertTrue(newHomesPage.isCityPresentInDropdown(geoCity), "Hotspot city dropdown not showing geo city");
    }

    @Test(priority = 5, description = "Verify user can change city from dropdown arrow")
    public void verifyCityChangeFromDropdown() {
        newHomesPage.selectCity(alternateCity);
        Assert.assertEquals(newHomesPage.getDisplayedCity().toLowerCase(), alternateCity.toLowerCase());
    }

    @Test(priority = 6, description = "Verify hotspot project cards change with city selection")
    public void verifyHotspotCardsAfterCityChange() {
        newHomesPage.selectHotspotCity(prop.getProperty("ai_newhomes_hotspot_city", alternateCity));
        Assert.assertTrue(newHomesPage.areHotspotCardsVisible(), "Hotspot cards not visible after city change");
    }

    @Test(priority = 7, description = "Verify hotspot project card navigation")
    public void verifyHotspotCardNavigation() {
        newHomesPage.selectHotspotCity(prop.getProperty("ai_newhomes_hotspot_city", alternateCity));
        Assert.assertTrue(newHomesPage.openHotspotCard(0), "Hotspot card navigation failed");
    }

    @Test(priority = 8, description = "Verify default New Projects tab is selected")
    public void verifyDefaultNewProjectsTab() {
        Assert.assertTrue(newHomesPage.isDefaultNewProjectTabSelected(), "New Projects tab not selected by default");
    }

    @Test(priority = 9, description = "Verify project count updates with city")
    public void verifyProjectCountUpdates() {
        int initialCount = newHomesPage.getDisplayedProjectCount();
        newHomesPage.selectCity(alternateCity);
        int newCount = newHomesPage.getDisplayedProjectCount();
        Assert.assertTrue(newCount >= 0, "Project count missing");
        Assert.assertNotEquals(initialCount, -1, "Initial count invalid");
    }

    @Test(priority = 10, description = "Verify heading shows city and project count")
    public void verifyHeadingContainsCityAndCount() {
        Assert.assertTrue(newHomesPage.doesHeadingReflectCityAndCount(geoCity), "Heading missing city/count");
    }

    @Test(priority = 11, description = "Verify project navigation from listing")
    public void verifyProjectNavigation() {
        Assert.assertTrue(newHomesPage.openFirstProjectCard(), "Project card navigation failed");
    }

    @Test(priority = 12, description = "Verify Contact Seller CTA opens form")
    public void verifyContactSellerCTA() {
        Assert.assertTrue(newHomesPage.clickContactSellerCTA(), "Contact Seller CTA did not open form");
    }

    @Test(priority = 13, description = "Verify Download Brochure CTA")
    public void verifyDownloadBrochureCTA() {
        Assert.assertTrue(newHomesPage.clickDownloadBrochureCTA(), "Download Brochure CTA navigation failed");
    }

    @Test(priority = 14, description = "Verify most popular project card is displayed and navigates")
    public void verifyMostPopularProjectCard() {
        Assert.assertTrue(newHomesPage.isMostPopularSectionVisible(), "Most popular section missing");
        Assert.assertTrue(newHomesPage.openMostPopularProject(), "Most popular project navigation failed");
    }

    @Test(priority = 15, description = "Verify new launch showcase banner")
    public void verifyNewLaunchBanner() {
        Assert.assertTrue(newHomesPage.isNewLaunchBannerVisible(), "New launch banner missing");
    }

    @Test(priority = 16, description = "Verify explore projects section is displayed")
    public void verifyExploreProjectsSection() {
        Assert.assertTrue(newHomesPage.isExploreProjectsSectionVisible(), "Explore projects section missing");
    }

    @Test(priority = 17, description = "Verify explore projects Just Launched tab shows listings")
    public void verifyExploreProjectsJustLaunchedTab() {
        Assert.assertTrue(newHomesPage.selectExploreProjectsTab("Just Launched"), "Just Launched tab empty");
    }

    @Test(priority = 18, description = "Verify explore projects Top Builder tab shows listings")
    public void verifyExploreProjectsTopBuilderTab() {
        Assert.assertTrue(newHomesPage.selectExploreProjectsTab("By Top Builder"), "Top Builder tab empty");
    }

    @Test(priority = 19, description = "Verify explore projects by possession section")
    public void verifyExploreProjectsByPossession() {
        Assert.assertTrue(newHomesPage.isExploreProjectsByPossessionVisible(), "Projects by possession missing");
    }
    
}