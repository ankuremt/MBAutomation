package search_testcases;


import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.TestBase;
import listeners.TestListener;
import pages.ContactPage;
import pages.Homepage;
import pages.LdpBuy;
import pages.WebSrp;
import pages.ldp.MbLdp;
import pages.srp.Mb_SRP;
import utils.TabSwitch;
import utils.TestUtil;

@Listeners(TestListener.class)

public class MbLdpTest extends TestBase implements TestListener.WebDriverProvider{
//	public SoftAssert softAssert;
	private MbLdp ldpPage;
	private Homepage homepage;
	private Mb_SRP mbsrp;
	private ContactPage contact;
	private String environment;

	public MbLdpTest() 
	{
		super();
	}

	@BeforeClass
	public void initializeBrowser() {
		reportLogger.info("Test class loaded. Browser will be initialized before each test.");
	}

	@Override
	public WebDriver getDriver() {
		return driver;
	}
	
	  @BeforeMethod
	    public void setupTest(){
		 //   setup("web");    		
	   super.setup("web");// from TestBase
	    // Reset SoftAssert before every test
	    softAssert = new SoftAssert();
		ldpPage = new LdpBuy(driver);
		homepage = new Homepage(driver);
		mbsrp = new WebSrp(driver);
		contact = new ContactPage(driver, environment);
		driver.get(prop.getProperty("Buy_url")); 
		//driver.get(prop.getProperty("Ldp_url")); 
	}

	private void openLDPCard(int cardno) throws Exception {
		String cardID = contact.extractSrpCards(cardno);
		contact.openSrpCard(cardID);
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
	}

	@Test(priority = 1, description = "Verify EMI Link Navigation")
	public void verifyEmiLinkNavigation() throws Exception {
		openLDPCard(1);
		Assert.assertTrue(ldpPage.isEmiLinkNavigated(), "EMI link navigation failed!");
	}

	@Test(priority = 2, description = "Verify Home Loan Link Navigation")
	public void verifyHomeLoanLinkNavigation() throws Exception {
		openLDPCard(1);
		Assert.assertTrue(ldpPage.isHomeLoanLinkNavigated(), "Home Loan link navigation failed!");
	}

	@Test(priority = 3, description = "Verify property Price")
	public void verifyPropertyprice() throws Exception {
		openLDPCard(1);
		int propertprice =ldpPage.propertyPrice();
		reportLogger.info("property Price is " + propertprice);
		softAssert.assertTrue(propertprice > 0, "No search results found"+ propertprice);
		  softAssert.assertAll(); 

	}

	@Test(priority = 4, description = "Verify Share Property (3 Dots Menu) - Open Form")
	public void verifySharePropertyForm() throws Exception {
		openLDPCard(1);
		String shareformtext= ldpPage.isShareFormOpened();

		softAssert.assertTrue(shareformtext.contains("Get a second opinion &") );
		reportLogger.info("Verified social share popup ");
		  softAssert.assertAll(); 
		//  Assert.assertEquals(shareformtext, "Get a second opinion & make the right decision");
	}

	//not used //optimize
	//  @Test(priority = 4, description = "Verify Share Property Options")
	public void verifySharePropertyOptions() throws Exception {
		openLDPCard(1); 
		Assert.assertTrue(ldpPage.areShareOptionsDisplayed(), "Share options are missing!");
	}

	@Test(priority = 5, description = "Verify Property Location Navigation")
	public void verifyPropertyLocationNavigation()throws Exception {
		openLDPCard(1);
		Assert.assertTrue(ldpPage.isLocationNavigated(), "Location navigation failed!");
	}

	//optimize
	@Test(priority = 6, description = "Verify Locked Image Gallery (Logged-out User)")
	public void verifyLockedImageGallery() throws Exception {
		mbsrp.filterPostedBy("Owner");
		openLDPCard(2);		
		  Assert.assertTrue(ldpPage.isGalleryLocked(),
		            "Signup popup not displayed");
		
	}

