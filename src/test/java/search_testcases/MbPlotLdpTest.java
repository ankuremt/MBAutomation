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
public class MbPlotLdpTest extends TestBase {

    private Homepage homepage;
    private MbLdp ldpPage;
    private Mb_SRP mbsrp;
    private ContactPage contact;
    private String environment;

    public MbPlotLdpTest() {
        super();
    }

    @Override
    public WebDriver getDriver() {
        return driver;
    }

    @BeforeMethod
    public void setUp() {
    	 super.setup("web");;
        homepage = new Homepage(driver);
      //  ldpPage = new MbLdp(driver);
        ldpPage = new LdpBuy(driver);
        mbsrp = new WebSrp(driver);
        contact = new ContactPage(driver, environment);
        driver.get(prop.getProperty("Plot_SRP_url"));
    }

    private void openFirstPlotLDP() throws Exception {
        String cardID = contact.extractSrpCards(0);
        contact.openSrpCard(cardID);
        TabSwitch.tabswitchchild();
        TestUtil.waitForPageToLoad(driver);
    }

    // 🔹 TC_33
    @Test(priority = 1, description = "Verify property price on Plot LDP", testName = "PlotSRP_TC_33")
    public void verifyPlotPropertyPrice() throws Exception {
        openFirstPlotLDP();
        int price = ldpPage.propertyPrice();
        Assert.assertTrue(price > 0, "Plot price should be greater than zero");
    }

    // 🔹 TC_34
    @Test(priority = 2, description = "Verify EMI link navigation", testName = "PlotSRP_TC_34")
    public void verifyEmiLinkNavigation() throws Exception {
        openFirstPlotLDP();
        Assert.assertTrue(ldpPage.isEmiLinkNavigated(), "EMI link navigation failed");
    }

    // 🔹 TC_35
    @Test(priority = 3, description = "Verify Home Loan link navigation", testName = "PlotSRP_TC_35")
    public void verifyHomeLoanLinkNavigation() throws Exception {
        openFirstPlotLDP();
        Assert.assertTrue(ldpPage.isHomeLoanLinkNavigated(), "Home Loan navigation failed");
    }

    // 🔹 TC_36
    @Test(priority = 4, description = "Verify Share Property form", testName = "PlotSRP_TC_36")
    public void verifySharePropertyForm() throws Exception {
        openFirstPlotLDP();
        String text = ldpPage.isShareFormOpened();
        Assert.assertTrue(text.contains("Get a second opinion"), "Share form not opened");
    }

    // 🔹 TC_37
    @Test(priority = 5, description = "Verify property location navigation", testName = "PlotSRP_TC_37")
    public void verifyPropertyLocationNavigation() throws Exception {
        openFirstPlotLDP();
        Assert.assertTrue(ldpPage.isLocationNavigated(), "Location navigation failed");
    }

    // 🔹 TC_38
    @Test(priority = 6, description = "Verify View on Map functionality", testName = "PlotSRP_TC_38")
    public void verifyViewOnMap() throws Exception {
        openFirstPlotLDP();
        Assert.assertTrue(ldpPage.isViewOnMapFunctional(), "View on Map not working");
    }

    // 🔹 TC_39
    @Test(priority = 7, description = "Verify locked gallery", testName = "PlotSRP_TC_39")
    public void verifyLockedGallery() throws Exception {
        openFirstPlotLDP();
        Assert.assertTrue(ldpPage.isGalleryLocked(), "Gallery should be locked");
    }

    // 🔹 TC_40
    @Test(priority = 8, description = "Verify Contact Agent Red CTA", testName = "PlotSRP_TC_40")
    public void verifyContactRedCTA() throws Exception {
        openFirstPlotLDP();
        Assert.assertTrue(ldpPage.isContactRedCTAFuncational(), "Red CTA failed");
    }

    // 🔹 TC_41
    @Test(priority = 9, description = "Verify Get Phone CTA", testName = "PlotSRP_TC_41")
    public void verifyGetPhoneCTA() throws Exception {
        openFirstPlotLDP();
        Assert.assertTrue(ldpPage.isContactWhiteCTAFuncational(), "White CTA failed");
    }

