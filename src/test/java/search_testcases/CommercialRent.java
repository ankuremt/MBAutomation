

package search_testcases;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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
public class CommercialRent extends TestBase implements TestListener.WebDriverProvider {

	private Homepage homepage;
	private Mb_SRP mbsrp;
	// private magichome_srp magicSrp;

	public CommercialRent() {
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
		driver.get(prop.getProperty("commercial_rent"));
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
		mbsrp.searchNewKeyword((prop.getProperty("Commercial_Locality")));
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());

		//Assert for count 
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);

		/*
		String headingText = mbsrp.getSearchResultHeadingText();   
		String srpText = prop.getProperty("Srp_Locality");
		//Assert for text 
		softAssert.assertTrue(
				headingText.toLowerCase().contains(srpText.toLowerCase()),
				"Expected heading to contain city name '" + srpText + "' but found: " + headingText);
				*/
		softAssert.assertAll();

	}

	// ✅ Test Case  - Verify Search by Project keyword
	@Test(priority = 3, description = "Verify Search by Project keyword")
	public void verifySearchByProject() throws Exception {
		mbsrp.searchNewKeyword((prop.getProperty("Commercial_Project")));
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());

		//Assert for count 
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);

		/*
		String headingText = mbsrp.getSearchResultHeadingText();   
		String srpText = prop.getProperty("srp_Project");
		//Assert for text 

		System.out.println("srpText is " + headingText );
		softAssert.assertTrue(
				headingText.toLowerCase().contains(srpText.toLowerCase()),
				"Expected heading to contain city name '" + srpText + "' but found: " + headingText);
				*/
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


	// ✅ Test Case  - Verify that user can apply budget filter only
	@Test(priority = 5, description = "Verify that user can apply budget filter only")
	public void verifyBudgetFilter() throws Exception {
		mbsrp.budgetFilter("₹ 30000", "₹ 2 Lac");
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);
		softAssert.assertAll();
	}

	// ✅ Test Case  - Verify that user can apply filters like Locality, Budget
	@Test(priority = 6, description = "Verify that user can apply filters like Locality, Budget")
	public void verifylocalityandBudgetFilter() throws Exception {
		mbsrp.localityFilter();
		mbsrp.budgetFilter("₹ 30000", "₹ 2 Lac");
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);
		softAssert.assertAll();
	}


	// ✅ Test Case  - Verify Property Type -office space sand search count
	@Test(priority = 7, description = " Verify Property Type -office space sand search coun")
	public void verifyPropertyTypegetOfficeSpace() throws Exception {

		//click on propertytype widget
		mbsrp.searchMainFilter(mbsrp.getpropertyTypeCommmercial()); 
		mbsrp.searchMainFilter(mbsrp.getshopShowroom()); //deselecting the showrrom option 
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search for flat successful with results: " + count);
		softAssert.assertAll();

	}


	// ✅ Test Case  - Verify Property Type - Showroom sand search count
	@Test(priority = 8, description = " Verify Property Type - Showroom sand search count")
	public void verifyPropertyTypeHouseShopShowroom() throws Exception {
		//click on propertytype widget
		mbsrp.searchMainFilter(mbsrp.getpropertyTypeCommmercial()); 
		mbsrp.searchMainFilter(mbsrp.getofficeSpace()); //deselecting the office space option
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search for flat successful with results: " + count);
		softAssert.assertAll();
	}

	// ✅ Test Case  - Verify Property Type - Commercial Land search count
	@Test(priority = 9, description = " Verify Property Type - Commercial Land sand search count")
	public void verifyPropertyTypeCommercialLand() throws Exception {
		//click on propertytype widget
		mbsrp.searchMainFilter(mbsrp.getpropertyTypeCommmercial()); 
		mbsrp.searchMainFilter(mbsrp.getshopShowroom()); //deselecting the showrrom option 
		mbsrp.searchMainFilter(mbsrp.getofficeSpace()); //deselecting the office space option
		mbsrp.searchMainFilter(mbsrp.getcommercialLand()); 

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search for flat successful with results: " + count);
		softAssert.assertAll();
	}

	@Test(priority = 10, description = " Verify Property Type - Warehouse Godown sand search count")
	public void verifyPropertyTypegetwarehouseGodown() throws Exception {
		//click on propertytype widget
		mbsrp.searchMainFilter(mbsrp.getpropertyTypeCommmercial()); 
		mbsrp.searchMainFilter(mbsrp.getshopShowroom()); //deselecting the showrrom option 
		mbsrp.searchMainFilter(mbsrp.getofficeSpace()); //deselecting the office space option
		mbsrp.searchMainFilter(mbsrp.getwarehouseGodown()); 
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search for flat successful with results: " + count);
		softAssert.assertAll();
	}

	@Test(priority = 11, description = " Verify Property Type - industrial Building sand search count")
	public void verifyPropertyTypeindustrialBuilding() throws Exception {
		//click on propertytype widget
		mbsrp.searchMainFilter(mbsrp.getpropertyTypeCommmercial()); 
		mbsrp.searchMainFilter(mbsrp.getshopShowroom()); //deselecting the showrrom option 
		mbsrp.searchMainFilter(mbsrp.getofficeSpace()); //deselecting the office space option
		mbsrp.searchMainFilter(mbsrp.getindustrialBuilding()); 
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search for flat successful with results: " + count);
		softAssert.assertAll();
	}

	@Test(priority = 12, description = " Verify Property Type - Industrial Shed sand search count")
	public void verifyPropertyTypegetindustrialShed() throws Exception {
		//click on propertytype widget
		mbsrp.searchMainFilter(mbsrp.getpropertyTypeCommmercial()); 
		mbsrp.searchMainFilter(mbsrp.getshopShowroom()); //deselecting the showrrom option 
		mbsrp.searchMainFilter(mbsrp.getofficeSpace()); //deselecting the office space option
		mbsrp.searchMainFilter(mbsrp.getindustrialShed()); 
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search for flat successful with results: " + count);
		softAssert.assertAll();
	}

	@Test(priority = 13, description = " Verify Property Type - Coworking Space sand search count")
	public void verifyPropertyTypegetgetcoworkingSpace() throws Exception {
		//click on propertytype widget
		mbsrp.searchMainFilter(mbsrp.getpropertyTypeCommmercial()); 
		mbsrp.searchMainFilter(mbsrp.getshopShowroom()); //deselecting the showrrom option 
		mbsrp.searchMainFilter(mbsrp.getofficeSpace()); //deselecting the office space option
		mbsrp.searchMainFilter(mbsrp.getcoworkingSpace()); 
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search for flat successful with results: " + count);
		softAssert.assertAll();
	}
	

	@Test(priority = 14, description = "Verify Property Type - select all available options")
	public void verifyPropertyTypeHousAllq() throws Exception {

		mbsrp.searchMainFilter(mbsrp.getpropertyTypeCommmercial());
		// ✅ Maintain order using LinkedHashMap
		Map<String, By> propertyTypes = new LinkedHashMap<>();

		// mbsrp.searchMainFilter(mbsrp.getpropertyTypeCommmercial());
		//  propertyTypes.put("Commercial", mbsrp.getpropertyTypeCommmercial());
		propertyTypes.put("CommercialLand", mbsrp.getcommercialLand()); 
		propertyTypes.put("Warehouse/Godown", mbsrp.getwarehouseGodown());
		propertyTypes.put("Industrial Building", mbsrp.getindustrialBuilding());
		propertyTypes.put("Industrial Shed", mbsrp.getindustrialShed());
		propertyTypes.put("Industrial Shed", mbsrp.getcoworkingSpace());


		// ✅ Iterate safely
		propertyTypes.forEach((name, locator) -> {
			mbsrp.clickIfAvailable(locator, name);
		});
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search for flat successful with results: " + count);
		softAssert.assertAll();
	}

	
	// ✅ Test Case  - Verify business type - Jwellery Option and search count
		@Test(priority = 15, description = "Verify Business type - Jwellery Option and search count")
	public void verifyPropertyTypeBusinessType() throws Exception {

		//click on businesstype filter widget
		mbsrp.searchMainFilter(mbsrp.getbusinessType()); 

		//clicking on jwellery option
		mbsrp.propertyType(mbsrp.getbussinessOptionJwellery());
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search for flat successful with results: " + count);
		softAssert.assertAll();
	}

	// ✅ Test Case  - Verify total seats needed for the commercial property
	@Test(priority = 16, description = "Verify total seats needed for the commercial property")
	public void verifyFilterSeats() throws Exception {

		//click on businesstype filter widget
		mbsrp.searchMainFilter(mbsrp.getseatsFilter()); 

		//clicking on jwellery option
		mbsrp.selectSeatsFilter();
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search for flat successful with results: " + count);
	}


	// ✅ Test Case - Verify 'Posted by Owner' filter and Contact CTA
	//	@Test(priority = 14, description = "Verify 'Posted by Owner' filter and Contact CTA")
	public void verifyPostedByOwnerCTAs() throws Exception {
		mbsrp.filterPostedBy("owner");
		Thread.sleep(2000);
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
	//	@Test(priority = 15, description = "Verify 'Posted by Agent' filter and Contact CTA")
	public void verifyPostedByAgentCTAs() throws Exception {
		mbsrp.filterPostedBy("agent");
		Thread.sleep(2000);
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
	//	@Test(priority = 16, description = "Verify 'Posted by Builder' filter and Contact CTA")
	public void verifyPostedByBuilderCTAs() throws Exception {
		mbsrp.filterPostedBy("builder");
		Thread.sleep(2000);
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


	// ✅ Test Case  - Verify Sorting Low to High
	@Test(priority = 17, description = "Verify sorting of properties from Low to High price")
	public void verifySortLowToHigh() throws Exception {
		mbsrp.sortLowToHigh();

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());

		//Assert for count 
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);

	}

	// ✅ Test Case  - Verify Sorting High to Low
	@Test(priority = 18, description = "Verify sorting of properties from High to Low price")
	public void verifySortHighToLow() throws Exception {
		mbsrp.sortHighToLow();

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());

		//Assert for count 
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);

	}

	// ✅  Test Case -Verify Property Photo Gallery Opening
	@Test(priority = 19, description = "Verify Property Photogallery Opening")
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

	/*

		// ✅ Verify Contact Popup inside Gallery
		@Test(priority = 14, description = "Verify Contact Popup from Gallery")
		public void verifyContactPopupFromGallery() throws Exception {
		    mbsrp.openPhotoGallery();
		    mbsrp.verifyContactPopupFromGallery();
		    reportLogger.info("Verified contact popup opens inside gallery");
		}

	 */



	// ✅ Verify Social Share Options
	@Test(priority = 20, description = "Verify Social Share Options (WhatsApp, Facebook, Twitter, Email)")
	public void verifySocialShareOptions() throws Exception {
		String str = mbsrp.verifySocialShareOptions();

		softAssert.assertTrue(str.contains("Share Property") );
		reportLogger.info("Verified social share popup ");
		// reportLogger.info("Verified all social share icons open respective windows");
	}

	// ✅ Test Case  - Verify white Contact CTA Buttons
	@Test(priority = 21, description = "Verify white Contact CTA buttons for properties on SRP")
	public void verifyContactwhitebuttonCTAs() throws Exception {
		mbsrp.ContactWhiteCTAclick();
		String contactformText = mbsrp.contactpopupverify();
		softAssert.assertTrue(contactformText.contains("Fill out"));
		softAssert.assertEquals(contactformText, "Fill out this one-time form");
	}

	// ✅ Test Case  - Verify Red Contact CTA Buttons
	@Test(priority = 22, description = "Verify red Contact CTA buttons for properties on SRP")
	public void verifyContactRedbuttonCTAs() throws Exception {
		mbsrp.ContactRedCTAclick();
		String contactformText = mbsrp.contactpopupverify();
		softAssert.assertTrue(contactformText.contains("Fill out"));
		softAssert.assertEquals(contactformText, "Fill out this one-time form");
	}

	// ✅ Test Case  - Verify Red Contact CTA Buttons
	@Test(priority = 23, description = "Verify Commercial Complex Tab in SRP")
	public void verifyCommercialcomplexTab() throws Exception {
		int count  = mbsrp.openCommercialcomplexTab();

		softAssert.assertTrue(count > 20, "No results found for Commercial Complex");
		reportLogger.info("Navigated to Commercial complex: " + count);
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	// ✅ Test Case  - Verify Red Contact CTA Buttons
	@Test(priority = 24, description = "Verify Top Agent Tab in SRP")
	public void verifyTopAgentTab() throws Exception
	{

		Assert.assertTrue(mbsrp.isTopAgentTabvisible(), "Top Agent section is missing!");
	}

	// ✅ Test Case  - Verify Red Contact CTA Buttons
	@Test(priority = 25, description = "Verify Lazy Loading Tab in SRP")
	public void verifyLazyloading() throws Exception
	{

		int cTACount = mbsrp.islazyLoadingWorking();
		softAssert.assertTrue(cTACount > 50, "No results found for Rent search");
		reportLogger.info("Total number of property contac Widgets are  " + cTACount);
		softAssert.assertAll();
	}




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