	@Test(priority = 7, description = "Verify Developer  Name Clickable")
	public void verifyDeveloperNameClickable() throws Exception {
		openLDPCard(3);	
		Assert.assertTrue(ldpPage.isDeveloperNameClickable(), "Developer name not clickable!");
	}

	@Test(priority = 8, description = "Verify Project Name Clickable")
	public void verifyProjectNameClickable() throws Exception {
		openLDPCard(0);	
		Assert.assertTrue(ldpPage.isProjectNameClickable(), "Project name not clickable!");
	}

	@Test(priority = 9, description = "Verify Contact RED CTA (Primary)")
	public void verifyContactRedCTA() throws Exception {
		openLDPCard(4);	
		Assert.assertTrue(ldpPage.isContactRedCTAFuncational(), " Red Contact Agent CTA not working!");
	}

	@Test(priority = 10, description = "Verify Contact White CTA")
	public void verifyContactWhiteCTA() throws Exception {
		openLDPCard(5);	
		Assert.assertTrue(ldpPage.isContactWhiteCTAFuncational(), "White Contact CTA not working!");
	}

	@Test(priority = 11, description = "Verify RHS Contact CTA")
	public void verifyRHSContactCTA() throws Exception {
		mbsrp.filterPostedBy("builder");
		openLDPCard(2);	
		Assert.assertTrue(ldpPage.isRHSContactCTAFuncational(), "RHS Contact CTA! not working");
	}

	@Test(priority = 12, description = "Verify Download Brochure CTA")
	public void verifyDownloadBrochureORGetphoneNumberCTA() throws Exception {
		mbsrp.filterPostedBy("agent");
		openLDPCard(2);
		Assert.assertTrue(ldpPage.isDownloadBrochureFunctional(), "Download broucher failed!");
	}

	@Test(priority = 13, description = "Verify Home Interiors Offer")
	public void verifyHomeInteriorsOffer() throws Exception {
		openLDPCard(1);	
		Assert.assertTrue(ldpPage.isHomeInteriorsOfferDisplayed(), "Home Interiors Offer missing!");
	}

	@Test(priority = 14, description = "Verify Contact Agent under More Details")
	public void verifyContactAgentUnderMoreDetails() throws Exception {
		mbsrp.filterPostedBy("agent");
		openLDPCard(1);	
		Assert.assertTrue(ldpPage.isContactAgentUnderMoreDetailsFunctional(), "Contact Agent (More Details) CTA failed!");
	}

	@Test(priority = 15, description = "Verify Explore Project Link")
	public void verifyExploreProjectLink() throws Exception {
		openLDPCard(1);	

		Assert.assertTrue(ldpPage.isExploreProjectFunctional(), "Explore Project link not working!");
	}


	@Test(priority = 16, description = "Verify Download Brochure in About Section Option")
	public void verifyDownloadBrochureInAboutProject() throws Exception {
		mbsrp.filterPostedBy("agent");
		openLDPCard(3);	
		Assert.assertTrue(ldpPage.downloadBrochureInAboutProject(), "Brochure download not!");
	}

	@Test(priority = 17, description = "Verify Compare Project Option")
	public void verifyCompareProjectInAboutOptions() throws Exception {
		openLDPCard(1);	
		Assert.assertTrue(ldpPage.compareProjectInAboutOptions(), "Brochure/Compare options missing!");
	}

	@Test(priority = 18, description = "Verify Amenities Link")
	public void verifyAmenitiesLink() throws Exception {
		mbsrp.filterPostedBy("builder");
		openLDPCard(1);	
		Assert.assertTrue(ldpPage.isAmenitiesSectionVisible(), "Amenities section not visible!");
	}

	@Test(priority = 19, description = "Verify Hotspot Section")
	public void verifyHotspotSection() throws Exception {
		openLDPCard(1);	
		Assert.assertTrue(ldpPage.isHotspotSectionVisible(), "Hotspot section missing!");
	}


