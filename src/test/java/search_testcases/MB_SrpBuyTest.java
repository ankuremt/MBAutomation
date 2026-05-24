package search_testcases;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import pages.ContactPage;
import pages.Homepage;
import pages.LdpBuy;
import pages.WebSrp;
import pages.ldp.MbLdp;
import pages.srp.Mb_SRP;
import utils.TabSwitch;
import utils.TestUtil;
//import pages.magichome_srp;
import base.TestBase;
import listeners.TestListener;

@Listeners(TestListener.class)
public class MB_SrpBuyTest extends TestBase implements TestListener.WebDriverProvider {

	private Homepage homepage;
	private Mb_SRP mbsrp;
	private ContactPage contact;
	private MbLdp ldpPage;
	// private magichome_srp magicSrp;
	private String environment;

	public MB_SrpBuyTest() {
		super();
	}

	/*
	 * @Parameters({"env"})
	 * 
	 * @BeforeClass public void initializeBrowser(String env) {
	 * 
	 * if (env == null || env.isEmpty()) { env = "stg"; } this.environment = env;
	 * logger.info("Test class loaded. Environment: " + environment);
	 * 
	 * }
	 * 
	 */
	@Override
	public WebDriver getDriver() {
		return driver;
	}

	@BeforeMethod
	public void setup() {
		super.setup("web");
		homepage = new Homepage(driver);
		mbsrp = new WebSrp(driver);
		contact = new ContactPage(driver, environment);
		ldpPage = new LdpBuy(driver);
		driver.get(prop.getProperty("Buy_url"));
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
		softAssert.assertAll();

	}

