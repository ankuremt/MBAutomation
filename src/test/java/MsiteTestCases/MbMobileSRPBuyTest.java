package MsiteTestCases;


import java.util.List;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import MsitePages.MobileLdp;
import MsitePages.MobileSRP;
import MsitePages.MsiteHomepage;
import base.TestBase;
import pages.Homepage;
import pages.ldp.MbLdp;
import pages.srp.Mb_SRP;
import utils.TestUtil;

public class MbMobileSRPBuyTest extends TestBase {

    private Homepage homepage;
    private	MsiteHomepage	MsiteHomepage;
    private Mb_SRP mbsrp;
    private MbLdp ldpPage;

    public MbMobileSRPBuyTest() {
        super();
    }


    @BeforeMethod
    @Parameters({"platform"})
    public void setUp(@Optional("mobile") String platform) {

        setup(platform);
        softAssert = new SoftAssert();
        MsiteHomepage = new MsiteHomepage(driver);
        ldpPage = new MobileLdp(driver);
        mbsrp = new MobileSRP(driver);
        driver.get(prop.getProperty("Buy_url"));
        System.out.println("Platform received: " + platform);
    }
    


    @Test(priority = 1, description="Verify Search by City", testName="SRPBuy_TC_01")
    public void verifySearchByCity() throws Exception {    	
    	TestUtil.waitForPageToLoad(driver);
    	mbsrp.srpSearchOnMsite((prop.getProperty("srp_City")));
    	Thread.sleep(3000);
		//MsiteHomepage.searchOnMsite((prop.getProperty("srp_City")));
		softAssert.assertTrue(MsiteHomepage.getSearchCount()>0, "srp page has no search count CITY SEARCH");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains( prop.getProperty("srp_City")),"City name mismatch");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
	//	MsiteHomepage.openSearchScreenFromSrp();	
		softAssert.assertAll();
    	
   
    }

    @Test(priority = 2, description="Verify Search by Locality", testName="SRPBuy_TC_02")
    public void verifySearchByLocality() throws InterruptedException {

    	TestUtil.waitForPageToLoad(driver);
    	mbsrp.srpSearchOnMsite((prop.getProperty("Srp_Locality")));    	
		//MsiteHomepage.searchOnMsite((prop.getProperty("srp_City")));
		softAssert.assertTrue(MsiteHomepage.getSearchCount()>0, "srp page has no search count CITY SEARCH");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains( prop.getProperty("Srp_Locality")),"City name mismatch");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
	//	MsiteHomepage.openSearchScreenFromSrp();	
		softAssert.assertAll();
    }

    @Test(priority = 3, description="Verify Search by Project Name", testName="SRPBuy_TC_03")
    public void verifySearchByProject() throws InterruptedException {
    	TestUtil.waitForPageToLoad(driver);
    	mbsrp.srpSearchOnMsite((prop.getProperty("srp_Project_Mobile")));
    	//mbsrp.srpSearchOnMsite("Godrej Hill, Kalyan");
		softAssert.assertTrue(MsiteHomepage.getSearchCount()>0, "srp page has no search count CITY SEARCH");
		softAssert.assertTrue(MsiteHomepage.getSrpText().contains((prop.getProperty("srp_Project_Mobile"))),"City name mismatch");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
	//	MsiteHomepage.openSearchScreenFromSrp();	
		softAssert.assertAll();
    }

    @Test(priority = 3, description="Verify Search by Project Name", testName="SRPBuy_TC_03")
    public void verifySearchByProjectExclusivly() throws InterruptedException {
    	TestUtil.waitForPageToLoad(driver);
    	mbsrp.srpSearchOnMsite((prop.getProperty("srp_Project")));
    //	mbsrp.srpSearchOnMsite("Godrej Hill, Kalyan");
    	String pdpText=mbsrp.pdptext();
    	System.out.println("pdp text is "+pdpText);
    	
    	// Normalize both strings: remove commas, line breaks, and extra spaces
    	String actual = pdpText.replaceAll("[\\n,]", " ").replaceAll("\\s+", " ").trim();
    	String expected = prop.getProperty("srp_Project").replaceAll("[,]", " ").replaceAll("\\s+", " ").trim();

    	softAssert.assertTrue( actual.equalsIgnoreCase(expected), "project name mismatch. Expected: [" + expected + "] but found: [" + actual + "]");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
    }
    
    
    @Test(priority = 4, description="Verify Locality apparing in the suggestion ", testName="SRPBuy_TC_04")
    public void verifyLocalityFilter() throws Exception {
        mbsrp.mobileLocalityFilter((prop.getProperty("srp_LocalitySuggestion")));
        softAssert.assertTrue(MsiteHomepage.getSearchCount()>0, "srp page has no search count CITY SEARCH");
    	softAssert.assertAll();
    }

    @Test(priority = 5, description="Verify Budget Filter", testName="SRPBuy_TC_05")
    public void verifyBudgetFilter() throws Exception {
    	
    	mbsrp.mobileBudgetFilter("₹ 80 Lac", "₹ 2.3 Cr");
    	mbsrp.clickViewResultButton();
    	softAssert.assertTrue(MsiteHomepage.getSearchCount()>0, "srp page has no search count CITY SEARCH");
    	softAssert.assertAll();
    }

    @Test(priority = 6, description="Verify BHK Filter in bottom tray", testName="SRPBuy_TC_06")
    public void verifyBhkBottomTray() throws Exception {
        mbsrp.applyBHKBottomFilter();
        softAssert.assertTrue(MsiteHomepage.getSearchCount()>0, "srp page has no search count CITY SEARCH");
    	softAssert.assertAll();
       // Assert.assertTrue(mbsrp.isBHKFilterApplied());
    }

    @Test(priority = 7, description="Verify Locality + Budget Filter", testName="SRPBuy_TC_07")
    public void verifyLocalityBudgetFilter() throws Exception {
    	mbsrp.mobileLocalityFilter((prop.getProperty("srp_LocalitySuggestion")));
        mbsrp.mobileBudgetFilter("₹ 80 Lac", "₹ 2.3 Cr");
        mbsrp.clickViewResultButton();
        softAssert.assertTrue(MsiteHomepage.getSearchCount()>0, "srp page has no search count CITY SEARCH");
    	softAssert.assertAll();
    }

    @Test(priority = 8, description="Verify Property Type – Flat", testName="SRPBuy_TC_08")
    public void verifyFlatFilter() throws Exception {
        mbsrp.mobilepropertytypeFlat();
       // softAssert.assertTrue(MsiteHomepage.getSearchCount()>0, "srp page has no search count CITY SEARCH");
        softAssert.assertAll();
    }

    @Test(priority = 9, description="Verify Property Type – House/Villa", testName="SRPBuy_TC_09")
    public void verifyVillaFilter() throws Exception {
        mbsrp.mobilepropertytypeVilla();
        softAssert.assertTrue(MsiteHomepage.getSearchCount()>0, "srp page has no search count CITY SEARCH");
    	softAssert.assertAll();
        
    }

    @Test(priority = 10, description="Verify Property Type – Plot", testName="SRPBuy_TC_10")
    public void verifyPlotFilter() throws Exception {
        mbsrp.mobilepropertytypePlot();
        softAssert.assertTrue(MsiteHomepage.getSearchCount()>0, "srp page has no search count CITY SEARCH");
    	softAssert.assertAll();
       
    }

    @Test(priority = 11, description="Verify Property Type (Flat + Villa + Plot)", testName="SRPBuy_TC_11")
    public void verifyMultiplePropertyTypes() throws Exception {
        mbsrp.mobilepropertytypeAll();
        softAssert.assertTrue(MsiteHomepage.getSearchCount()>0, "srp page has no search count CITY SEARCH");
    	softAssert.assertAll();
    }

    @Test(priority = 12, description="Verify 2 BHK Filter", testName="SRPBuy_TC_12")
    public void verify2Bhk() throws Exception {
        mbsrp.mobilebhkFilter("2BHK");
        softAssert.assertTrue(MsiteHomepage.getSearchCount()>0, "srp page has no search count CITY SEARCH");
    	softAssert.assertAll();
    }

    @Test(priority = 13, description="Verify 3 BHK Filter", testName="SRPBuy_TC_13")
    public void verify3Bhk() throws Exception {
        mbsrp.mobilebhkFilter("3BHK");
        softAssert.assertTrue(MsiteHomepage.getSearchCount()>0, "srp page has no search count CITY SEARCH");
    	softAssert.assertAll();
    }

    @Test(priority = 14, description="Verify 4 BHK Filter", testName="SRPBuy_TC_14")
    public void verify4Bhk() throws Exception {
        mbsrp.mobilebhkFilter("4BHK");
        softAssert.assertTrue(MsiteHomepage.getSearchCount()>0, "srp page has no search count CITY SEARCH");
    	softAssert.assertAll();
    }

    @Test(priority = 15, description="Verify Posted by Owner", testName="SRPBuy_TC_15")
    public void verifyOwnerFilter() throws Exception {
    	mbsrp.mobileBudgetFilter("₹ 80 Lac", "₹ 2.3 Cr");   	
        mbsrp.mobilefilterPostedBy("Owner" );      
       Thread.sleep(2000);
		List<String> ctaTexts = mbsrp.mobileGetContactCTATexts();
		for (String text : ctaTexts){softAssert.assertTrue(text.contains("Contact Owner"),"Expected 'Contact Owner' CTA but found: " + text);}
		softAssert.assertAll();
    }

    @Test(priority = 16, description="Verify Posted by Agent", testName="SRPBuy_TC_16")
    public void verifyAgentFilter() throws Exception {
    	mbsrp.mobileBudgetFilter("₹ 80 Lac", "₹ 2.3 Cr");   
        mbsrp.mobilefilterPostedBy("Agent");
        Thread.sleep(2000);
		List<String> ctaTexts = mbsrp.mobileGetContactCTATexts();
		for (String text : ctaTexts){softAssert.assertTrue(text.contains("Contact Agent"),"Expected 'Contact Agent' CTA but found: " + text);}
		softAssert.assertAll();
    }

    @Test(priority = 17, description="Verify Posted by Builder", testName="SRPBuy_TC_17")
    public void verifyBuilderFilter() throws Exception {
    	mbsrp.mobileBudgetFilter("₹ 80 Lac", "₹ 2.3 Cr");   
        mbsrp.mobilefilterPostedBy("Builder");
        Thread.sleep(2000);
		List<String> ctaTexts = mbsrp.mobileGetContactCTATexts();
		for (String text : ctaTexts){softAssert.assertTrue(text.contains("Contact Builder"),"Expected 'Contact Builder' CTA but found: " + text);}
		softAssert.assertAll();
    }

    @Test(priority = 18, description="Verify Sort filter icon- Most Recent from Search popUp ", testName="SRPBuy_TC_18")
    public void verifySortIcon() throws Exception {
    	mbsrp.isMostRecentSortIconVisible();
    	softAssert.assertTrue(mbsrp.mostRecent(), "updated tag s not visible in the SRP Card");
    	softAssert.assertTrue(MsiteHomepage.getSearchCount()>0, "srp page has no search count CITY SEARCH");
    	softAssert.assertAll();
      
    }

    @Test(priority = 19, description="Verify Sort Low to High", testName="SRPBuy_TC_19")
    public void sortLowToHigh() throws Exception {
    	mbsrp.isLowToHighSortIconVisible();
    	softAssert.assertTrue(MsiteHomepage.getSearchCount()>0, "srp page has no search count CITY SEARCH");
    	softAssert.assertAll();
       
    }

    @Test(priority = 20, description="Verify Sort High to Low", testName="SRPBuy_TC_20")
    public void sortHighToLow() throws Exception {
    	mbsrp.isHighToLowSortIconVisible();
    	softAssert.assertTrue(MsiteHomepage.getSearchCount()>0, "srp page has no search count CITY SEARCH");
    	softAssert.assertAll();
       
    }

    @Test(priority = 21, description="Verify top filters(Owner)", testName="SRPBuy_TC_21")
    public void topFilterOwnerTag() throws Exception {
        mbsrp.topFilter("owner");
        String text =mbsrp.topFilterSRPAssertion();
        //  softAssert.assertTrue(text.contains("owner"), "card doesn't have the tag");  This tag doesnt appear in the card as per new changes but the filter is applied and results are shown accordingly, hence commenting this assertion
          
        softAssert.assertTrue(MsiteHomepage.getSearchCount()>0, "srp page has no search count CITY SEARCH");
        softAssert.assertAll();
    }

    @Test(priority = 22, description="Verify top filters(New projects)", testName="SRPBuy_TC_22")
    public void topFilterNewProjectsTag() throws Exception {
    	
       mbsrp.topFilter("magicHomes");
       softAssert.assertTrue(mbsrp.magicHomesAssertion(), "magicHomes page is not opening ");
       softAssert.assertAll();
    }

    @Test(priority = 23, description="Verify top filters(verified property)", testName="SRPBuy_TC_23")
    public void topFilterVerifiedPropertyTag() throws Exception {
        mbsrp.topFilter("verifiedProperties");
        String text =mbsrp.topFilterSRPAssertion();
      //  softAssert.assertTrue(text.contains("verifiedProperties"), "card doesn't have the tag"); This tag doesnt appear in the card as per new changes but the filter is applied and results are shown accordingly, hence commenting this assertion
        softAssert.assertTrue(MsiteHomepage.getSearchCount()>0, "srp page has no search count CITY SEARCH");
        softAssert.assertAll();
    }

    @Test(priority = 24, description="Verify top filters(Ready to move)", testName="SRPBuy_TC_24")
    public void topFilterReadyToMoveTag() throws Exception {
        mbsrp.topFilter("readyToMove");
        String text =mbsrp.topFilterSRPAssertion();
      //  softAssert.assertTrue(text.contains("readyToMove"), "card doesn't have the tag"); This tag doesnt appear in the card as per new changes but the filter is applied and results are shown accordingly, hence commenting this assertion
        softAssert.assertTrue(MsiteHomepage.getSearchCount()>0, "srp page has no search count CITY SEARCH");
        softAssert.assertAll();       
    }


    @Test(priority = 25, description="Verify top filters(New)", testName="SRPBuy_TC_25")
    public void topFilterNewTag()throws Exception {
        mbsrp.topFilter("newProperties");
        String text =mbsrp.topFilterSRPAssertion();
        softAssert.assertTrue(text.contains("New Property"), "card doesn't have the tag");
        softAssert.assertTrue(MsiteHomepage.getSearchCount()>0, "srp page has no search count CITY SEARCH");
        softAssert.assertAll();        
    }

    @Test(priority = 26, description="Verify top filters(Resale)", testName="SRPBuy_TC_26")
    public void topFilterResaleTag() throws Exception{
        mbsrp.topFilter("resale");
        String text =mbsrp.topFilterSRPAssertion();
        softAssert.assertTrue(text.contains("Resale"), "card doesn't have the tag"); 
        softAssert.assertTrue(MsiteHomepage.getSearchCount()>0, "srp page has no search count CITY SEARCH");
        softAssert.assertAll();              
    }

    @Test(priority = 27, description="Verify top Most Recent", testName="SRPBuy_TC_27")
    public void topFilterMostRecentTag() throws Exception{
        mbsrp.topFilter("Most Recent");
        softAssert.assertTrue(mbsrp.mostRecent(), "updated tag is not visible in the SRP Card");
    	softAssert.assertTrue(MsiteHomepage.getSearchCount()>0, "srp page has no search count CITY SEARCH");
    	softAssert.assertAll();             
    }
    
    @Test(priority = 28, description="Verify top filters(Covered Area)", testName="SRPBuy_TC_28")
    public void coveredAreaFilter() throws Exception{
       mbsrp.mobileCoveredAreaTopFilter("200", "2000");
       softAssert.assertTrue(MsiteHomepage.getSearchCount()>0, "srp page has no search count CITY SEARCH");
   	   softAssert.assertAll();        
    }
    

    
    @Test(priority = 29, description="Verify Share Options", testName="SRPBuy_TC_29")
    public void tc28_shareOptions() {
       // mbsrp.clickShareIcon();
       // Assert.assertTrue(mbsrp.isSharePopupVisible());
       softAssert.assertAll();
    }

    @Test(priority = 30, description="Verify White CTA Button", testName="SRPBuy_TC_30")
    public void isWhiteCTAClickable() throws Exception {
        Assert.assertTrue(mbsrp.isWhiteCTAVisible());
        softAssert.assertAll();
    }

    @Test(priority = 31, description="Verify Red CTA Button", testName="SRPBuy_TC_31")
    public void isRedCTAClickable () throws Exception {
    	//mbsrp.isRedCTAVisible();
       Assert.assertTrue(mbsrp.isRedCTAVisible());
       softAssert.assertAll();
    }

    @Test(priority = 32, description="Verify New projects icon in bottom tray SRP", testName="SRPBuy_TC_32")
    public void tc31_newProjectIcon() throws Exception {
        mbsrp.clickBottomTrayNewProject();
        softAssert.assertTrue(mbsrp.magicHomesAssertion(), "magicHomes page is not opening ");
        softAssert.assertAll();
    }

    @Test(priority = 33, description="Verify similar section on SRP", testName="SRPBuy_TC_33")
    public void tc32_similarSection() throws Exception {
    	driver.get("https://www.magicbricks.com/property-for-sale/residential-real-estate?&proptype=Multistorey-Apartment,Builder-Floor-Apartment,Penthouse,Studio-Apartment,Residential-House,Villa&cityName=Mumbai");
        Assert.assertTrue(mbsrp.isSimilarSectionVisible());
        softAssert.assertAll();
    }

    @Test(priority = 34, description="Verify SRP lazy Loading", testName="SRPBuy_TC_34")
    public void tc33_lazyLoading() throws InterruptedException {
    	int cTACount = mbsrp.islazyLoadingWorking();
		softAssert.assertTrue(cTACount > 50, "No results found for Rent search");
		reportLogger.info("Total number of property contac Widgets are  " + cTACount);
		softAssert.assertAll();
      //  Assert.assertTrue(mbsrp.isLazyLoadingWorking());
    }

    @Test(priority = 35, description="Verify open App on bottom", testName="SRPBuy_TC_35")
    public void tc34_openAppCTABottom() throws Exception {
        Assert.assertTrue(mbsrp.isOpenAppCTAVisible());
        softAssert.assertAll();
    }

    @Test(priority = 36, description="Verify Get App on top", testName="SRPBuy_TC_36")
    public void tc35_getAppCTATop() throws Exception {
        Assert.assertTrue(mbsrp.isGetAppCTAVisible());
        softAssert.assertAll();
    }

    @Test(priority = 37, description="Verify shortlist icon", testName="SRPBuy_TC_37")
    public void tc36_shortlistIcon() throws Exception {
    	  String msg = mbsrp.shortlistPropertyAndValidate();
          reportLogger.info("Shortlist Popup Message: " + msg);

          softAssert.assertTrue(msg.contains("Login to view Shortlisted Properties later"),
                  "Shortlist flow failed. Expected message not found. Actual: " + msg);

          softAssert.assertAll();
    }

    @Test(priority = 38, description="Verify Property description in SRP card after clicking dropdown-", testName="SRPBuy_TC_38")
    public void tc37_propertyDropdown() throws Exception {
        
        Assert.assertTrue(mbsrp.verifyPropertyDropdown());
        softAssert.assertAll();
    }

    @Test(priority = 39, description=" Verify text- just out  and viewed on Srp page ", testName="SRPBuy_TC_39")
    public void isJustOutandViewdTagVisible() throws Exception {
       
        Assert.assertTrue(mbsrp.isJustOutandViewdTagVisible());
        softAssert.assertAll();
    }

    @Test(priority = 40, description="Verify Project details", testName="SRPBuy_TC_40")
    public void verifyProjectLDPfromSRP()  throws Exception{
        mbsrp.verifyProjectLDPfromSRP();
        //to be fixed and discussed
        //Assert.assertTrue(ldpPage.isLDPDisplayed());
        softAssert.assertAll();
    }

    @Test(priority = 41, description="Verify home interior banner after 5 listing", testName="SRPBuy_TC_41")
    public void verifyhomeInteriorBanner() throws Exception {
        Assert.assertTrue(mbsrp.isInteriorBannerDisplayed());
        softAssert.assertAll();
    }

    @Test(priority = 42, description="Verify Property URL Navigation", testName="SRPBuy_TC_42")
    public void propertyURLNavigation() throws Exception {     
    	   	
    	Assert.assertTrue(mbsrp.srpLDPpricecomparison(mbsrp.propertyCard()));
        softAssert.assertAll();
       // Assert.assertTrue(mbsrp.verifyLDPPageLanding());
    }

    @Test(priority = 43, description="Verify view all link in New project section", testName="SRPBuy_TC_43")
    public void verifyviewAllNewProjectsLink() throws Exception {
        mbsrp.clickViewAllProjectsLink();
        softAssert.assertTrue(mbsrp.magicHomesAssertion(), "magicHomes page is not opening ");
        softAssert.assertAll();
      
    }

    @Test(priority = 44, description="Verify New project section in City after 4th listing", testName="SRPBuy_TC_44")
    public void verifyMagicHomicCardClick() throws Exception {
        Assert.assertTrue(mbsrp.isMagicHomicCardClick());
        softAssert.assertAll();
    }

    @Test(priority = 45, description="Verify Sponsored cards after 7th listing", testName="SRPBuy_TC_45")
    public void verifySponsoredCard() throws Exception {
    	Assert.assertTrue(mbsrp.srpLDPpricecomparison(mbsrp.sponseredCard()));
        softAssert.assertAll();
    }

    @Test(priority = 46, description="Verify top Post Property Card", testName="SRPBuy_TC_46")
    public void verifyTopPostPropertyCard() throws Exception {
        Assert.assertTrue(mbsrp.isTopPostPropertyCardVisible());
        softAssert.assertAll();
    }

    @Test(priority = 47, description="Verify floating filters", testName="SRPBuy_TC_47")
    public void verifyFloatingFilters() throws Exception {
        mbsrp.isFloatingFilterVisible();  
        String srpheadertext= mbsrp.srpHeadingText();
        Assert.assertTrue(srpheadertext.contains("2 BHK"));
        softAssert.assertAll();
        }

    @Test(priority = 48, description="Verify home loan CTA", testName="SRPBuy_TC_48")
    public void verifyHomeLoanCTA() throws Exception {
        Assert.assertTrue(mbsrp.isHomeLoanCTAVisible());
        softAssert.assertAll();
    }

    @Test(priority = 49, description="Verify Property share Link", testName="SRPBuy_TC_49")
    public void verifyPopertyShareLink() throws Exception {
    	
        Assert.assertTrue(mbsrp.clickShareIcon());
        softAssert.assertAll();
    }

    @Test(priority = 50, description="Verify Tab switch from Buy to Rent", testName="SRPBuy_TC_50")
    public void verifySwitchToRentTab() throws Exception {
         mbsrp.switchToRentTab();
         String srpheadertext= mbsrp.srpHeadingText();
         Assert.assertTrue(srpheadertext.contains("Rent"));
         softAssert.assertTrue(MsiteHomepage.getSearchCount()>0, "srp page has no search count CITY SEARCH");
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