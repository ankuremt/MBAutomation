package MsiteTestCases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import java.lang.reflect.Method;
import java.util.Map;

import listeners.*;
import pages.ContactPage;
import pages.Homepage;
import pages.Mb_SRP;
import MsitePages.*;
import base.TestBase;
import utils.DBUtilsUpdated;

@Listeners({ TestListener.class, DataProviderTransformer.class })

public class MsiteCommercialLDPPageTest extends TestBase implements TestListener.WebDriverProvider {

	private MsiteCommercialLDPpage comLdpPage;
	private MsiteCommercialSRPPage comSrpPage;
	private MsiteCommercialFilterPage comFilterPage;
	private String environment;

	public MsiteCommercialLDPPageTest() {
		super();
	}

	@Parameters({ "env" })
	@BeforeClass
	public void initializeBrowser(@Optional("prod") String env) {

		if (env == null || env.isEmpty()) {
			env = "prod";
		}
		this.environment = env;
		logger.info("Test class loaded. Environment: " + environment);

	}

	@Override
	public WebDriver getDriver() {
		return driver;
	}

	@SuppressWarnings("unchecked")
	@BeforeMethod
	public void setup(Method method) {
		super.setup("mobile");

		comLdpPage = new MsiteCommercialLDPpage(driver);
		comSrpPage = new MsiteCommercialSRPPage(driver);
		comFilterPage = new MsiteCommercialFilterPage(driver);
		new MsiteCommercialHomePage(driver);
		new Homepage(driver);
		new Mb_SRP(driver);
		new ContactPage(driver, environment);
		softAssert = new SoftAssert();
		DBUtilsUpdated.setEnvironment(environment);
		String url;
		switch (environment.toLowerCase()) {

		case "stg":
			url = prop.getProperty("urlstaging");
			break;
		case "prod":
			url = prop.getProperty("url2");
			break;
		default:
			throw new RuntimeException("Unknown environment: " + environment);
		}
		driver.get(url);
		logger.info("🌐 Navigated to: " + url);
	}

	@AfterMethod
	public void tearDown() {
		if (driver != null)
			driver.quit();
	}

	@Test(priority = 1, description = "Verify SRP to LDP navigation", testName = "TC_01", groups = { "P0" })
	public void navigate_SrpToLdp() {
		comLdpPage.captureSrpData(comSrpPage.getSrpTitleAndPrice());
		comSrpPage.clickFirstProperty();
		softAssert.assertTrue(comLdpPage.isTitleMatching(),"❌ Title mismatch between SRP and LDP");
		softAssert.assertTrue(comLdpPage.isPriceMatching(),"❌ Price mismatch between SRP and LDP");
		softAssert.assertAll();
	}

	@Test(priority = 2, description = "Verify Back navigation", testName = "TC_02", groups = { "P1" })
	public void Verify_Back_navigation() {
		comSrpPage.captureFirstPropertyTitle();
		comSrpPage.clickFirstProperty();
		comLdpPage.waitForLDP();
		comLdpPage.goBackToSRP();
		softAssert.assertTrue(comSrpPage.isSameTitleAfterBack(), "SRP state not preserved after back navigation");
		softAssert.assertAll();
	}

	@Test(priority = 3, description = "Verify Search icon", testName = "TC_03", groups = { "P1" })
	public void Verify_Search_Icon() {
		comSrpPage.clickFirstProperty();
		comLdpPage.waitForLDP();
		comLdpPage.capturePropertyType();
		comLdpPage.clickSearchIcon();
		comFilterPage.captureSelectedPropertyType();
		softAssert.assertTrue(comLdpPage.isPropertyTypeMatchingOnFilter(comFilterPage), "❌ Property type mismatch between LDP and Filter page");
		softAssert.assertAll();
	}

	@Test(priority = 4, description = "Verify Share functionality", testName = "TC_04", groups = { "P0" })
	public void Verify_Share_Functionality() {
		comSrpPage.clickFirstProperty();
		softAssert.assertTrue(comLdpPage.verifyShareSheetOpened(), "Share sheet did not open");
		softAssert.assertAll();
	}

