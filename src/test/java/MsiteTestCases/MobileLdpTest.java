package MsiteTestCases;


import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import MsitePages.MobileLdp;
import MsitePages.MobileSRP;
import MsitePages.MsiteHomepage;
import base.TestBase;
import pages.ldp.MbLdp;
import pages.srp.Mb_SRP;
import pages.ContactPage;
import pages.Homepage;
import pages.WebSrp;
import utils.TabSwitch;
import utils.TestUtil;
import utils.WaitUtils;

public class MobileLdpTest extends TestBase {

//private MobileLdp ldpPage;
private MbLdp ldpPage;
private Mb_SRP srp;
private ContactPage contact;
private Mb_SRP mbsrp;
private Homepage homepage;
private	MsiteHomepage	MsiteHomepage;

public MobileLdpTest() {
    super();
}

@BeforeMethod
@Parameters({"platform"})
public void setUp(@Optional("mobile") String platform) {

    setup(platform);
    softAssert = new SoftAssert();
    ldpPage = new MobileLdp(driver);
    mbsrp = new MobileSRP(driver);
    contact = new ContactPage(driver, null);
    homepage = new Homepage(driver);
    MsiteHomepage = new MsiteHomepage(driver);
    driver.get(prop.getProperty("Buy_url"));
    System.out.println("Platform received: " + platform);
}

private void openMobileLDP(int cardNo) throws Exception {
    String cardID = ldpPage.extractSrpCards(cardNo);
    System.out.println("the card number is  "+cardID);
    ldpPage.openSrpCard(cardID);
  //  TabSwitch.tabswitchchild();
  //  TestUtil.waitForPageToLoad(driver);
}



@Test(priority = 1, description = "Verify Get App Navigation", testName = "LDP_TC_01")
public void verifyGetAppNavigation() throws Exception {
  // openMobileLDP(1);
   
    driver.get("https://www.magicbricks.com/propertyDetails/4-BHK-3000-Sq-ft-Multistorey-Apartment-FOR-Sale-Hebbal-in-Bangalore&id=4d423833333437333331");
    softAssert.assertTrue(ldpPage.clickGetAppCTA());
    softAssert.assertAll();
}

@Test(priority = 2, description = "Verify Share Property Button", testName = "LDP_TC_02")
public void verifySharePropertyButton() throws Exception {
    openMobileLDP(1);
	String shareformtext= ldpPage.mobileisShareFormOpened();

	softAssert.assertTrue(shareformtext.contains("Get a second opinion &") );
	reportLogger.info("Verified social share popup ");
	softAssert.assertAll();
   // Assert.assertTrue(ldpPage.isShareFormOpened().contains("Get a second opinion"));
}

@Test(priority = 3, description = "Verify Search Property Button", testName = "LDP_TC_03")
public void verifySearchNavigation() throws Exception {
    openMobileLDP(1);
    softAssert.assertTrue(ldpPage.clickSearchIcon());
    softAssert.assertAll();
    //need to add search navigation
}

@Test(priority = 4, description = "Verify Back Button", testName = "LDP_TC_04")
public void verifyBackNavigation() throws Exception {
    openMobileLDP(1);
    softAssert.assertTrue(ldpPage.clickBackButton());
    softAssert.assertAll();
    //need to add the validation for the search page totalcount 
}

@Test(priority = 5, description = "Verify Locked Image Gallery", testName = "LDP_TC_05")
public void verifyLockedGallery() throws Exception {
    openMobileLDP(1);
    softAssert.assertTrue(ldpPage.isGalleryLockedMObile());
    softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
	softAssert.assertAll();
}

@Test(priority = 6, description = "Verify Get Phone No CTA", testName = "LDP_TC_06")
public void verifyGetPhoneCTA() throws Exception {
    openMobileLDP(1);
    softAssert.assertTrue(ldpPage.isMobileContactWhiteCTAFuncational());
    softAssert.assertAll();
}

@Test(priority = 7, description = "Verify Red CTA -Contact Button", testName = "LDP_TC_07")
public void verifyContactAgentCTA() throws Exception {
    openMobileLDP(2);
    softAssert.assertTrue(ldpPage.isMobileContactRedCTAFuncational());
    softAssert.assertAll();
}

@Test(priority = 8, description = "Verify Home Interiors Expo Link", testName = "LDP_TC_08")
public void verifyInteriorExpo() throws Exception {
    openMobileLDP(2);
    Assert.assertTrue(ldpPage.isHomeInteriorsOfferDisplayed(),"Home Interiors Offer missing!");
    softAssert.assertTrue(mbsrp.magicHomesAssertion(), "magicHomes page is not opening ");
    softAssert.assertAll();
}

@Test(priority = 9, description = "Verify Home Loan Deal CTA", testName = "LDP_TC_09")
public void verifyHomeLoanDeal() throws Exception {
    openMobileLDP(2);
    softAssert.assertTrue(ldpPage.clickHomeLoanLinkAndValidate(),"Home Loan link navigation failed!");
    softAssert.assertTrue(mbsrp.magicHomesAssertion(), "magicHomes page is not opening ");
    softAssert.assertAll();
}


@Test(priority = 10, description = "Verify View all details link more details setion Button", testName = "LDP_TC_10")
public void verifyViewALLDetailsLink() throws Exception {
    openMobileLDP(0);
    softAssert.assertTrue(ldpPage.isViewALLDetailsLinkFunctional());
    softAssert.assertAll();
}



@Test(priority = 11, description = "Verify Show More -Show Less Description in More Details", testName = "LDP_TC_11")
public void verifyViewAllDetails() throws Exception {
    openMobileLDP(1);
	String text =ldpPage.clickReadmoreinAboutSectionmobile();
	softAssert.assertTrue(text.contains("Show less"),text);
	softAssert.assertAll();
}

@Test(priority = 12, description = "Verify Open App CTA Bottom Sticky", testName = "LDP_TC_12")
public void verifyStickyOpenAppMobile() throws Exception {
	 openMobileLDP(2);
	 softAssert.assertTrue(ldpPage.isOpenAppCTAVisible());
	 softAssert.assertAll();
}


@Test(priority = 13, description = "Verify white Contact -Get Phone No CTA Bottom Sticky", testName = "LDP_TC_13")
public void verifyGetPhoneNumberCTABottomSticky() throws Exception {
    openMobileLDP(1);
    softAssert.assertTrue(ldpPage.isCTABottomStickyCTAVisible(ldpPage.whitebottmCTA()));
    softAssert.assertAll();
}



@Test(priority = 14, description = "Verify Red CTA Bottom Sticky", testName = "LDP_TC_14")
public void verifyRedCTABottomSticky() throws Exception {
    openMobileLDP(1);
    softAssert.assertTrue(ldpPage.isCTABottomStickyCTAVisible(ldpPage.redbottmCTA()));
    softAssert.assertAll();
}


@Test(priority = 15, description = "Verify Project Name Navigation", testName = "LDP_TC_15")
public void verifyProjectNavigation() throws Exception {
	mbsrp.mobileBudgetFilter("₹ 80 Lac", "₹ 2.3 Cr");   
    mbsrp.mobilefilterPostedBy("Builder");
	openMobileLDP(1);
	softAssert.assertTrue(ldpPage.isProjectNameClickableMobile());//need to be fixed
	softAssert.assertAll();
}

@Test(priority = 16, description = "Verify Builder Navigation", testName = "LDP_TC_16")
public void verifyBuilderNavigation() throws Exception {
    
	mbsrp.mobileBudgetFilter("₹ 80 Lac", "₹ 2.3 Cr");   
    mbsrp.mobilefilterPostedBy("Builder");
	openMobileLDP(2);
	softAssert.assertTrue(ldpPage.isDeveloperNameClickableMobile());
	softAssert.assertAll();
}

@Test(priority = 17, description = "Verify Locality Navigation", testName = "LDP_TC_17")
public void verifyLocalityNavigation() throws Exception {
	mbsrp.mobileBudgetFilter("₹ 80 Lac", "₹ 2.3 Cr");   
    mbsrp.mobilefilterPostedBy("Builder");
    openMobileLDP(3);
    softAssert.assertTrue(ldpPage.isLocationNavigatedMobile());
    softAssert.assertAll();
}

@Test(priority = 18, description = "Verify Preels Card Functionality", testName = "LDP_TC_18")
public void verifyPreelsCard() throws Exception {
	mbsrp.mobileBudgetFilter("₹ 80 Lac", "₹ 2.3 Cr");   
    mbsrp.mobilefilterPostedBy("Builder");
    openMobileLDP(0);
    softAssert.assertTrue(ldpPage.openPreelsCard());
    softAssert.assertAll();
}

@Test(priority = 19, description = "Verify View All Preels Button", testName = "LDP_TC_19")
public void verifyPreelsAll() throws Exception {
	mbsrp.mobileBudgetFilter("₹ 80 Lac", "₹ 2.3 Cr");   
    mbsrp.mobilefilterPostedBy("Builder");
    openMobileLDP(0);
    softAssert.assertTrue(ldpPage.openAllPreels());
    softAssert.assertAll();
}

@Test(priority = 20, description = "Verify Neighborhood Open App CTA", testName = "LDP_TC_20")
public void verifyNeighborhoodCTA() throws Exception {
	mbsrp.mobileBudgetFilter("₹ 80 Lac", "₹ 2.3 Cr");   
    mbsrp.mobilefilterPostedBy("Builder");
    openMobileLDP(1);
    softAssert.assertTrue(ldpPage.verifyNeighborhoodAppCTA());
    softAssert.assertAll();
}


@Test(priority = 21, description = "Verify Landmarks View More", testName = "LDP_TC_21")
public void verifyLandmarksModal() throws Exception {
	mbsrp.mobileBudgetFilter("₹ 80 Lac", "₹ 2.3 Cr");   
    mbsrp.mobilefilterPostedBy("Builder");
    openMobileLDP(1);
    softAssert.assertTrue(ldpPage.verifyLandmarksNearProjectVisibleMobile());
    softAssert.assertAll();
}

@Test(priority = 22, description = "Verify View All Amenities", testName = "LDP_TC_22")
public void verifyAmenitiesModal() throws Exception {
	mbsrp.mobileBudgetFilter("₹ 80 Lac", "₹ 2.3 Cr");   
    mbsrp.mobilefilterPostedBy("Builder");
    openMobileLDP(1);
    softAssert.assertTrue(ldpPage.isAmenitiesSectionVisibleMobile());
    softAssert.assertAll();
}

@Test(priority = 23,description = "Verify Contact Agent CTA in Amenities Modal",testName = "LDP_TC_23")
public void verifyAmenitiesContactCTA() throws Exception {
	mbsrp.mobileBudgetFilter("₹ 80 Lac", "₹ 2.3 Cr");   
    mbsrp.mobilefilterPostedBy("Builder");
    openMobileLDP(1);
    softAssert.assertTrue(ldpPage.verifyAmenitiesContactCTA());
    softAssert.assertAll();
}

@Test(priority = 24, description = "Verify Hotspot Section", testName = "LDP_TC_24")
public void verifyHotspot() throws Exception {
	mbsrp.mobileBudgetFilter("₹ 80 Lac", "₹ 2.3 Cr");   
    mbsrp.mobilefilterPostedBy("Builder");
    openMobileLDP(1);
    softAssert.assertTrue(ldpPage.isHotspotSectionVisibleMobile());
    softAssert.assertAll();
}


@Test(priority = 25, description = "Verify Hotspot Section View ALL Link", testName = "LDP_TC_25")
public void verifyHotspotviewALLink() throws Exception {
	mbsrp.mobileBudgetFilter("₹ 80 Lac", "₹ 2.3 Cr");   
    mbsrp.mobilefilterPostedBy("Builder");
    openMobileLDP(1);
    ldpPage.clickViewAllProjectsLink();
    softAssert.assertTrue(mbsrp.magicHomesAssertion(), "magicHomes page is not opening ");
    softAssert.assertAll();
}

@Test(priority = 26, description = "Verify Compare Projects Section", testName = "LDP_TC_26")
public void verifyCompareProjects() throws Exception {
	mbsrp.mobileBudgetFilter("₹ 80 Lac", "₹ 2.3 Cr");   
    mbsrp.mobilefilterPostedBy("Builder");
    openMobileLDP(1);
    softAssert.assertTrue(ldpPage.compareProjectMobile());
    softAssert.assertAll();
}

@Test(priority = 27, description = "Verify Contact Builder CTA", testName = "LDP_TC_267")
public void verifyContactBuilderCTA() throws Exception {
	mbsrp.mobileBudgetFilter("₹ 80 Lac", "₹ 2.3 Cr");   
    mbsrp.mobilefilterPostedBy("Builder");
    openMobileLDP(1);
    softAssert.assertTrue(ldpPage.verifySponsoredContactBuilderCTAMobile());
    softAssert.assertAll();
}

@Test(priority = 28, description = "Verify Other Properties Section", testName = "LDP_TC_28")
public void verifyOtherProperties() throws Exception {
	mbsrp.mobileBudgetFilter("₹ 80 Lac", "₹ 2.3 Cr");   
    mbsrp.mobilefilterPostedBy("Builder");
    openMobileLDP(1);
   int propertprice=ldpPage.isOtherPropertiesVisibleMobile();
   softAssert.assertTrue(propertprice > 0, "Other Properties section not visible!");
   softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
   softAssert.assertAll();
}

@Test(priority = 29, description = "Verify Owner Properties Section", testName = "LDP_TC_29")
public void verifyOwnerProperties() throws Exception {
	mbsrp.mobileBudgetFilter("₹ 80 Lac", "₹ 2.3 Cr");   
    mbsrp.mobilefilterPostedBy("Builder");
    openMobileLDP(1);
   int propertprice=ldpPage.isOwnerPropertiesVisibleMobile();
   softAssert.assertTrue(propertprice > 0, "Other Properties section not visible!");
   softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
   softAssert.assertAll();
}

@Test(priority = 30, description = "Verify -Verified Properties Section", testName = "LDP_TC_30")
public void verifyVerifiedProperties() throws Exception {
	mbsrp.mobileBudgetFilter("₹ 80 Lac", "₹ 2.3 Cr");   
	mbsrp.mobilefilterPostedBy("Builder");
	openMobileLDP(0);
	int propertprice=ldpPage.isVerifiedPropertiesVisibleMobile();
	softAssert.assertTrue(propertprice > 0, "Other Properties section not visible!");
	softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
	softAssert.assertAll(); 
    
}

@Test(priority = 31, description = "Verify Similar Projects Section", testName = "LDP_TC_31")
public void verifySimilarProjects() throws Exception {
	mbsrp.mobileBudgetFilter("₹ 80 Lac", "₹ 2.3 Cr");   
	mbsrp.mobilefilterPostedBy("Builder");
	openMobileLDP(0);
	int propertprice=ldpPage.isSimilarPremiumPropertiesVisible();
	softAssert.assertTrue(propertprice > 0, "Other Properties section not visible!");
	softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
	softAssert.assertAll(); 
}

@Test(priority = 32, description = "Verify Interiors Expo Card Navigation", testName = "LDP_TC_32")
public void verifyExpoCard() throws Exception {
	mbsrp.mobileBudgetFilter("₹ 80 Lac", "₹ 2.3 Cr");   
	mbsrp.mobilefilterPostedBy("Builder");
    openMobileLDP(1);
    String url =ldpPage.isHomeInteriorsExpoCardVisible();
    Assert.assertTrue(url.contains("home-interior"));
    softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
	softAssert.assertAll(); 
}

@Test(priority = 33, description = "Verify PataBadloLifeBadlo Navigation", testName = "LDP_TC_33")
public void verifyPBLB() throws Exception {
	mbsrp.mobileBudgetFilter("₹ 80 Lac", "₹ 2.3 Cr");   
	mbsrp.mobilefilterPostedBy("Builder");
    openMobileLDP(1);
    String url =ldpPage.isPBLBSectionVisibleMobile();
    Assert.assertTrue(url.contains("patabadlolifebadlo"));
    softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
	softAssert.assertAll(); 
    
}

@Test(priority = 34, description = "Verify MB Preferred Agents Section", testName = "LDP_TC_34")
public void verifyPreferredAgents() throws Exception {
	driver.get((prop.getProperty("PreferrendAgentSRP_Url")));
    openMobileLDP(0);
    softAssert.assertTrue(ldpPage.isPreferredAgentsVisible());
    softAssert.assertAll(); 
}

@Test(priority = 35, description = "Verify View Details Agent CTA", testName = "LDP_TC_35")
public void verifypreferedAgentDetails() throws Exception {
	driver.get((prop.getProperty("PreferrendAgentSRP_Url")));
    openMobileLDP(1);
    softAssert.assertTrue(ldpPage.preferedAgentViewDetails().contains("top-agent-details"));
    softAssert.assertAll(); 
}

@Test(priority = 36, description = "Verify View Properties Agent CTA", testName = "LDP_TC_36")
public void verifyAgentProperties() throws Exception {
	driver.get((prop.getProperty("PreferrendAgentSRP_Url")));	
    openMobileLDP(1);
    ldpPage.preferedAgentViewProperties();
   // currently we are checking in WebVersion 
    int count = homepage.getSearchResultCount(homepage.getSearchCountLocator());
	softAssert.assertTrue(count > 0, "No search results found");
	//Need to emulate this in mobile 
   // softAssert.assertTrue(MsiteHomepage.getSearchCount()>0, "srp page has no search count CITY SEARCH");
	//softAssert.assertTrue(MsiteHomepage.getSrpText().contains( prop.getProperty("srp_City")),"City name mismatch");
	softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
	softAssert.assertAll(); 
}

@Test(priority = 37, description = "Verify Tools to Help You Decide Better Section", testName = "LDP_TC_37")
public void verifyToolsSection() throws Exception {
    openMobileLDP(1);
    String url =ldpPage.clickEmiCalculatorMobile();
    Assert.assertTrue(url.contains("emi-calculator"));
    softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
	softAssert.assertAll(); 
    
}

@Test(priority = 38, description = "Verify Explore Other Option Project Navigation", testName = "LDP_TC_38")
public void verifyExploreOtherProjects() throws Exception {
    openMobileLDP(1);
    softAssert.assertTrue(ldpPage.openNewProjectFromSection());
    softAssert.assertAll(); 
}

@Test(priority = 39, description = "Verify Disclaimer Read More", testName = "LDP_TC_39")
public void verifyDisclaimerReadMore() throws Exception {
    openMobileLDP(1);
    softAssert.assertTrue(ldpPage.verifyDisclaimerExpand());
    softAssert.assertAll(); 
}


@Test(priority = 40, description = "Verify google play store button availability and landing", testName = "LDP_TC_40", groups = {"P1" })
public void verifyPlayStoreLink() throws Exception {

	TestUtil.waitForPageToLoad(driver);

	homepage.clickPlayStore();
	TabSwitch.tabswitchchild();
	reportLogger.info("landing on new page");

	String currentUrl = driver.getCurrentUrl();
	softAssert.assertTrue(currentUrl.contains(
			"https://play.google.com/store/apps/details?id=com.timesgroup.magicbricks&referrer=utm_source=MobileAppBanner"),
			"landing page failed to open");
	softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
	softAssert.assertAll();
}

@Test(priority = 41, description = "Verify Apple App Store button availability and landing", testName = "LDP_TC_41", groups = {"P1" })
public void verifyAppStoreLink() throws Exception {
	TestUtil.waitForPageToLoad(driver);
	homepage.clickAppStore();
	TabSwitch.tabswitchchild();
	reportLogger.info("Landing on Apple App Store page");

	String currentUrl = driver.getCurrentUrl();
	softAssert.assertTrue(currentUrl.contains("https://apps.apple.com/us/app/magicbricks-property-search"),
			"Landing page failed to open");
	softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
	softAssert.assertAll();
}

@Test(priority = 42, description = "Verify Facebook button availability and landing", testName = "LDP_TC_42", groups = {"P1" })
public void verifyFacebookLink() throws Exception {
	TestUtil.waitForPageToLoad(driver);
	homepage.clickFacebook();
	TabSwitch.tabswitchchild();
	reportLogger.info("Landing on Facebook page");

	String currentUrl = driver.getCurrentUrl();
	softAssert.assertTrue(currentUrl.contains("https://www.facebook.com/magicbricks"),
			"Landing page failed to open");
	softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
	softAssert.assertAll();
}

@Test(priority = 43, description = "Verify Twitter button availability and landing", testName = "LDP_TC_43", groups = {"P1" })
public void verifyTwitterLink() throws Exception {
	TestUtil.waitForPageToLoad(driver);
	homepage.clickTwitter();
	TabSwitch.tabswitchchild();
	reportLogger.info("Landing on Twitter page");

	String currentUrl = driver.getCurrentUrl();
	softAssert.assertTrue(currentUrl.contains("https://x.com/magicbricks"), "Landing page failed to open");
	softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "Page 404");
	softAssert.assertAll();
}


@AfterMethod
public void tearDown() {
    driver.manage().deleteAllCookies();
    driver.quit();
}


}
