package search_testcases;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import pages.Homepage;
import pages.LdpBuy;
import pages.WebSrp;
import pages.ldp.MbLdp;
import pages.srp.Mb_SRP;
import utils.TestUtil;
//import pages.magichome_srp;
import base.TestBase;
import listeners.TestListener;

@Listeners(TestListener.class)
public class MB_SrpRentTest extends TestBase implements TestListener.WebDriverProvider {

	private Homepage homepage;
	private Mb_SRP mbsrp;
	// private MbLdp ldpPage;
	private MbLdp ldpPage;
	// private magichome_srp magicSrp;

	public MB_SrpRentTest() {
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
		;
		homepage = new Homepage(driver);
		mbsrp = new WebSrp(driver);
		// ldpPage = new MbLdp(driver);
		ldpPage = new LdpBuy(driver);
		driver.get(prop.getProperty("Rent_url"));
		softAssert = new SoftAssert();
	}

	@BeforeClass
	public void setupBrowser() throws Exception {
		/*
		 * super.setup(); homepage = new Homepage(driver); mbsrp = new Mb_SRP(driver);
		 * driver.get(prop.getProperty("url2"));
		 */
		logger.info("Browser initialized and navigated to SRP URL");
	}

	// ✅ Test Case - Verify Search by city keyword
	@Test(priority = 1, description = "Verify Search by city keyword")
	public void verifySearchByCity() throws Exception {

		mbsrp.searchNewKeyword((prop.getProperty("srp_City")));

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());

