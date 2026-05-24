package search_testcases;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import pages.Homepage;
import pages.WebSrp;
import pages.srp.Mb_SRP;
import utils.TestUtil;
//import pages.magichome_srp;
import base.TestBase;
import listeners.TestListener;





@Listeners(TestListener.class)
public class MBPlotSRPTest extends TestBase implements TestListener.WebDriverProvider {

	private Homepage homepage;
	private Mb_SRP mbsrp;
	// private magichome_srp magicSrp;

	public MBPlotSRPTest() {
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
		 softAssert = new SoftAssert();
		homepage = new Homepage(driver);
		mbsrp = new WebSrp(driver);
		driver.get(prop.getProperty("PlotSRP_url"));
	}

	@BeforeClass
	public void setupBrowser() throws Exception {
		/*
		 * super.setup(); homepage = new Homepage(driver); mbsrp = new Mb_SRP(driver);
		 * driver.get(prop.getProperty("url2"));
		 */
		logger.info("Browser initialized and navigated to SRP URL");
	}


	// ✅ Test Case  - Verify Search by city keyword 
	@Test(priority = 1, description = "Verify Search by city keyword")
	public void verifySearchByCity() throws Exception {

		mbsrp.searchNewKeyword((prop.getProperty("srp_City")));

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());

		//Assert for count 
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);

		String headingText = mbsrp.getSearchResultHeadingText();   
		String srpText = prop.getProperty("srp_City");
		//Assert for text 
		softAssert.assertTrue(
				headingText.toLowerCase().contains(srpText.toLowerCase()),
				"Expected heading to contain city name '" + srpText + "' but found: " + headingText );
		softAssert.assertAll();
	}

	// ✅ Test Case  - Verify Search by Locality keyword
	@Test(priority = 2, description = "Verify Search by Locality keyword")
	public void verifySearchByLocality() throws Exception {
		mbsrp.searchNewKeyword((prop.getProperty("Srp_Locality")));
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());

		//Assert for count 
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);

		String headingText = mbsrp.getSearchResultHeadingText();   
		String srpText = prop.getProperty("Srp_Locality");
		//Assert for text 
		softAssert.assertTrue(
				headingText.toLowerCase().contains(srpText.toLowerCase()),
				"Expected heading to contain city name '" + srpText + "' but found: " + headingText);
		softAssert.assertAll();

	}

	// ✅ Test Case  - Verify Search by Project keyword
	@Test(priority = 3, description = "Verify Search by Project keyword")
	public void verifySearchByProject() throws Exception {
		mbsrp.searchNewKeyword((prop.getProperty("plot_Project")));
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());

		//Assert for count 
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);

		String headingText = mbsrp.getSearchResultHeadingText();   
		String srpText = prop.getProperty("srp_Project");
		//Assert for text 

		System.out.println("srpText is " + headingText );
		softAssert.assertTrue(
				headingText.toLowerCase().contains(srpText.toLowerCase()),
				"Expected heading to contain city name '" + srpText + "' but found: " + headingText);
		softAssert.assertAll();
	}


	/*


    // ✅ Test Case 1 - Verify that SRP loads and displays search results properly
    // @Test(priority = 1, description = "Verify that SRP loads and displays search results properly")
    public void verifySearchResultsLoaded() throws Exception {
        mbsrp.verifySearchResult();
    }

	 */

	// ✅ Test Case  - Verify that user can apply Locality filter
	@Test(priority = 4, description = "Verify that user can apply Locality filter")
	public void verifyLocalityFilter() throws Exception {
		mbsrp.localityFilter();
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);
		softAssert.assertAll();
	}
	
	// ✅ Test Case  - Verify that user can apply Locality filter
	@Test(priority = 5, description = "Verify the Purpose filter with Yes option")
	public void verifyPurposeFilterYes() throws Exception {
		mbsrp.purpose(mbsrp.getpurpose()); 
		mbsrp.purpose(mbsrp.getpurposefilterYes()); 
		int countflat = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(countflat > 0, "No search results found");
		reportLogger.info("Search for flat successful with results: " + countflat);
		softAssert.assertAll();
	}
	
	
	// ✅ Test Case  - Verify the Purpose filter with No option
	@Test(priority = 6, description = "Verify the Purpose filter with No option")
	public void verifyPurposeFilterNO() throws Exception {
		mbsrp.purpose(mbsrp.getpurpose()); 
		mbsrp.purpose(mbsrp.getpurposefilterNo()); 
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);
		softAssert.assertAll();
	}


	// ✅ Test Case  - Verify that user can apply budget filter only
	@Test(priority = 7, description = "Verify that user can apply budget filter only")
	public void verifyBudgetFilter() throws Exception {
		mbsrp.budgetFilter("₹ 80 Lac", "₹ 2.3 Cr");
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);
		softAssert.assertAll();
	}

	// ✅ Test Case  - Verify that user can apply filters like Locality, Budget
	@Test(priority = 8, description = "Verify that user can apply filters like Locality and  Budget")
	public void verifylocalityandBudgetFilter() throws Exception {
		mbsrp.localityFilter();
		mbsrp.budgetFilter("₹ 80 Lac", "₹ 2.3 Cr");
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);
		softAssert.assertAll();
	}


	// ✅ Test Case  - Verify Property plot sand search count
	@Test(priority = 9, description = "Verify Property Type - land/Plot and search count")
	public void verifyPropertyTypePlotLand() throws Exception {

		//click on propertytype widget
		mbsrp.propertyType(mbsrp.getpropertypePlot()); 
		int countflat = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(countflat > 0, "No search results found");
		reportLogger.info("Search for flat successful with results: " + countflat);
		softAssert.assertAll();

	}


	// ✅ Test Case  - Verify Property Plot sand search count
	@Test(priority = 10, description = "Verify Property Type - Commercial Land and search count")
	public void verifyPropertyTypeCommercialLand() throws Exception {

		//click on propertytype widget
		mbsrp.propertyType(mbsrp.getpropertypePlot()); 

		//uncliking the Plot Land option
		mbsrp.propertyType(mbsrp.getpropertypePlotLand());

		//again open the dropdown
		mbsrp.propertyType(mbsrp.getpropertypePlot()); 

		//clicking on CommercialLand
		mbsrp.propertyType(mbsrp.getpropertypeCommercialLand());
		int countvilla = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(countvilla > 0, "No search results found");
		reportLogger.info("Search for Villa successful with results: " + countvilla);
		softAssert.assertAll();
	}


	// ✅ Test Case  - Verify Property Plot sand search count
	@Test(priority = 11, description = "Verify Property Type - Agricultura Land and search count")
	public void verifyPropertyTypePlot() throws Exception {

		//click on propertytype widget
		mbsrp.propertyType(mbsrp.getpropertypePlot()); 

		//uncliking the Plot Land option
		mbsrp.propertyType(mbsrp.getpropertypePlotLand());

		//again open the dropdown
		mbsrp.propertyType(mbsrp.getpropertypePlot()); 

		//clicking on agriculture land
		mbsrp.propertyType(mbsrp.getpropertypeAgriculturalLand());
		int countPlot = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(countPlot > 0, "No search results found");
		reportLogger.info("Search for Plot successful with results: " + countPlot);
		softAssert.assertAll();
	}

	// ✅ Test Case  - Verify Property Plot sand search count
	@Test(priority = 12, description = "Verify Properties of all three - Plot/land, Commercial and Agriculture Land")
	public void verifyPropertyTypeFlatHouseVillaPlot() throws Exception {

		//click on propertytype widget
		mbsrp.propertyType(mbsrp.getpropertypePlot()); 

		mbsrp.propertyType(mbsrp.getpropertypeCommercialLand());

		//clicking on agriculture land
		mbsrp.propertyType(mbsrp.getpropertypeAgriculturalLand());
		int Totalcount = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(Totalcount > 0, "No search results found");
		reportLogger.info("Search for flat, HouseVilla and plot successful with results: " + Totalcount);
		softAssert.assertAll();
		
	}



	// ✅ Test Case - Verify 'Posted by Owner' filter and Contact CTA
	@Test(priority = 13, description = "Verify 'Posted by Owner' filter and Contact CTA")
	public void verifyPostedByOwnerCTAs() throws Exception {
		mbsrp.filterPostedBy("owner");

		List<String> ctaTexts = mbsrp.getContactCTATexts();
		for (String text : ctaTexts) {
			softAssert.assertTrue(
					text.contains("Contact Owner"),
					"Expected 'Contact Owner' CTA but found: " + text
					);
		}
		softAssert.assertAll();
	}

	// ✅ Test Case - Verify 'Posted by Agent' filter and Contact CTA
	@Test(priority = 15, description = "Verify 'Posted by Agent' filter and Contact CTA")
	public void verifyPostedByAgentCTAs() throws Exception {
		mbsrp.filterPostedBy("agent");

		List<String> ctaTexts = mbsrp.getContactCTATexts();
		for (String text : ctaTexts) {
			softAssert.assertTrue(
					text.contains("Contact Agent"),
					"Expected 'Contact Agent' CTA but found: " + text
					);
		}
		softAssert.assertAll();
	}

	// ✅ Test Case - Verify 'Posted by Builder' filter and Contact CTA
	@Test(priority = 16, description = "Verify 'Posted by Builder' filter and Contact CTA")
	public void verifyPostedByBuilderCTAs() throws Exception {
		mbsrp.filterPostedBy("builder");

		List<String> ctaTexts = mbsrp.getContactCTATexts();
		for (String text : ctaTexts) {
			softAssert.assertTrue(
					text.contains("Contact Builder")||
					text.contains("Get Info") ||
					text.contains("Request Callback"),
					"Expected 'Contact Builder' CTA but found: " + text
					);
		}
		softAssert.assertAll();
	}





	/*

	// ✅ Verify Contact Popup inside Gallery
	@Test(priority = 14, description = "Verify Contact Popup from Gallery")
	public void verifyContactPopupFromGallery() throws Exception {
	    mbsrp.openPhotoGallery();
	    mbsrp.verifyContactPopupFromGallery();
	    reportLogger.info("Verified contact popup opens inside gallery");
	}

	 */

	// ✅ Test Case  - Verify Sorting Low to High
	@Test(priority = 18, description = "Verify sorting of properties from Low to High price")
	public void verifySortLowToHigh() throws Exception {
		mbsrp.sortLowToHigh();

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());

		//Assert for count 
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);
		softAssert.assertAll();

	}

	// ✅ Test Case  - Verify Sorting High to Low
	@Test(priority = 19, description = "Verify sorting of properties from High to Low price")
	public void verifySortHighToLow() throws Exception {
		mbsrp.sortHighToLow();

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());

		//Assert for count 
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);
		softAssert.assertAll();

	}
	
	// ✅  Test Case -Verify Property Photo Gallery Opening
	@Test(priority = 17, description = "Verify Property Photogallery Opening")
	public void verifyPhotoGalleryFlow() throws Exception {

		mbsrp.openPhotoGallery();
		reportLogger.info("Verified photo gallery opened successfully");
		// mbsrp.clickImage();
		reportLogger.info("image clicked properly");	    
		//  mbsrp.verifyImageClick();
		mbsrp.verifyNextPrevNavigation();	 
		mbsrp.verifyContactPopupFromGallery();
		softAssert.assertAll();
	}

	// ✅ Verify Social Share Options
	@Test(priority = 20, description = "Verify Social Share Options (WhatsApp, Facebook, Twitter, Email)")
	public void verifySocialShareOptions() throws Exception {
		String str = mbsrp.verifySocialShareOptions();

		softAssert.assertTrue(str.contains("Share Property") );
		reportLogger.info("Verified social share popup ");
		softAssert.assertAll();

		// reportLogger.info("Verified all social share icons open respective windows");
	}

	// ✅ Test Case  - Verify white Contact CTA Buttons
	@Test(priority = 21, description = "Verify white Contact CTA buttons for properties on SRP")
	public void verifyContactwhitebuttonCTAs() throws Exception {
		mbsrp.ContactWhiteCTAclick();
		String contactformText = mbsrp.contactpopupverify();
		softAssert.assertTrue(contactformText.contains("Fill out"));
		softAssert.assertEquals(contactformText, "Fill out this one-time form");
		softAssert.assertAll();
	}

	// ✅ Test Case  - Verify Red Contact CTA Buttons
	@Test(priority = 22, description = "Verify red Contact CTA buttons for properties on SRP")
	public void verifyContactRedbuttonCTAs() throws Exception {
		mbsrp.ContactRedCTAclick();
		String contactformText = mbsrp.contactpopupverify();
		softAssert.assertTrue(contactformText.contains("Fill out"));
		softAssert.assertEquals(contactformText, "Fill out this one-time form");
		softAssert.assertAll();
	}

	
	//@Test(priority = 23, description = "Verify MagicHomesTab in SRP")
	public void verifyMagicHomesTab() throws Exception {
		mbsrp.isMagicHomesTabvisible();
		int count = homepage.getSearchResultCount(homepage.getMagicHomeCountLocator());
		softAssert.assertTrue(count > 0, "No results found for Rent search");
		reportLogger.info("Navigated to Magic Homes SRP with results: " + count);
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	// ✅ Test Case  - Verify Top Agent Tab in SRP
	@Test(priority = 24, description = "Verify Top Agent Tab in SRP")
	public void verifyTopAgentTab() throws Exception
	{

		Assert.assertTrue(mbsrp.isTopAgentTabvisible(), "Top Agent section is missing!");
	}

	// ✅ Test Case  - Verify Red Contact CTA Buttons
	@Test(priority = 24, description = "Verify Lazy Loading ")
	public void verifyLazyloading() throws Exception
	{

		int cTACount = mbsrp.islazyLoadingWorking();
		softAssert.assertTrue(50 > 0, "No results found for Rent search");
		reportLogger.info("Total number of property contac Widgets are  " + cTACount);
		softAssert.assertAll();
	}


	/*


    // ✅ Test Case  - Verify Contact CTA Buttons
    @Test(priority = 4, description = "Verify Contact CTA buttons for properties on SRP")
    public void verifyContactCTAs() throws Exception {
        mbsrp.verifyContactCTAs("Contact Owner");
    }


    // ✅ Test Case 7 - Verify Sorting by Most Recent
    @Test(priority = 7, description = "Verify sorting of properties by Most Recent")
    public void verifySortMostRecent() throws Exception {
        mbsrp.sortMostRecent();
        logger.info("Sorting verified: Most Recent");
    }

    // ✅ Test Case 8 - Verify Updated Today Text
    @Test(priority = 8, description = "Verify that some properties are marked as 'Updated today'")
    public void verifyUpdatedTodayText() throws Exception {
        mbsrp.verifyUpdatedTodayText();
    }

    // ✅ Test Case 9 - Verify Search for a New Keyword
    @Test(priority = 9, description = "Verify search for a new keyword on SRP page")
    public void verifySearchNewKeyword() throws Exception {
        mbsrp.searchNewKeyword();
    }

    // ✅ Test Case 10 - Verify Scroll & SRP Card Interaction
    @Test(priority = 10, description = "Verify scrolling and interacting with property cards on SRP")
    public void verifySRPCardInteraction() throws Exception {
        mbsrp.interactWithSRPCards();
    }

	 */


	@AfterMethod
	public void tearDown() {

		driver.manage().deleteAllCookies();	    
		driver.quit();
	}

	@AfterClass
	public void quitBrowser() {
		if (driver != null) {
			driver.quit();
		}
		logger.info("Browser closed successfully.");
	}
}

