package search_testcases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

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
public class CommercialLDPTest extends TestBase {

    private MbLdp ldpPage;
    private Homepage homepage;
    private Mb_SRP mbsrp;
    private ContactPage contact;
    private String environment;

    public CommercialLDPTest() {
        super();
    }

    @Override
    public WebDriver getDriver() {
        return driver;
    }

    @BeforeMethod
    public void setUp() {
    	super.setup("web");
       // ldpPage = new MbLdp(driver);
    	ldpPage = new LdpBuy(driver);
        homepage = new Homepage(driver);
        mbsrp = new WebSrp(driver);
        contact = new ContactPage(driver, environment);
        driver.get(prop.getProperty("commercial_buy"));
    }

    private void openCommercialLDP() throws Exception {
        String cardID = contact.extractSrpCards(5);
        contact.openSrpCard(cardID);
        TabSwitch.tabswitchchild();
        TestUtil.waitForPageToLoad(driver);
    }

    // 🔹 TC_01
    @Test(priority = 1, description = "Verify property price on Commercial LDP", testName = "CLDP_TC_01")
    public void verifyPropertyprice() throws Exception {
        openCommercialLDP();
        int price = ldpPage.propertyPrice();
        Assert.assertTrue(price > 0, "Property price invalid");
    }

    // 🔹 TC_02
    @Test(priority = 2, description = "Verify EMI link navigation", testName = "CLDP_TC_02")
    public void verifyEmiLinkNavigation() throws Exception {
        openCommercialLDP();
        Assert.assertTrue(ldpPage.isEmiLinkNavigated(), "EMI link failed");
    }

    // 🔹 TC_03
    @Test(priority = 3, description = "Verify Home Loan link navigation", testName = "CLDP_TC_03")
    public void verifyHomeLoanLinkNavigation() throws Exception {
        openCommercialLDP();
        Assert.assertTrue(ldpPage.isHomeLoanLinkNavigated(), "Home loan link failed");
    }

    // 🔹 TC_04
    @Test(priority = 4, description = "Verify Share Property form", testName = "CLDP_TC_04")
    public void verifySharePropertyForm() throws Exception {
        openCommercialLDP();
        String text = ldpPage.isShareFormOpened();
        Assert.assertTrue(text.contains("Get a second opinion"), "Share form failed");
    }

    // 🔹 TC_05
    @Test(priority = 5, description = "Verify Location navigation", testName = "CLDP_TC_05")
    public void verifyPropertyLocationNavigation() throws Exception {
        openCommercialLDP();
        Assert.assertTrue(ldpPage.isLocationNavigated(), "Location navigation failed");
    }

    // 🔹 TC_06
    @Test(priority = 6, description = "Verify Gallery lock for logged out user", testName = "CLDP_TC_06")
    public void verifyLockedImageGallery() throws Exception {
        openCommercialLDP();
        Assert.assertTrue(ldpPage.isGalleryLocked(), "Gallery should be locked");
    }

    // 🔹 TC_07
    @Test(priority = 7, description = "Verify Commercial Complex link clickable", testName = "CLDP_TC_07")
    public void verifyCommercialComplexLinkClickable() throws Exception {
        openCommercialLDP();
        Assert.assertTrue(ldpPage.isommercialComplexLinkClickable(), "Complex link not clickable");
    }

    // 🔹 TC_08
    @Test(priority = 8, description = "Verify Contact Agent Red CTA", testName = "CLDP_TC_08")
    public void verifyContactRedCTA() throws Exception {
        openCommercialLDP();
        Assert.assertTrue(ldpPage.isContactRedCTAFuncational(), "Red CTA failed");
    }

    // 🔹 TC_09
    @Test(priority = 9, description = "Verify Contact White CTA", testName = "CLDP_TC_09")
    public void verifyContactWhiteCTA() throws Exception {
        openCommercialLDP();
        Assert.assertTrue(ldpPage.isContactWhiteCTAFuncational(), "White CTA failed");
    }