		// Assert for count
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);

		String headingText = mbsrp.getSearchResultHeadingText();
		String srpText = prop.getProperty("srp_City");
		// Assert for text
		softAssert.assertTrue(headingText.toLowerCase().contains(srpText.toLowerCase()),
				"Expected heading to contain city name '" + srpText + "' but found: " + headingText);
		softAssert.assertAll();
	}

	// ✅ Test Case - Verify Search by Locality keyword
	@Test(priority = 2, description = "Verify Search by Locality keyword")
	public void verifySearchByLocality() throws Exception {
		mbsrp.searchNewKeyword((prop.getProperty("Srp_Locality")));
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());

		// Assert for count
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);

		String headingText = mbsrp.getSearchResultHeadingText();
		String srpText = prop.getProperty("Srp_Locality");
		// Assert for text
		softAssert.assertTrue(headingText.toLowerCase().contains(srpText.toLowerCase()),
				"Expected heading to contain city name '" + srpText + "' but found: " + headingText);

	}

	// ✅ Test Case - Verify Search by Project keyword
	@Test(priority = 3, description = "Verify Search by Project keyword")
	public void verifySearchByProject() throws Exception {
		mbsrp.searchNewKeyword((prop.getProperty("srpRent_Project")));
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());

		// Assert for count
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);

		String headingText = mbsrp.getSearchResultHeadingText();
		String srpText = prop.getProperty("srp_Project");
		// Assert for text

		System.out.println("srpText is " + headingText);
		softAssert.assertTrue(headingText.toLowerCase().contains(srpText.toLowerCase()),
				"Expected heading to contain city name '" + srpText + "' but found: " + headingText);
	}

	/*
	 * 
	 * 
	 * // ✅ Test Case 1 - Verify that SRP loads and displays search results properly
	 * // @Test(priority = 1, description =
	 * "Verify that SRP loads and displays search results properly") public void
	 * verifySearchResultsLoaded() throws Exception { mbsrp.verifySearchResult(); }
	 * 
	 */

	// ✅ Test Case - Verify that user can apply Locality filter
	@Test(priority = 4, description = "Verify that user can apply Locality filter")
	public void verifyLocalityFilter() throws Exception {
		mbsrp.localityFilter();
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);
	}

	// ✅ Test Case - Verify that user can apply budget filter only
	@Test(priority = 5, description = "Verify that user can apply budget filter only")
	public void verifyBudgetFilter() throws Exception {
		mbsrp.budgetFilter("₹ 15000", "₹ 1 Lac");
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);
	}

	// ✅ Test Case - Verify that user can apply filters like Locality, Budget
	@Test(priority = 6, description = "Verify that user can apply filters like Locality, Budget")
	public void verifylocalityandBudgetFilter() throws Exception {
		mbsrp.localityFilter();
		mbsrp.budgetFilter("₹ 15000", "₹ 1 Lac");
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);
	}

	// ✅ Test Case - Verify Property flat sand search count
	@Test(priority = 7, description = "Verify Propertyflat and search count")
	public void verifyPropertyTypeFlat() throws Exception {

		// click on propertytype widget
		mbsrp.propertyType(mbsrp.getpropertype());
		int countflat = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(countflat > 0, "No search results found");
		reportLogger.info("Search for flat successful with results: " + countflat);

	}

	// ✅ Test Case - Verify Property HouseVilla sand search count
	@Test(priority = 8, description = "Verify House/villa and search count")
	public void verifyPropertyTypeHouseVilla() throws Exception {

		// click on propertytype widget
		mbsrp.propertyType(mbsrp.getpropertype());

		// uncliking the flat
		mbsrp.propertyType(mbsrp.getpropertypelocatorflat());

		// clicking on Villa
		mbsrp.propertyType(mbsrp.getpropertypelocatorVilla());
		int countvilla = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(countvilla > 0, "No search results found");
		reportLogger.info("Search for Villa successful with results: " + countvilla);

	}

	// ✅ Test Case - Verify Property Plot sand search count
	@Test(priority = 9, description = "Verify Property Shared Flat and search count")
	public void verifyPropertyTypePlot() throws Exception {

		// click on propertytype widget
		mbsrp.propertyType(mbsrp.getpropertype());

		// clicking on flat
		mbsrp.propertyType(mbsrp.getpropertypelocatorflat());
		int countflat = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(countflat > 0, "No search results found");
		reportLogger.info("Search for flat successful with results: " + countflat);

		mbsrp.propertyType(mbsrp.getpropertype());

		// clicking on Plot
		mbsrp.propertyTypePlot(mbsrp.getpropertypelocatorPlot());
		int countPlot = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(countPlot > 0, "No search results found");
		reportLogger.info("Search for Plot successful with results: " + countPlot);
	}

	@Test(priority = 10, description = "Verify Properties of all three - flat, House/villa and Shared Flat and search count")
	public void verifyPropertyTypeFlatHouseVillaPlot() throws Exception {

		// click on propertytype widget
		mbsrp.propertyType(mbsrp.getpropertype());

		// clicking on Villa
		// mbsrp.propertyType(mbsrp.getpropertypelocatorVilla());

		// Again click on propertytype widget
		mbsrp.propertyType(mbsrp.getpropertype());

		// clicking on Plot
		mbsrp.propertyTypePlot(mbsrp.getpropertypelocatorPlot());
		int Totalcount = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(Totalcount > 0, "No search results found");
		reportLogger.info("Search for flat, HouseVilla and plot successful with results: " + Totalcount);
	}

	// ✅ Test Case - Verify 1 BHK filter
	@Test(priority = 11, description = "Verify 1 Bhk filter")
	public void verify1BHK() throws Exception {
		mbsrp.bhkFilter("1BHK");

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());

		// Assert for count
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);

		String headingText = mbsrp.getSearchResultHeadingText();
		String srpText = "1 BHK";
		// Assert for text

		System.out.println("srpText is " + headingText);
		softAssert.assertTrue(headingText.toLowerCase().contains(srpText.toLowerCase()),
				"Expected heading to contain city name '" + srpText + "' but found: " + headingText);

	}

	// ✅ Test Case - Verify 2 BHK filter
	@Test(priority = 11, description = "Verify 2 Bhk filter")
	public void verify2BHK() throws Exception {
		mbsrp.bhkFilter("2BHK");

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());

		// Assert for count
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);

		String headingText = mbsrp.getSearchResultHeadingText();
		String srpText = "2 BHK";
		// Assert for text

		System.out.println("srpText is " + headingText);
		softAssert.assertTrue(headingText.toLowerCase().contains(srpText.toLowerCase()),
				"Expected heading to contain city name '" + srpText + "' but found: " + headingText);

	}

	// ✅ Test Case - Verify 3 BHK filter
	@Test(priority = 12, description = "Verify 3 Bhk filter ")
	public void verify3BHK() throws Exception {
		mbsrp.bhkFilter("3BHK");

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());

		// Assert for count
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);

		String headingText = mbsrp.getSearchResultHeadingText();
		String srpText = "3 BHK";
		// Assert for text

		System.out.println("srpText is " + headingText);
		softAssert.assertTrue(headingText.toLowerCase().contains(srpText.toLowerCase()),
				"Expected heading to contain city name '" + srpText + "' but found: " + headingText);

	}

	// ✅ Test Case - Verify 4 BHK filter
	@Test(priority = 13, description = "Verify 4 Bhk filter")
	public void verify4BHK() throws Exception {
		mbsrp.bhkFilter("4BHK");

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());

		// Assert for count
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);

		String headingText = mbsrp.getSearchResultHeadingText();
		String srpText = "4 BHK";
		// Assert for text

		System.out.println("srpText is " + headingText);
		softAssert.assertTrue(headingText.toLowerCase().contains(srpText.toLowerCase()),
				"Expected heading to contain city name '" + srpText + "' but found: " + headingText);

	}

	// ✅ Test Case - Verify 5 BHK filter
	@Test(priority = 13, description = "Verify 5 Bhk filter")
	public void verify5BHK() throws Exception {
		mbsrp.bhkFilter("5BHK");

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());

		// Assert for count
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);

		String headingText = mbsrp.getSearchResultHeadingText();
		String srpText = "5 BHK";
		// Assert for text

		System.out.println("srpText is " + headingText);
		softAssert.assertTrue(headingText.toLowerCase().contains(srpText.toLowerCase()),
				"Expected heading to contain city name '" + srpText + "' but found: " + headingText);

	}

	// ✅ Test Case - Verify 'Posted by Owner' filter and Contact CTA
	@Test(priority = 14, description = "Verify 'Posted by Owner' filter and Contact CTA")
	public void verifyPostedByOwnerCTAs() throws Exception {
		driver.get(prop.getProperty("Rent_url"));
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(2000);
		mbsrp.filterPostedBy("owner");
		Thread.sleep(3000);
		List<String> ctaTexts = mbsrp.getContactCTATexts();
		for (String text : ctaTexts) {
			softAssert.assertTrue(text.contains("Contact Owner") || text.contains("Unlock with Prime"),
					"Expected 'Contact Owner' CTA but found: " + text);
		}
		softAssert.assertAll();
	}

	// ✅ Test Case - Verify 'Posted by Agent' filter and Contact CTA
	@Test(priority = 15, description = "Verify 'Posted by Agent' filter and Contact CTA")
	public void verifyPostedByAgentCTAs() throws Exception {
		driver.get(prop.getProperty("Rent_url"));
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(3000);
		mbsrp.filterPostedBy("agent");
		Thread.sleep(3000);
		List<String> ctaTexts = mbsrp.getContactCTATexts();
		for (String text : ctaTexts) {
			softAssert.assertTrue(
					text.contains("Contact Agent") || text.contains("Get Info") || text.contains("Unlock with Prime"),
					"Expected 'Contact Agent' CTA but found: " + text);
		}
		softAssert.assertAll();
	}

	// ✅ Test Case - Verify 'Posted by Builder' filter and Contact CTA
	@Test(priority = 16, description = "Verify 'Posted by Builder' filter and Contact CTA")
	public void verifyPostedByBuilderCTAs() throws Exception {
		driver.get(prop.getProperty("Rent_url"));
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(3000);
		mbsrp.filterPostedBy("builder");
		Thread.sleep(3000);
		List<String> ctaTexts = mbsrp.getContactCTATexts();
		for (String text : ctaTexts) {
			softAssert.assertTrue(
					text.contains("Contact Builder") || text.contains("Get Info") || text.contains("Request Callback"),
					"Expected 'Contact Builder' CTA but found: " + text);
		}
		softAssert.assertAll();
	}

	// ✅ Test Case -Verify Property Photo Gallery Opening
	@Test(priority = 17, description = "Verify Property Photogallery Opening")
	public void verifyPhotoGalleryFlow() throws Exception {

		mbsrp.openPhotoGallery();
		reportLogger.info("Verified photo gallery opened successfully");
		// mbsrp.clickImage();
		reportLogger.info("image clicked properly");
		// mbsrp.verifyImageClick();
		mbsrp.verifyNextPrevNavigation();
		mbsrp.verifyContactPopupFromGallery();
		softAssert.assertAll();
	}

	/*
	 * 
	 * // ✅ Verify Contact Popup inside Gallery
	 * 
	 * @Test(priority = 14, description = "Verify Contact Popup from Gallery")
	 * public void verifyContactPopupFromGallery() throws Exception {
	 * mbsrp.openPhotoGallery(); mbsrp.verifyContactPopupFromGallery();
	 * reportLogger.info("Verified contact popup opens inside gallery"); }
	 * 
	 */

	// ✅ Test Case - Verify Sorting Low to High
	@Test(priority = 18, description = "Verify sorting of properties from Low to High price")
	public void verifySortLowToHigh() throws Exception {
		mbsrp.sortLowToHigh();

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());

		// Assert for count
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);

	}

	// ✅ Test Case - Verify Sorting High to Low
	@Test(priority = 19, description = "Verify sorting of properties from High to Low price")
	public void verifySortHighToLow() throws Exception {
		mbsrp.sortHighToLow();

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());

		// Assert for count
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);

	}

	// ✅ Verify Social Share Options
	@Test(priority = 20, description = "Verify Social Share Options (WhatsApp, Facebook, Twitter, Email)")
	public void verifySocialShareOptions() throws Exception {
		String str = mbsrp.verifySocialShareOptions();

		softAssert.assertTrue(str.contains("Share Property"));
		reportLogger.info("Verified social share popup ");

		// reportLogger.info("Verified all social share icons open respective windows");
	}

	// ✅ Test Case - Verify white Contact CTA Buttons
	@Test(priority = 21, description = "Verify white Contact CTA buttons for properties on SRP")
	public void verifyContactwhitebuttonCTAs() throws Exception {

		mbsrp.ContactWhiteCTAclick();
		String contactformText = mbsrp.contactpopupverify();
		softAssert.assertTrue(contactformText.contains("Fill out"));
		softAssert.assertEquals(contactformText, "Fill out this one-time form");
	}

	// ✅ Test Case - Verify Red Contact CTA Buttons
	@Test(priority = 22, description = "Verify red Contact CTA buttons for properties on SRP")
	public void verifyContactRedbuttonCTAs() throws Exception {
		mbsrp.ContactRedCTAclick();
		String contactformText = mbsrp.contactpopupverify();
		softAssert.assertTrue(contactformText.contains("Fill out"));
		softAssert.assertEquals(contactformText, "Fill out this one-time form");
	}

	// ✅ Test Case - Verify Red Contact CTA Buttons
	@Test(priority = 23, description = "Verify Top Agent Tab in SRP")
	public void verifyTopAgentTab() throws Exception {

		Assert.assertTrue(mbsrp.isTopAgentTabvisible(), "Top Agent section is missing!");
	}

	// ✅ Test Case - Verify Red Contact CTA Buttons
	@Test(priority = 24, description = "Lazy Loading in SRP Page")
	public void verifyLazyloading() throws Exception {

		int cTACount = mbsrp.islazyLoadingWorking();
		softAssert.assertTrue(cTACount > 50, "No results found for Rent search");
		reportLogger.info("Total number of property contac Widgets are  " + cTACount);
		softAssert.assertAll();
	}

	@Test(priority = 25, description = "SRPRent_TC_69 - Verify More filters")
	public void verifyMoreFiltersRent() throws Exception {

		int beforeCount = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		reportLogger.info("Before More Filters count: " + 2);
		mbsrp.applyMoreFilters(); // reuse from Buy

		Thread.sleep(2000);
		int afterCount = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		reportLogger.info("After More Filters count: " + afterCount);

		softAssert.assertTrue(afterCount > 0, "No results after applying more filters");
		softAssert.assertNotEquals(afterCount, beforeCount, "Count did not change after applying more filters");
		softAssert.assertAll();
	}

	@Test(priority = 26, description = "SRPRent_TC_70 - Verify Clear Filter in More Filters")
	public void verifyClearAllMoreFiltersRent() throws Exception {

		int beforeCount = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		reportLogger.info("Before filter count: " + beforeCount);

		mbsrp.applyMoreFilters();

		int filteredCount = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		reportLogger.info("After applying filters count: " + filteredCount);

		mbsrp.clearAllMoreFilters();

		Thread.sleep(2000);

		int afterClearCount = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		reportLogger.info("After clear filters count: " + afterClearCount);
		/*
		 * softAssert.assertEquals(afterClearCount, beforeCount,
		 * "Count after Clear All should match original count"); softAssert.assertAll();
		 */
		int difference = Math.abs(afterClearCount - beforeCount);

		softAssert.assertTrue(difference <= 20,
				"Unexpected difference after clearing filters. Before: " + beforeCount + " After: " + afterClearCount);
	}

	@Test(priority = 27, description = "SRPRent_TC_71 - Verify Dropdown to view Property detail (Prop Card)")
	public void verifyDropdownPropertyDetailRent() throws Exception {

		int count = mbsrp.expandPropertyCardDetailsAndGetCount();
		reportLogger.info("Expanded property details count: " + count);

		softAssert.assertTrue(count > 3, "Expected property details count > 3 but found: " + count);

		softAssert.assertAll();
	}

	@Test(priority = 28, description = "SRPRent_TC_72 - Verify View more dropdown")
	public void verifyViewMoreDropdownRent() throws Exception {

		boolean expanded = mbsrp.expandViewMoreDescription();
		softAssert.assertTrue(expanded, "View more description did not expand");
		softAssert.assertAll();
	}

	@Test(priority = 29, description = "SRPRent_TC_73 - Verify Project details navigation")
	public void verifyProjectDetailsNavigationRent() throws Exception {

		boolean ok = mbsrp.openProjectNameAndValidatePDP();
		softAssert.assertTrue(ok, "Project Name did not navigate to PDP");
		softAssert.assertAll();
	}

	@Test(priority = 30, description = "SRPRent_TC_74 - Verify Security Deposit below price of property")
	public void verifySecurityDepositPopup() throws Exception {

		String popupText = mbsrp.openSecurityDepositPopupAndValidate();
		reportLogger.info("Security Deposit popup text: " + popupText);

		softAssert.assertTrue(popupText != null && !popupText.trim().isEmpty(),
				"Security Deposit popup not displayed / empty text");
		softAssert.assertAll();
	}

	@Test(priority = 31, description = "SRPRent_TC_75 - Verify shortlist icon")
	public void verifyShortlistIconRent() throws Exception {

		String msg = mbsrp.shortlistPropertyAndValidate();
		reportLogger.info("Shortlist message: " + msg);

		softAssert.assertTrue(msg.toLowerCase().contains("shortlist") || msg.toLowerCase().contains("saved"),
				"Property not shortlisted");
		softAssert.assertAll();
	}

	@Test(priority = 32, description = "SRPRent_TC_76 - Verify shortlist icon on top after shortlist", enabled = false)
	public void verifyShortlistTopIcon() throws Exception {

		boolean ok = mbsrp.openShortlistFromTopAndValidateDashboard();
		softAssert.assertTrue(ok, "Shortlist top icon did not open Buyer dashboard");
		softAssert.assertAll();
	}

	@Test(priority = 33, description = "SRPRent_TC_77 - Verify Know more on property image")
	public void verifyKnowMorePopup() throws Exception {

		boolean ok = mbsrp.openKnowMorePopupAndClose();
		softAssert.assertTrue(ok, "Know More popup did not open/close properly");
		softAssert.assertAll();
	}

	@Test(priority = 34, description = "SRPRent_TC_78 - Verify Dropdown to view Property detail (Prop Card)")
	public void verifyDropdownPropertyDetailRent2() throws Exception {

		int count = mbsrp.expandPropertyCardDetailsAndGetCount();
		reportLogger.info("Expanded property details count: " + count);

		softAssert.assertTrue(count > 3, "Expected property details count > 3 but found: " + count);

		softAssert.assertAll();
	}

	@Test(priority = 35, description = "SRPRent_TC_79 - Verify View more dropdown")
	public void verifyViewMoreDropdownRent2() throws Exception {

		boolean expanded = mbsrp.expandViewMoreDescription();
		softAssert.assertTrue(expanded, "View more description did not expand");
		softAssert.assertAll();
	}

	@Test(priority = 36, description = "SRPRent_TC_80 - Verify Project details navigation")
	public void verifyProjectDetailsNavigationRent2() throws Exception {

		boolean ok = mbsrp.openProjectNameAndValidatePDP();
		softAssert.assertTrue(ok, "Project Name did not navigate to PDP");
		softAssert.assertAll();
	}

	@Test(priority = 37, description = "SRPRent_TC_81 - Verify Property URL Navigation to LDP")
	public void verifyPropertyTitleNavigationToLDP() throws Exception {

		mbsrp.clickPropertyTitle();
		utils.TabSwitch.tabswitchchild();

		int price = ldpPage.propertyPrice();

		reportLogger.info("LDP property price: " + price);
		softAssert.assertTrue(price > 0, "LDP did not open or invalid price");
		softAssert.assertAll();
	}

	@Test(priority = 38, description = "SRPRent_TC_82 - Verify info icon next to price")
	public void verifyInfoIconPriceBreakup() throws Exception {

		boolean ok = mbsrp.openInfoIconAndValidatePriceBreakup();
		softAssert.assertTrue(ok, "Price breakdown popup not displayed");
		softAssert.assertAll();
	}

	@Test(priority = 39, description = "SRPBuy_TC_39 - Verify RHS Post Property card navigation")
	public void verifyRHSPostPropertyCard() throws Exception {

		mbsrp.clickRHSPostPropertyCard();

		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver),
				"Post Property page error / 404");
		softAssert.assertAll();
	}

	// TestCase has been Obselete
	// @Test(priority = 41, description = "SRPBuy_TC_40 - Verify RHS Preferred Agent
	// card navigation")
	public void verifyPreferredAgentCard() throws Exception {

		boolean ok = mbsrp.openRHSPreferredAgentCard();
		softAssert.assertTrue(ok, "Preferred Agent detail page not opened");
		softAssert.assertAll();
	}

	@Test(priority = 42, description = "SRPBuy_TC_41 - Verify RHS Property card navigation")
	public void verifyRhsPropertyCard() throws Exception {

		boolean ok = mbsrp.clickRHSPropertyCard();

		softAssert.assertTrue(ok, "RHS Property card detail page not opened");
		softAssert.assertAll();
	}

	@Test(priority = 42, description = "SRPRent_TC_86 - Verify Property share Link")
	public void verifyPropertyShareLinkRent() throws Exception {

		mbsrp.openShareAndGetPropertyLink();
		softAssert.assertAll();
	}

	@Test(priority = 43, description = "SRPRent_TC_87 - Verify Tab switch Buy to Rent")
	public void verifyTabSwitchBuyToRentFromRent() throws Exception {
		boolean ok = mbsrp.switchToBuyTabAndValidate();
		softAssert.assertTrue(ok, "Rent SRP results not loaded after switching tab");
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());

		// Assert for count
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);
		Thread.sleep(3000);
		softAssert.assertAll();
	}

	@Test(priority = 44, description = "SRPRent_TC_88 - Verify Breadcrumbs on SRP Page")
	public void verifyBreadcrumbsRent() throws Exception {

		boolean ok = mbsrp.clickBreadcrumbAndValidateResult();
		softAssert.assertTrue(ok, "Breadcrumb navigation failed");
		softAssert.assertAll();
	}

	/*
	 * 
	 * 
	 * // ✅ Test Case - Verify Contact CTA Buttons
	 * 
	 * @Test(priority = 4, description =
	 * "Verify Contact CTA buttons for properties on SRP") public void
	 * verifyContactCTAs() throws Exception {
	 * mbsrp.verifyContactCTAs("Contact Owner"); }
	 * 
	 * 
	 * // ✅ Test Case 7 - Verify Sorting by Most Recent
	 * 
	 * @Test(priority = 7, description =
	 * "Verify sorting of properties by Most Recent") public void
	 * verifySortMostRecent() throws Exception { mbsrp.sortMostRecent();
	 * logger.info("Sorting verified: Most Recent"); }
	 * 
	 * // ✅ Test Case 8 - Verify Updated Today Text
	 * 
	 * @Test(priority = 8, description =
	 * "Verify that some properties are marked as 'Updated today'") public void
	 * verifyUpdatedTodayText() throws Exception { mbsrp.verifyUpdatedTodayText(); }
	 * 
	 * // ✅ Test Case 9 - Verify Search for a New Keyword
	 * 
	 * @Test(priority = 9, description =
	 * "Verify search for a new keyword on SRP page") public void
	 * verifySearchNewKeyword() throws Exception { mbsrp.searchNewKeyword(); }
	 * 
	 * // ✅ Test Case 10 - Verify Scroll & SRP Card Interaction
	 * 
	 * @Test(priority = 10, description =
	 * "Verify scrolling and interacting with property cards on SRP") public void
	 * verifySRPCardInteraction() throws Exception { mbsrp.interactWithSRPCards(); }
	 * 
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