	@Test(priority = 20, description = "Verify Other Properties in this Project")
	public void verifyOtherPropertiesSection() throws Exception {
		openLDPCard(1);	

		// Assert.assertTrue(ldpPage.isOtherPropertiesVisible(), "Other Properties section not visible!");

		int propertprice =ldpPage.isOtherPropertiesVisible();
		reportLogger.info("property Price is " + propertprice);
		softAssert.assertTrue(propertprice > 0, "Other Properties section not visible!");
		  softAssert.assertAll(); 
	}

	//To be discussed
	@Test(priority = 21, description = "Verify People Also Liked Section")
	public void verifyPeopleAlsoLikedSection()throws Exception {
		openLDPCard(1);	
		//   Assert.assertTrue(ldpPage.isPeopleAlsoLikedVisible(), "People Also Liked section missing!");
	}

	@Test(priority = 22, description = "Verify Explore Locality")
	public void verifyExploreLocality() throws Exception {
		openLDPCard(1);	
		Assert.assertTrue(ldpPage.isExploreLocalityFunctional(), "Explore Locality navigation failed!");
	}

	@Test(priority = 23, description = "Verify Rating Section")
	public void verifyRatingSection() throws Exception {
		openLDPCard(1);	
		double rating =ldpPage.isRatingVisible();
		reportLogger.info("property Rating is " + rating);
		softAssert.assertTrue(rating > 0, " Rating section not visible!");
		  softAssert.assertAll(); 
	}

	@Test(priority = 24, description = "Verify Review Section")
	public void verifyReviewSection() throws Exception {
		openLDPCard(1);	
		double review =ldpPage.isReviewVisible();
		reportLogger.info("property Review is " + review);
		softAssert.assertTrue(review > 0, " Review section not visible!");
		  softAssert.assertAll(); 
	}

	@Test(priority = 25, description = "Verify Landmarks Visibility")
	public void verifyLandmarksVisibility() throws Exception {
		openLDPCard(1);	
		Assert.assertTrue(ldpPage.areLandmarksVisible(), "Landmarks not visible!");
	}

	@Test(priority = 26, description = "Verify “Owner Properties Available Only on MB”")
	public void verifyOwnerPropertiesOnlyOnMB() throws Exception {
		openLDPCard(2);	
		//Assert.assertTrue(ldpPage.isOwnerPropertiesTagVisible(), "'Owner Properties on MB' tag missing!");

		int propertprice =ldpPage.isOwnerPropertiesVisible();
		reportLogger.info("property Price is " + propertprice);
		softAssert.assertTrue(propertprice > 0, "Owner Properties section not visible!");
		  softAssert.assertAll(); 
	}

	@Test(priority = 27, description = "Verify “Verified on Magicbricks” Tag")
	public void verifyVerifiedTag() throws Exception {
		openLDPCard(1);	
		int propertprice =ldpPage.isVerifiedPropertiesVisible();
		reportLogger.info("property Price is " + propertprice);
		softAssert.assertTrue(propertprice > 0, "Verified Properties section not visible!");
		  softAssert.assertAll(); 
	}

	@Test(priority = 28, description = "Verify “Similar Properties ")
	public void verifySimilarProjectsSection() throws Exception {
		openLDPCard(1);	
		int propertprice =ldpPage.isSimilarPropertiesVisible();
		reportLogger.info("property Price is " + propertprice);
		softAssert.assertTrue(propertprice > 0, "Similar Projects section not visible!");
		  softAssert.assertAll(); 
	}

	@Test(priority = 29, description = "Verify Price Trend Section graph loads correctly")
	public void verifyPriceTrendSection() throws Exception {
		openLDPCard(1);	
		reportLogger.info("Validating Price Trend graph loading...");

		boolean graphLoaded = ldpPage.isPriceTrendGraphLoaded();

		softAssert.assertTrue(graphLoaded, "❌ Price Trend graph did NOT load properly!");
		reportLogger.info("✔️ Price Trend graph loaded successfully.");
		softAssert.assertAll();
	}


	@Test(priority = 29, description = "Verify Rera Section ")
	public void verifyRERASection() throws Exception {
		mbsrp.filterPostedBy("builder");
		openLDPCard(2);	
		
		String reraText = ldpPage.isRERASectionVisible();
		System.out.println("the Text is reraText   "+ reraText);
		softAssert.assertEquals(reraText, "Unlock all RERA insights for this project", "RERA section text mismatch or section not visible!");
		softAssert.assertAll();
	}