	@Test(priority = 5, description = "Verify price display", testName = "TC_05", groups = { "P1" })
	public void VerifyPriceDisplay() {
		String[] srpData = comSrpPage.getSrpData();
		comLdpPage.captureSrpData(srpData[0], srpData[1]);
		comSrpPage.clickFirstProperty();
		softAssert.assertTrue(comLdpPage.isPriceMatching(), "Property price mismatch between SRP and LDP");
		softAssert.assertAll();
	}

	@Test(priority = 6, description = "Verify configuration info", testName = "TC_06", groups = { "P1" })
	public void verifyConfigurationInfo() {
		comSrpPage.clickFirstProperty();
		softAssert.assertTrue(comLdpPage.verifyConfigurationInfo(), "No configuration details present on LDP");
		softAssert.assertAll();
	}

	@Test(priority = 8, description = "Verify SRP vs LDP data comparison", testName = "TC_08", groups = { "P0" })
	public void verifySRPvsLDPData() {
		String[] srpData = comSrpPage.getSrpData();
		comLdpPage.captureSrpData(srpData[0], srpData[1]);
		comSrpPage.clickFirstProperty();
		softAssert.assertTrue(comLdpPage.verifySRPvsLDPData(),"❌ SRP vs LDP data mismatch");
		softAssert.assertAll();
	}

	@Test(priority = 9, description = "Verify price per sq.ft", testName = "TC_09", groups = { "P1" })
	public void verifyPricePerSqft() {
		comSrpPage.clickFirstProperty();
		softAssert.assertTrue(comLdpPage.verifyPricePerSqft(),"❌ Price per sqft is invalid or not displayed correctly");
		softAssert.assertAll();
	}

	@Test(priority = 10, description = "Verify gallery open", testName = "TC_10", groups = { "P0" })
	public void verifyGalleryOpen() throws InterruptedException {
		comSrpPage.clickFirstProperty();
		softAssert.assertTrue(comLdpPage.verifyGalleryOpen(),"❌ Gallery did not open or images not loaded");
		softAssert.assertAll();
	}

	@Test(priority = 11, description = "Verify locked gallery contact flow", testName = "TC_11", groups = {
			"P0" })
	public void verifyLockedGalleryContactFlow() throws InterruptedException {
		comSrpPage.clickFirstProperty();
		softAssert.assertTrue(comLdpPage.verifyLockedGalleryContactFlow(),"❌ Locked gallery contact flow failed (Gallery not locked / Contact form not shown)");
		softAssert.assertAll();
	}