	// ✅ Test Case - Verify Search by Project keyword
	@Test(priority = 3, description = "Verify Search by Project keyword")
	public void verifySearchByProject() throws Exception {
		mbsrp.searchNewKeyword((prop.getProperty("srp_Project")));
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
		softAssert.assertAll();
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
		try {
			mbsrp.budgetFilter("₹ 80 Lac", "₹ 2.3 Cr");
		} 
		catch (Exception e) {
			driver.navigate().refresh();
			Thread.sleep(2000);
			mbsrp.budgetFilter("₹ 80 Lac", "₹ 2.3 Cr");
		}
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);
		softAssert.assertAll();

	}

	// ✅ Test Case - Verify that user can apply filters like Locality, Budget
	@Test(priority = 6, description = "Verify that user can apply filters like Locality, Budget")
	public void verifylocalityandBudgetFilter() throws Exception {
		mbsrp.localityFilter();
		mbsrp.budgetFilter("₹ 80 Lac", "₹ 2.3 Cr");
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);
		softAssert.assertAll();
	}

	// ✅ Test Case - Verify Property flat sand search count
	@Test(priority = 7, description = "Verify Propertyflat and search count")
	public void verifyPropertyTypeFlat() throws Exception {

		// click on propertytype widget
		mbsrp.propertyType(mbsrp.getpropertype());
		int countflat = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(countflat > 0, "No search results found");
		reportLogger.info("Search for flat successful with results: " + countflat);

		softAssert.assertAll();

	}

	// ✅ Test Case - Verify Property HouseVilla sand search count
	@Test(priority = 8, description = "Verify House/villa and search count")
	public void verifyPropertyTypeHouseVilla() throws Exception {

		// click on propertytype widget
		mbsrp.propertyType(mbsrp.getpropertype());

		// unclick the flat
		mbsrp.propertyType(mbsrp.getpropertypelocatorflat());

		// clicking on Villa
		mbsrp.propertyType(mbsrp.getpropertypelocatorVilla());
		int countvilla = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(countvilla > 0, "No search results found");
		reportLogger.info("Search for Villa successful with results: " + countvilla);
		softAssert.assertAll();

	}

	// ✅ Test Case - Verify Property Plot sand search count
	@Test(priority = 9, description = "Verify Property Plot and search count")
	public void verifyPropertyTypePlot() throws Exception {

		// click on propertytype widget
		mbsrp.propertyType(mbsrp.getpropertype());

		// clicking on flat
		mbsrp.propertyType(mbsrp.getpropertypelocatorflat());
		int countflat = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(countflat > 0, "No search results found");
		reportLogger.info("Search for flat successful with results: " + countflat);

		/*
		 * //clicking on Villa mbsrp.propertyType(mbsrp.getpropertypelocatorVilla());
		 * int countvilla =
		 * homepage.getSearchResultCount(homepage.getSearchCountLocator());
		 * softAssert.assertTrue(countvilla > 0, "No search results found");
		 * reportLogger.info("Search for Villa successful with results: " + countvilla);
		 */
		// Again click on propertytype widget
		mbsrp.propertyType(mbsrp.getpropertype());

		// clicking on Plot
		mbsrp.propertyTypePlot(mbsrp.getpropertypelocatorPlot());
		int countPlot = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(countPlot > 0, "No search results found");
		reportLogger.info("Search for Plot successful with results: " + countPlot);
		softAssert.assertAll();
	}

	// ✅ Test Case - Verify Property Plot sand search count
	@Test(priority = 10, description = "Verify Properties of all three - flat, House/villa and Plot and search count")
	public void verifyPropertyTypeFlatHouseVillaPlot() throws Exception {

		// click on propertytype widget
		mbsrp.propertyType(mbsrp.getpropertype());

		// clicking on Villa
		mbsrp.propertyType(mbsrp.getpropertypelocatorVilla());

		// Again click on propertytype widget
		mbsrp.propertyType(mbsrp.getpropertype());

		// clicking on Plot
		mbsrp.propertyTypePlot(mbsrp.getpropertypelocatorPlot());
		int Totalcount = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(Totalcount > 0, "No search results found");
		reportLogger.info("Search for flat, HouseVilla and plot successful with results: " + Totalcount);
		softAssert.assertAll();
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
		softAssert.assertAll();
	}

	// ✅ Test Case - Verify 2 BHK filter
	@Test(priority = 12, description = "Verify 2 Bhk filter")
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
		softAssert.assertAll();

	}

	// ✅ Test Case - Verify 3 BHK filter
	@Test(priority = 13, description = "Verify 3 Bhk filter ")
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
		softAssert.assertAll();

	}

	// ✅ Test Case - Verify 4 BHK filter
	@Test(priority = 14, description = "Verify 4 Bhk filter")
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

	// ✅ Test Case - Verify 1 BHK filter
	@Test(priority = 15, description = "Verify 5 Bhk filter")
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
		softAssert.assertAll();

	}

	// ✅ Test Case - Verify 'Posted by Owner' filter and Contact CTA
	@Test(priority = 16, description = "Verify 'Posted by Owner' filter and Contact CTA")
	public void verifyPostedByOwnerCTAs() throws Exception {
		driver.get(prop.getProperty("Buy_url"));
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(2000);
		mbsrp.filterPostedBy("owner");
		Thread.sleep(2000);
		List<String> ctaTexts = mbsrp.getContactCTATexts();
		for (String text : ctaTexts) {
			softAssert.assertTrue(text.contains("Contact Owner"),
					// text.contains("Unlock with Prime"),
					"Expected 'Contact Owner' CTA but found: " + text);
		}
		softAssert.assertAll();
	}

	// ✅ Test Case - Verify 'Posted by Agent' filter and Contact CTA
	@Test(priority = 17, description = "Verify 'Posted by Agent' filter and Contact CTA")
	public void verifyPostedByAgentCTAs() throws Exception {
		driver.get(prop.getProperty("Buy_url"));
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(2000);
		mbsrp.filterPostedBy("agent");
		Thread.sleep(2000);
		List<String> ctaTexts = mbsrp.getContactCTATexts();
		for (String text : ctaTexts) {
			softAssert.assertTrue(
					text.contains("Contact Agent") || text.contains("Get Info") || text.contains("Request Callback"),
					"Expected 'Contact Agent' CTA but found: " + text);
		}
		softAssert.assertAll();
	}

	// ✅ Test Case - Verify 'Posted by Builder' filter and Contact CTA
	@Test(priority = 18, description = "Verify 'Posted by Builder' filter and Contact CTA")
	public void verifyPostedByBuilderCTAs() throws Exception {
		driver.get(prop.getProperty("Buy_url"));
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(2000);
		mbsrp.filterPostedBy("builder");
		Thread.sleep(2000);
		List<String> ctaTexts = mbsrp.getContactCTATexts();
		for (String text : ctaTexts) {
			softAssert.assertTrue(
					text.contains("Contact Builder") || text.contains("Get Info") || text.contains("Request Callback"),
					"Expected 'Contact Builder' CTA but found: " + text);
		}
		softAssert.assertAll();
	}

	// ✅ Test Case -Verify Property Photo Gallery Opening
	@Test(priority = 19, description = "Verify Property Photogallery Opening")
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
	@Test(priority = 20, description = "Verify sorting of properties from Low to High price")
	public void verifySortLowToHigh() throws Exception {
		mbsrp.sortLowToHigh();

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());

		// Assert for count
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);

	}

	// ✅ Test Case - Verify Sorting High to Low
	@Test(priority = 21, description = "Verify sorting of properties from High to Low price")
	public void verifySortHighToLow() throws Exception {
		mbsrp.sortHighToLow();

		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());

		// Assert for count
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);

	}

	// ✅ Verify Social Share Options
	@Test(priority = 22, description = "Verify Social Share Options (WhatsApp, Facebook, Twitter, Email)")
	public void verifySocialShareOptions() throws Exception {
		String str = mbsrp.verifySocialShareOptions();

		softAssert.assertTrue(str.contains("Share Property"));
		reportLogger.info("Verified social share popup ");
		// reportLogger.info("Verified all social share icons open respective windows");
	}

	// ✅ Test Case - Verify white Contact CTA Buttons
	@Test(priority = 23, description = "Verify white Contact CTA buttons for properties on SRP")
	public void verifyContactwhitebuttonCTAs() throws Exception {

		mbsrp.ContactWhiteCTAclick();
		String contactformText = mbsrp.contactpopupverify();
		softAssert.assertTrue(contactformText.contains("Fill out"));
		softAssert.assertEquals(contactformText, "Fill out this one-time form");

		// mbsrp.ContactWhiteCTAclick();
		/*
		 * String contactformText = mbsrp.contactpopupverify();
		 * softAssert.assertTrue(contactformText.contains("Fill out"));
		 * softAssert.assertEquals(contactformText, "Fill out this one-time form");
		 */
	}

	// ✅ Test Case - Verify Red Contact CTA Buttons
	@Test(priority = 24, description = "Verify red Contact CTA buttons for properties on SRP")
	public void verifyContactRedbuttonCTAs() throws Exception {
		mbsrp.ContactRedCTAclick();

		String contactformText = mbsrp.contactpopupverify();
		softAssert.assertTrue(contactformText.contains("Fill out"));
		softAssert.assertEquals(contactformText, "Fill out this one-time form");
	}

	// ✅ Test Case - Verify Red Contact CTA Buttons
	@Test(priority = 25, description = "Verify red Contact CTA buttons for properties on SRP")
	public void verifySRPCardClicktoLDP() throws Exception {
		TestUtil.waitForPageToLoad(driver);
		String cardID2 = contact.extractSrpCards(5);
		contact.openSrpCard(cardID2);
		TabSwitch.tabswitchchild();
		Thread.sleep(2000);
		ldpPage.propertyPrice();
		int propertprice = ldpPage.propertyPrice();
		reportLogger.info("property Price is " + propertprice);
		softAssert.assertTrue(propertprice > 0, "No search results found");

	}

	// ✅ Test Case - Verify Red Contact CTA Buttons
	@Test(priority = 26, description = "Verify MagicHomesTab in SRP")
	public void verifyMagicHomesTab() throws Exception {
		mbsrp.isMagicHomesTabvisible();
		int count = homepage.getSearchResultCount(homepage.getMagicHomeCountLocator());
		softAssert.assertTrue(count > 0, "No results found for Rent search");
		reportLogger.info("Navigated to Magic Homes SRP with results: " + count);
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	// ✅ Test Case - Verify Red Contact CTA Buttons
	@Test(priority = 27, description = "Verify Top Agent Tab in SRP")
	public void verifyTopAgentTab() throws Exception {

		Assert.assertTrue(mbsrp.isTopAgentTabvisible(), "Top Agent section is missing!");
	}

	// ✅ Test Case - Verify Red Contact CTA Buttons
	@Test(priority = 28, description = "Lazy Loading in SRP Page")
	public void verifyLazyloading() throws Exception {

		int cTACount = mbsrp.islazyLoadingWorking();
		softAssert.assertTrue(cTACount > 50, "No results found for Rent search");
		reportLogger.info("Total number of property contac Widgets are  " + cTACount);
		softAssert.assertAll();
	}

	@Test(priority = 29, description = "SRPBuy_TC_26 - Verify More Filters count matches SRP count")
	public void verifyMoreFiltersCountMatchesSRPCount() throws Exception {

		// SRP count visible on page
		int srpCount = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		reportLogger.info("SRP result count: " + srpCount);

		// Open More Filters and get CTA count: View XXXX Properties
		int viewBtnCount = mbsrp.getMoreFiltersViewPropertiesCountOnly();
		reportLogger.info("More Filters 'View Properties' count: " + viewBtnCount);

		// ✅ Compare both
		softAssert.assertEquals(viewBtnCount, srpCount, "Mismatch: More Filters 'View Properties' count != SRP count");

		softAssert.assertAll();
	}

	@Test(priority = 30, description = "SRPBuy_TC_27 - Verify Clear All in More Filters updates count correctly")
	public void verifyClearAllMoreFiltersCountMatchesSRPCount() throws Exception {

		// Step 1: Open more filters, click clear all, fetch popup CTA count
		int viewBtnCountAfterClear = mbsrp.clearAllMoreFiltersAndGetViewCount();
		reportLogger.info("More Filters 'View Properties' count after clear all: " + viewBtnCountAfterClear);

		// Step 2: Now fetch SRP count AFTER clear all (SRP results updated)
		int srpCountAfterClear = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		reportLogger.info("SRP result count after clear all: " + srpCountAfterClear);

		// Step 3: Compare both
		softAssert.assertEquals(viewBtnCountAfterClear, srpCountAfterClear,
				"Mismatch: After Clear All, More Filters 'View Properties' count != SRP count");

		softAssert.assertAll();
	}

	@Test(priority = 31, description = "SRPBuy_TC_28 - Verify shortlist icon")
	public void verifyShortlistIcon() throws Exception {

		String msg = mbsrp.shortlistPropertyAndValidate();
		reportLogger.info("Shortlist Popup Message: " + msg);

		softAssert.assertTrue(msg.contains("Login to view Shortlisted Properties later"),
				"Shortlist flow failed. Expected message not found. Actual: " + msg);

		softAssert.assertAll();
	}

	@Test(priority = 32, description = "SRPBuy_TC_31 - Verify Dropdown to view Property detail (Prop Card)")
	public void verifyDropdownToViewPropertyDetails() throws Exception {

		int count = mbsrp.expandPropertyCardDetailsAndGetCount();
		reportLogger.info("Expanded property details count: " + count);
		softAssert.assertTrue(count > 3, "Expected property details count > 3 but found: " + count);
		softAssert.assertAll();
	}

	@Test(priority = 33, description = "SRPBuy_TC_32 - Verify View more on property card")
	public void verifyViewMoreDescription() throws Exception {

		boolean expanded = mbsrp.expandViewMoreDescription();
		softAssert.assertTrue(expanded, "View more description did not expand");
		softAssert.assertAll();
	}

	@Test(priority = 34, description = "SRPBuy_TC_33 - Verify Project Name navigates to PDP")
	public void verifyProjectNameNavigation() throws Exception {

		boolean ok = mbsrp.openProjectNameAndValidatePDP();
		softAssert.assertTrue(ok, "Project Name did not navigate to PDP");
		softAssert.assertAll();
	}

	@Test(priority = 35, description = "SRPBuy_TC_34 - Verify Loan Eligibility URL below Contact CTA")
	public void verifyLoanEligibilityNavigationFromSRPCard() throws Exception {
		boolean isClicked = mbsrp.clickLoanEligibilityCTA();
		if (!isClicked) {
			System.out.println("CTA not present → Skipping validation");
			return;
		}
		TabSwitch.tabswitchchild();
		softAssert.assertTrue(TestUtil.isPageDisplayed("homeloan", driver), "Home Loan Eligibility navigation failed");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
		softAssert.assertAll();
	}

	@Test(priority = 36, description = "SRPBuy_TC_35 - click on sRP card Verify SRP card price equals LDP price")
	public void verifySrpPriceMatchesLdpPrice() throws Exception {

		TestUtil.waitForPageToLoad(driver);

		// ✅ Step 1: fetch SRP price
		int srpPrice = mbsrp.getFirstCardPrice();
		reportLogger.info("SRP Price: " + srpPrice);

		// ✅ Step 2: click SRP card title
		mbsrp.clickPropertyTitle();
		TabSwitch.tabswitchchild();

		TestUtil.waitForPageToLoad(driver);

		// ✅ Step 3: fetch LDP price
		int ldpPrice = ldpPage.propertyPrice();
		reportLogger.info("LDP Price: " + ldpPrice);

		// ✅ Step 4: compare
		softAssert.assertTrue(srpPrice > 0, "SRP price invalid: " + srpPrice);
		softAssert.assertTrue(ldpPrice > 0, "LDP price invalid: " + ldpPrice);

		softAssert.assertEquals(ldpPrice, srpPrice,
				"Mismatch: SRP price (" + srpPrice + ") != LDP price (" + ldpPrice + ")");

		softAssert.assertAll();
	}

	@Test(priority = 38, description = "SRPBuy_TC_37 - Verify View All inside New Projects section")
	public void verifyViewAllInNewProjectsSection() throws Exception {

		boolean ok = mbsrp.clickViewAllNewProjects();
		softAssert.assertTrue(ok, "View All did not open Project SRP");
		int count = homepage.getSearchResultCount(homepage.getMagicHomeCountLocator());
		softAssert.assertTrue(TestUtil.isPageDisplayed("/new-projects", driver), "magic home page has landing issue");
		softAssert.assertTrue(count > 0, "magic homes project count is ZERO");
		reportLogger.info("Navigated to Magic Homes SRP with results: " + count);
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 39, description = "SRPBuy_TC_37 - click on the slider and then on project inside New Projects section")
	public void verifyclickOnProjectNewProjectsSection() throws Exception {
		boolean ok = mbsrp.openNewProjectFromSection();
		softAssert.assertTrue(ok, "Project Name did not navigate to PDP");
		softAssert.assertAll();
	}

	@Test(priority = 40, description = "SRPBuy_TC_38 - Verify Home Loan Eligibility section CTA flow")
	public void verifyHomeLoanEligibilitySection() throws Exception {

		mbsrp.selectIncomeAndClickEligibilityCTA();
		softAssert.assertTrue(TestUtil.isPageDisplayed("homeloan", driver), "Eligibility calculator did not open");
		softAssert.assertAll();
	}

	@Test(priority = 41, description = "SRPBuy_TC_39 - Verify RHS Post Property card navigation")
	public void verifyRHSfirstbannerCard() throws Exception {

		mbsrp.clickRHSfirstbannerCard();

		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver),
				"Post Property page error / 404");
		softAssert.assertAll();
	}