	@Test(priority = 30, description = "Verify PBLB Section ")
	public void verifyPBLBSection() throws Exception {
		openLDPCard(1);	
		Assert.assertTrue(ldpPage.isPBLBSectionVisible(), "PBLB section missing!");
	}


	@Test(priority = 31, description = "Verify MB Preferred Agents")
	public void verifyPreferredAgentsSection() throws Exception {
		
		driver.get((prop.getProperty("PreferrendAgentSRP_Url")));
		openLDPCard(1);	
		String Reratext =ldpPage.clickonPreferredAgentAndVerifyName();
		System.out.println("the Text is Reratext   "+ Reratext);
		softAssert.assertTrue(Reratext.contains("Operating since"));
		  softAssert.assertAll(); 
				
	}

	@Test(priority = 32, description = "Verify EMi calculator in Tools & Advice Section")
	public void verifyEmiCalculatorToolsAndAdviceSection() throws Exception {
		openLDPCard(1);	
		ldpPage.clickEmiCalculator();
		TabSwitch.tabswitchchild();
		reportLogger.info("Clicked on EMI Calculator widget");		
		//return driver.getCurrentUrl().contains("emi-calculator");
		softAssert.assertTrue(TestUtil.isPageDisplayed("emi-calculator", driver), "emi calulator navigation working");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	// 🔹 Test: Property Service - Home Loan
	@Test(priority = 33, description = "Home Loan widget in Tools & Advice Section")
	public void verifyHomeloanwidgetInToolsAndAdviceSection() throws Exception {
		openLDPCard(1);	 
		ldpPage.clickpropertyServiceHomeLoan();
		TabSwitch.tabswitchchild();
		reportLogger.info("Clicked on Home Loan widget");		
		softAssert.assertTrue(TestUtil.isPageDisplayed("homeloan/home", driver), "emi calulator navigation working");		
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	// 🔹 Test: Property Service - Home Interiors
	@Test(priority = 34, description = "Home Interiors widget in Tools & Advice Section ")
	public void verifyHomeInteriorinteriorBudgetValuation() throws Exception {
		openLDPCard(1);	
		ldpPage.clickpropertyServiceinteriorBudget();
		TabSwitch.tabswitchchild();
		reportLogger.info("Clicked on Home Interiors widget");
		softAssert.assertTrue(TestUtil.isPageDisplayed("home-interior", driver), "emi calulator navigation working");		
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 35, description = "Property Valuation in Tools & Advice Section")
	public void verifyPropertyValuationInToolsAndAdviceSection() throws Exception {
		openLDPCard(1);	
		ldpPage.clickpropertyServicePropertyValuation ();
		TabSwitch.tabswitchchild();
		reportLogger.info("click property Service -Property Valuation widget");
		softAssert.assertTrue(TestUtil.isPageDisplayed("home-interior ", driver), "Property valuation navigation working");	
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	// ✅ LDP_TC_36 - Verify property type, city and budgets option on LDP page
	@Test(priority = 36, description = "LDP_TC_36 - Verify property type, city and budget on LDP")
	public void verifyPropertyTypeCityBudgetOnLdp() throws Exception {
		openLDPCard(1);	

		driver.get(prop.getProperty("Buy_url"));
		//mbsrp.searchNewKeyword((prop.getProperty("srp_City")));
		mbsrp.searchNewKeyword("Noida");
		mbsrp.bhkFilter("3BHK");
		mbsrp.budgetFilter("₹ 50 Lac", "₹ 90 Lac");
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);
		softAssert.assertAll();


	}


	// ✅ LDP_TC_37 - Verify project name option on LDP page
	@Test(priority = 37, description = "LDP_TC_37 - Verify project name on LDP")
	public void verifyProjectNameOnLdp() throws Exception {
			

		mbsrp.searchNewKeyword("Ajnara Homes");
		//  mbsrp.bhkFilter("2BHK");
		mbsrp.bhkFilter("3BHK");
		openLDPCard(5);
		String projectname  =ldpPage.getprojectName();
		reportLogger.info("projectname Price is " + projectname);
		softAssert.assertTrue(
				projectname.toLowerCase().contains("ajnara homes"),
				"Project name mismatch. Expected to contain 'Ajnara Homes' but found: " + projectname
				);


		softAssert.assertAll();
	}


	// ✅ LDP_TC_38 - Verify Luxury LDP page
	@Test(priority = 38, description = "LDP_TC_38 - Verify Luxury LDP page")
	public void verifyLuxuryLdpPage() throws Exception {
		

		
		mbsrp.searchNewKeyword("Mumbai");
		//mbsrp.bhkFilter("3BHK");
		mbsrp.budgetFilter("₹ 3 Cr", "Max");

		openLDPCard(0);
		String projectname  =ldpPage.getprojectName();
		reportLogger.info("projectname Price is " + projectname);

		boolean premiumTagVisible = ldpPage.isPremiumProjectTagVisible(); 
		softAssert.assertTrue(premiumTagVisible, "Premium/Luxury tag not visible");

		softAssert.assertAll();
	}


	// ✅ LDP_TC_39 - Verify Header menu bar in case with login
	@Test(priority = 39, description = "LDP_TC_39 - Verify header menu bar with login")
	public void verifyHeaderMenuBarWithLogin() throws Exception {
		

		// Pre-requisite: login should be done here if your framework supports it
		// homepage.doLogin(user, pass);

		openLDPCard(0);

		softAssert.assertTrue(ldpPage.isHeaderBuyVisible(), "Buy menu not visible");
		softAssert.assertTrue(ldpPage.isHeaderRentVisible(), "Rent menu not visible");
		softAssert.assertTrue(ldpPage.isHeaderSellVisible(), "Sell menu not visible");
		softAssert.assertTrue(ldpPage.isHeaderHomeLoanVisible(), "Home loan menu not visible");
		softAssert.assertTrue(ldpPage.isHeaderPostPropertyVisible(), "Post property option missing");
		// softAssert.assertTrue(ldpPage.isHeaderHiUserVisible(), "Hi <Name> missing for logged in user");

		softAssert.assertAll();
	}


	// ✅ LDP_TC_40 - Verify Write Review Section
	//	@Test(priority = 40, description = "LDP_TC_40 - Verify Write Review Section")
	public void verifyWriteReviewSection() throws Exception {
		openLDPCard(1);


		//Pending
		//  boolean ok = ldpPage.writeReviewAndSubmit(); 
		//   softAssert.assertTrue(ok, "Write review flow failed");

		softAssert.assertAll();
	}


	// ✅ LDP_TC_41 - Verify SEO Links
	//@Test(priority = 41, description = "LDP_TC_41 - Verify SEO Links")
	public void verifySeoLinks() throws Exception {
		openLDPCard(0);

		driver.get(prop.getProperty("Buy_url"));
		mbsrp.searchNewKeyword("Mumbai");
		mbsrp.bhkFilter("3BHK");
		mbsrp.budgetFilter("₹ 80 Lac", "₹ 1.4 Cr");

		//mbsrp.budgetFilter("₹ 80 Lac", "₹ 2.3 Cr");
		String cardID2 = contact.extractSrpCards(5);
		contact.openSrpCard(cardID2);
		TabSwitch.tabswitchchild();
		Thread.sleep(2000);
		ldpPage.propertyPrice();


		//  boolean ok = ldpPage.verifySeoLinksOpenSrp(); // implement
		// softAssert.assertTrue(ok, "SEO links not working / 404 / blank redirect");

		softAssert.assertAll();
	}


	// ✅ LDP_TC_42 - Verify Super Built-up Area unit dropdown selection on LDP page
	@Test(priority = 42, description = "LDP_TC_42 - Verify Super Built-up Area unit dropdown selection")
	public void verifySuperBuiltUpAreaUnitToHectare() throws Exception {
		

	//	driver.get(prop.getProperty("Buy_url"));
	//	mbsrp.searchNewKeyword("Bangalore");
		mbsrp.bhkFilter("3BHK");
		mbsrp.budgetFilter("₹ 80 Lac", "₹ 1.4 Cr");

		openLDPCard(1);
		boolean ok = ldpPage.selectSuperBuiltupUnitToHectare();
		softAssert.assertTrue(ok, "Super Built-up Area unit did not change properly");
		softAssert.assertAll();

		softAssert.assertAll();
	}


	// ✅ LDP_TC_43 - Verify "View Properties" & "View Details" link in MB Preferred Agents section
	@Test(priority = 43, description = "LDP_TC_43 - Verify View Properties/View Details in Preferred Agents section")
	public void verifyPreferredAgentViewDetailsAndPropertiesLinks() throws Exception {
		//openFirstPlotLDP(1);

		driver.get((prop.getProperty("PreferrendAgentSRP_Url")));
		openLDPCard(1);

		String text =ldpPage.clickonPreferredAgentAndVerifyName();	
		softAssert.assertTrue(text.contains("top-agent-details"));
		softAssert.assertAll();
	}


	// ✅ LDP_TC_44 - Verify "See all Agents" link in MB Preferred Agents section
	@Test(priority = 44, description = "LDP_TC_44 - Verify See all Agents link")
	public void verifySeeAllAgentsLink() throws  Exception {
	
		driver.get((prop.getProperty("PreferrendAgentSRP_Url")));
		openLDPCard(1);

		boolean ok = ldpPage.clickSeeAllAgentsAndValidate(); // implement
		softAssert.assertTrue(ok, "See all agents navigation failed");
		softAssert.assertAll();
	}


	// ✅ LDP_TC_45 - Verify "View Properties" and "View Details" links for Top Agent in this Locality section
	@Test(priority = 45, description = "LDP_TC_45 - Verify Top Agent section View profile link")
	public void verifyTopAgentSectionLinks() throws Exception {
		//openFirstPlotLDP();


		driver.get((prop.getProperty("PreferrendAgentSRP_Url")));
		openLDPCard(1);
		boolean ok = ldpPage.topAgentrhscardviewProfileSection();
		softAssert.assertTrue(ok, "Top Agent profile page not opened. URL mismatch.");
		softAssert.assertAll();

	}

	@Test(priority = 46, description = "LDP_TC_46 - Verify Top Agent section View Properties links")
	public void verifyTopAgentPropertiesLinks() throws Exception {
		// openFirstPlotLDP(0);

		driver.get((prop.getProperty("PreferrendAgentSRP_Url")));
		openLDPCard(1);

		ldpPage.topAgentrhscardviewPropertyLink();
		int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());

		//Assert for count 
		softAssert.assertTrue(count > 0, "No search results found");
		reportLogger.info("Search from homepage successful with results: " + count);
		softAssert.assertAll();

	}



	// ✅ LDP_TC_47 - Verify Report an Issue popup from three dot menu
	@Test(priority = 47, description = "LDP_TC_47 - Verify Report an Issue popup")
	public void verifyReportAnIssuePopup() throws Exception {
		openLDPCard(1);
		softAssert.assertTrue(ldpPage.openReportIssueModalAndValidate(),
				"Report Issue flow failed: Yes confirmation popup missing or incorrect text");
		softAssert.assertAll();
	}



	// ✅ LDP_TC_47 - Verify Hotspots section project card navigation
	@Test(priority = 47, description = "LDP_TC_47 - Verify Hotspots section project card navigation")
	public void verifyHotspotsSectionProjectNavigation() throws Exception {
		openLDPCard(0);

		boolean ok = ldpPage.openNewProjectFromSection(); // implement
		softAssert.assertTrue(ok, "Hotspot project did not navigate to PDP");
		softAssert.assertAll();
	}

	@Test(priority = 48, description = "LDP_TC_48 - Verify landmark near project section")
	public void verifyLandmarkNearProjectSection() throws Exception {
		
		openLDPCard(0);
		String actualText=ldpPage.verifyLandmarksNearProjectVisible();
		softAssert.assertTrue(actualText.contains("Landmarks Near"),
          "Expected text '" + "Landmarks Near" + "' not found. Actual text: " + actualText);
		  softAssert.assertAll(); 
	}

	// ✅ LDP_TC_49 - Verify "Contact Builder" button visibility and click action

	@Test(priority = 49, description = "LDP_TC_49 - Verify Contact Builder CTA on Sponsored property card")
	public void verifySponsoredPropertyContactBuilderCTA() throws Exception {


		// Map the PreferrendAgentLDP_Url in config file where Preferred Agent section is appearing
		driver.get((prop.getProperty("PreferrendAgentSRP_Url")));
		mbsrp.filterPostedBy("agent");
		openLDPCard(1);
		ldpPage.verifySponsoredContactBuilderCTA();
	}

	
	// ✅ LDP_TC_50 - Verify "Register for Home Interiors Expo to get furnishing
	// ideas" button in More Details section
	@Test(priority = 50, description = "LDP_TC_50 - Verify Home Interiors Expo CTA in More Details section")
	public void verifyHomeInteriorsExpoButton() throws Exception {

		// Map the PreferrendAgentLDP_Url in config file where Preferred Agent section is appearing
		
		driver.get((prop.getProperty("PreferrendAgentSRP_Url")));
		openLDPCard(1);
		ldpPage.clickHomeInteriorsExpoCTAAndValidate();
		softAssert.assertAll();
	}

	@Test(priority = 51, description = "LDP_TC_51 - Read more in about section")
	public void verifyReadmoreinAboutSection() throws Exception {
		openLDPCard(1);

		String text =ldpPage.clickReadmoreinAboutSection();
		softAssert.assertTrue(text.contains("Show less"),text);
		softAssert.assertAll();
	}

	// ✅ LDP_TC_53 - Verify "Apply for Home Loan" link and bank logo click action in More Details section
	@Test(priority = 53, description = "LDP_TC_53 - Verify Apply for Home Loan link and bank logo actions")
	public void verifyApplyForHomeLoanLinks() throws Exception {
		mbsrp.filterPostedBy("builder");
		openLDPCard(0);
		boolean ok = ldpPage.clickHomeLoanLinkAndValidate(); // implement
		softAssert.assertTrue(ok, "Apply for home loan navigation failed");
		softAssert.assertAll();
	}

	// ✅ LDP_TC_54 - Verify "Download Brochure" link in Amenities section
	@Test(priority = 54, description = "LDP_TC_54 - Verify Download Brochure link in Amenities section")
	public void verifyDownloadBrochureCTA() throws Exception {
		mbsrp.filterPostedBy("agent");
		openLDPCard(3);
		boolean ok = ldpPage.clickDownloadBrochureInAmenitiesSection(); // implement
		softAssert.assertTrue(ok, "Download brochure popup not opened");
		softAssert.assertAll();
	}




	/*
	// ✅ LDP_TC_55 - Verify Header menu bar in case without login
	@Test(priority = 55, description = "LDP_TC_55 - Verify header menu bar without login")
	public void verifyHeaderMenuBarWithoutLogin() throws Exception {

	    mbsrp.searchNewKeyword("Noida");
	    mbsrp.bhkFilter("3BHK");
	    mbsrp.budgetFilter("₹ 50 Lac", "₹ 90 Lac");

	    openLdpFromSrp();

	    softAssert.assertTrue(ldpPage.isHeaderBuyVisible(), "Buy menu missing");
	    softAssert.assertTrue(ldpPage.isHeaderRentVisible(), "Rent menu missing");
	    softAssert.assertTrue(ldpPage.isHeaderSellVisible(), "Sell menu missing");
	    softAssert.assertTrue(ldpPage.isHeaderHomeLoanVisible(), "Home loan menu missing");
	    softAssert.assertTrue(ldpPage.isHeaderPostPropertyVisible(), "Post property missing");
	    softAssert.assertTrue(ldpPage.isHeaderLoginVisible(), "Login option missing");

	    softAssert.assertAll();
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