    // 🔹 TC_42
    @Test(priority = 10, description = "Verify RHS Contact CTA", testName = "PlotSRP_TC_42")
    public void verifyRhsContactCTA() throws Exception {
        openFirstPlotLDP();
        Assert.assertTrue(ldpPage.isRHSContactCTAFuncational(), "RHS CTA failed");
    }

    // 🔹 TC_43
    @Test(priority = 11, description = "Verify Contact Agent under More Details", testName = "PlotSRP_TC_43")
    public void verifyContactAgentUnderMoreDetails() throws Exception {
        openFirstPlotLDP();
        Assert.assertTrue(ldpPage.isContactAgentUnderMoreDetailsFunctional(), "More details CTA failed");
    }

    // 🔹 TC_44
    @Test(priority = 12, description = "Verify Amenities section", testName = "PlotSRP_TC_44")
    public void verifyAmenities() throws Exception {
        openFirstPlotLDP();
        Assert.assertTrue(ldpPage.isAmenitiesSectionVisible(), "Amenities missing");
    }

    // 🔹 TC_52
    @Test(priority = 13, description = "Verify Price Trend graph", testName = "PlotSRP_TC_52")
    public void verifyPriceTrendSection() throws Exception {
        openFirstPlotLDP();
        Assert.assertTrue(ldpPage.isPriceTrendGraphLoaded(), "Price trend graph not loaded");
    }

    // 🔹 TC_57
    @Test(priority = 14, description = "Verify Rating section", testName = "PlotSRP_TC_57")
    public void verifyRatingSection() throws Exception {
        openFirstPlotLDP();
        Assert.assertTrue(ldpPage.isRatingVisible() > 0, "Rating not visible");
    }

    // 🔹 TC_58
    @Test(priority = 15, description = "Verify Review section", testName = "PlotSRP_TC_58")
    public void verifyReviewSection() throws Exception {
        openFirstPlotLDP();
        Assert.assertTrue(ldpPage.isReviewVisible() > 0, "Review not visible");
    }

    // 🔹 TC_56A
    @Test(priority = 16, description = "Verify EMI Calculator widget", testName = "PlotSRP_TC_56A")
    public void verifyEmiCalculatorToolsAndAdviceSection() throws Exception {
        openFirstPlotLDP();
        ldpPage.clickEmiCalculator();
        TabSwitch.tabswitchchild();
        Assert.assertTrue(TestUtil.isPageDisplayed("emi-calculator", driver));
    }

    // 🔹 TC_56B
    @Test(priority = 17, description = "Verify Home Loan widget", testName = "PlotSRP_TC_56B")
    public void verifyHomeloanwidgetInToolsAndAdviceSection() throws Exception {
        openFirstPlotLDP();
        ldpPage.clickpropertyServiceHomeLoan();
        TabSwitch.tabswitchchild();
        Assert.assertTrue(TestUtil.isPageDisplayed("homeloan", driver));
    }

    // 🔹 TC_56C
    @Test(priority = 18, description = "Verify Home Interiors widget", testName = "PlotSRP_TC_56C")
    public void verifyHomeInteriorinteriorBudgetValuation() throws Exception {
        openFirstPlotLDP();
        ldpPage.clickpropertyServiceinteriorBudget();
        TabSwitch.tabswitchchild();
        Assert.assertTrue(TestUtil.isPageDisplayed("home-interior", driver));
    }

    // 🔹 TC_56D
    @Test(priority = 19, description = "Verify Property Valuation widget", testName = "PlotSRP_TC_56D")
    public void verifyPropertyValuationInToolsAndAdviceSection() throws Exception {
        openFirstPlotLDP();
        ldpPage.clickpropertyServicePropertyValuation();
        TabSwitch.tabswitchchild();
        Assert.assertTrue(TestUtil.isPageDisplayed("property-valuation", driver));
    }

    // 🔹 TC_56E
    @Test(priority = 20, description = "Verify Investment Hotspot widget", testName = "PlotSRP_TC_56E")
    public void verifyInvestmentHotspotInToolsAndAdviceSection() throws Exception {
        openFirstPlotLDP();
        ldpPage.clickpropertyServiceInvestmentHotspot();
        TabSwitch.tabswitchchild();
        Assert.assertTrue(TestUtil.isPageDisplayed("investment-corridors", driver));
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