	@Test(priority = 13, description = "Verify Contact CTA", testName = "TC_13", groups = { "P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyContactCTA(Map<String, String> data) throws InterruptedException {
		driver.get(prop.getProperty("contactCommercialurl"));
		comSrpPage.clickFirstProperty();
		comLdpPage.verifyContactCTAFlow();
		comLdpPage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"));
        MsiteContactpage contactPage = new MsiteContactpage(driver, "prod");
        contactPage.fetchandSubmitOTP(data.get("Mobile"));
        Thread.sleep(10000);
        softAssert.assertTrue(comLdpPage.isAgentFormDisplayed(),"❌ Agent form is not displayed after action");
	}

	@Test(priority = 14, description = "Verify request more photo cta", testName = "TC_14", groups = { "P0" })
	public void verifyGetPhoneCTAFlow() throws InterruptedException {
		comSrpPage.clickFirstProperty();
		softAssert.assertTrue(comLdpPage.verifyGetPhoneCTAFlow(),"❌ Verify Form is not displayed");
		softAssert.assertAll();
	}

	@Test(priority = 15, description = "Verify Contact CTA Bottom", testName = "TC_15", groups = { "P0" })
	public void verifyContactCTAFlowBottom() throws InterruptedException {
		comSrpPage.clickFirstProperty();
		softAssert.assertTrue(comLdpPage.verifyContactCTAFlowBottom(),"Verify Contact CTA Bottom is not working");
		softAssert.assertAll();
	}

	@Test(priority = 16, description = "Verify Get Phone No flow Bottom", testName = "TC_16", groups = { "P0" })
	public void verifyGetPhoneCTAFlowBottom() throws InterruptedException {
		comSrpPage.clickFirstProperty();
		softAssert.assertTrue(comLdpPage.verifyGetPhoneCTAFlowBottom(),"Verify Get Phone No flow Bottom is not working");
		softAssert.assertAll();
	}

	@Test(priority = 17, description = "Verify phone masking", testName = "TC_17", groups = { "P0" })
	public void verifyPhoneMasking() {
		comSrpPage.clickFirstProperty();
		softAssert.assertTrue(comLdpPage.verifyPhoneMasking(),"Verify phone masking is not working");
		softAssert.assertAll();
	}

	@Test(priority = 20, description = "Verify description expand", testName = "TC_20", groups = { "P1" })
	public void verifyDescriptionExpand() {
		comSrpPage.clickFirstProperty();
		softAssert.assertTrue(comLdpPage.verifyDescriptionExpand(),"Verify description expand is not working");
	}

	@Test(priority = 21, description = "Verify details modal", testName = "TC_21", groups = { "P1" })
	public void verifyDetailsModal() {
		comSrpPage.clickFirstProperty();
		softAssert.assertTrue(comLdpPage.verifyDetailsModal(),"Verify details modal is not working");
	}

	@Test(priority = 24, description = "Verify EMI info", testName = "TC_24", groups = { "P1" })
	public void verifyEMIInfo() {
		comSrpPage.clickFirstProperty();
		softAssert.assertTrue(comLdpPage.verifyEMIInfo(),"Verify EMI info is not working");
	}

	@Test(priority = 25, description = "Verify eligibility link", testName = "TC_25", groups = { "P1" })
	public void verifyEligibilityLink() {
		comSrpPage.clickFirstProperty();
		softAssert.assertTrue(comLdpPage.verifyEligibilityLink(),"Verify eligibility link is not working");
	}

	@Test(priority = 28, description = "Verify locality navigation", testName = "TC_28", groups = { "P1" })
	public void verifyLocalityNavigation() {
		comSrpPage.clickFirstProperty();
		softAssert.assertTrue(comLdpPage.verifyLocalityNavigation(),"Verify locality navigation is not working");
	}

	@Test(priority = 29, description = "Verify nearby landmarks map", testName = "TC_29", groups = {"P1"})
	public void verifyNearbyLandmarksMap() {
	    comSrpPage.clickFirstProperty();
	    softAssert.assertTrue(comLdpPage.verifyNearbyLandmarksMap(),"Verify nearby landmarks map is not working");
	}
	@Test(priority = 30, description = "Verify Also liked section and Contact CTA", testName = "TC_30", groups = {"P1"})
	public void verifyAlsoLikedAndContactCTA() {
	    comSrpPage.clickFirstProperty();
	    softAssert.assertTrue(comLdpPage.verifyAlsoLikedAndContactCTA(),"Verify Also liked section and Contact CTA is not working");
	}

	@Test(priority = 31, description = "Verify recomend property for similar project", testName = "TC_31", groups = {"P1"})
	public void verifySimilarProjectContactFlow() {
	    comSrpPage.clickFirstProperty();
	    softAssert.assertTrue(comLdpPage.verifySimilarProjectContactFlow(),"Verify recomend property for similar project is not working");
	}
	@Test(priority = 32, description = "Verify contact Cta everywhere", testName = "TC_32", groups = {"P0"})
	public void verifyContactOwnerAgentForm() throws InterruptedException {
	    comSrpPage.clickFirstProperty();
	    comLdpPage.scrollToMoreDetailsAndClickReadMore();
	    comLdpPage.builderClick();
	    Thread.sleep(4000);
	    softAssert.assertTrue(comLdpPage.isContactFormVisible(),"Contact form not displayed after clicking CTA");
	}
	@Test(priority = 34, description = "Verify tools & external links", testName = "TC_34", groups = {"P1"})
	public void verifyToolsAndExternalLinks() {
	comSrpPage.clickFirstProperty();
	comLdpPage.waitForLDP();
	softAssert.assertTrue(comLdpPage.verifyToolsLinksFlow(),"Verify tools & external links is not working");
	}
}