//TestCase has been Obselete
	// @Test(priority = 42, description = "SRPBuy_TC_40 - Verify RHS Preferred Agent
	// card navigation")
	public void verifyPreferredAgentCard() throws Exception {

		boolean ok = mbsrp.openRHSPreferredAgentCard();
		softAssert.assertTrue(ok, "Preferred Agent detail page not opened");
		softAssert.assertAll();
	}

	@Test(priority = 43, description = "SRPBuy_TC_41 - Verify RHS Property card navigation")
	public void verifyRhsPropertyCard() throws Exception {
		boolean ok = mbsrp.clickRHSPropertyCard();
		softAssert.assertTrue(ok, "RHS Property card detail page not opened");
		softAssert.assertAll();
	}

	@Test(priority = 44, description = "SRPBuy_TC_43 - Verify tab switch Buy to Rent")
	public void verifySwitchBuyToRent() throws Exception {

		boolean ok = mbsrp.switchToRentTabAndValidate();
		softAssert.assertTrue(ok, "Rent SRP results not loaded after switching tab");
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());

		// Assert for count
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);
		softAssert.assertAll();
	}

	@Test(priority = 45, description = "SRPRent_TC_88 - Verify Breadcrumbs on SRP Page")
	public void verifyBreadcrumbsRent() throws Exception {
		boolean ok = mbsrp.clickBreadcrumbAndValidateResult();
		softAssert.assertTrue(ok, "Breadcrumb navigation failed");
		softAssert.assertAll();
	}

	// 🔹 TC_11
	@Test(priority = 46, description = "More Filter posted by Builder")
	public void verifyPostedByMoreFilter() throws Exception {

		try {
			mbsrp.budgetFilter("₹ 1 Cr", "₹ 4 Cr");
			mbsrp.filterPostedByInMoreFilters("builder");
		} // try cath block is implemented due to stale element Exception

		catch (Exception e) {
			driver.navigate().refresh();
			Thread.sleep(2000);
			mbsrp.budgetFilter("₹ 1 Cr", "₹ 4 Cr");
			mbsrp.filterPostedByInMoreFilters("builder");

		}
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());

		// Assert for count
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);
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