    // 🔹 TC_10
    @Test(priority = 10, description = "Verify RHS Contact CTA", testName = "CLDP_TC_10")
    public void verifyRHSContactCTA() throws Exception {
        openCommercialLDP();
        Assert.assertTrue(ldpPage.isRHSContactCTAFuncational(), "RHS CTA failed");
    }

    // 🔹 TC_11
    //Download Brochure is not available  hence removing this testcase
  //  @Test(priority = 11, description = "Verify Download Brochure CTA", testName = "CLDP_TC_11")
    public void verifyDownloadBrochureCTA() throws Exception {
    	
    	
    	try{//mbsrp.budgetFilter("₹ 1 Cr", "₹ 4 Cr");
    	mbsrp.filterPostedByInMoreFilters("owner");}//try cath block is implemented due to stale element Exception
    	
		catch(Exception e)
		{
			driver.navigate().refresh();
			Thread.sleep(2000);
			mbsrp.filterPostedByInMoreFilters("owner");
			//mbsrp.budgetFilter("₹ 1 Cr", "₹ 4 Cr");
		}
        openCommercialLDP();      
        Assert.assertTrue(ldpPage.isDownloadBrochureFunctional(), "Verify Download Brochure not available in the property");
    }

    // 🔹 TC_12
    @Test(priority = 12, description = "Verify Amenities section", testName = "CLDP_TC_12")
    public void verifyAmenitiesLink() throws Exception {
        openCommercialLDP();
        Assert.assertTrue(ldpPage.isAmenitiesSectionVisible(), "Amenities missing");
    }

    // 🔹 TC_13
    @Test(priority = 13, description = "Verify Rating section", testName = "CLDP_TC_13")
    public void verifyRatingSection() throws Exception {
        openCommercialLDP();
        Assert.assertTrue(ldpPage.isRatingVisible() > 0, "Rating missing");
    }

    // 🔹 TC_14
    @Test(priority = 14, description = "Verify Review section", testName = "CLDP_TC_14")
    public void verifyReviewSection() throws Exception {
        openCommercialLDP();
        Assert.assertTrue(ldpPage.isReviewVisible() > 0, "Review missing");
    }

    // 🔹 TC_15
    @Test(priority = 15, description = "Verify Similar Properties section", testName = "CLDP_TC_15")
    public void verifySimilarProjectsSection() throws Exception {
        openCommercialLDP();
        Assert.assertTrue(ldpPage.isSimilarPropertiesVisible() > 0, "Similar section missing");
    }

    // 🔹 TC_16
    @Test(priority = 16, description = "Verify EMI Calculator widget", testName = "CLDP_TC_16")
    public void verifyEmiCalculatorToolsAndAdviceSection() throws Exception {
        openCommercialLDP();
        ldpPage.clickEmiCalculator();
        TabSwitch.tabswitchchild();
        Assert.assertTrue(TestUtil.isPageDisplayed("emi-calculator", driver));
    }

    // 🔹 TC_17
    @Test(priority = 17, description = "Verify Home Loan widget", testName = "CLDP_TC_17")
    public void verifyHomeloanwidgetInToolsAndAdviceSection() throws Exception {
        openCommercialLDP();
        ldpPage.clickpropertyServiceHomeLoan();
        TabSwitch.tabswitchchild();
        Assert.assertTrue(TestUtil.isPageDisplayed("homeloan", driver));
    }

    // 🔹 TC_18
    @Test(priority = 18, description = "Verify Home Interiors widget", testName = "CLDP_TC_18")
    public void verifyHomeInteriorWidget() throws Exception {
        openCommercialLDP();
        ldpPage.clickpropertyServiceinteriorBudget();
        TabSwitch.tabswitchchild();
        Assert.assertTrue(TestUtil.isPageDisplayed("home-interior", driver));
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
