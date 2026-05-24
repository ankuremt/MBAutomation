package MsiteTestCases;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import MsitePages.MsiteContactpage;
import MsitePages.MsiteHomepage;
import base.TestBase;
import listeners.TestListener;
import pages.ContactPage;
import pages.Homepage;
import pages.LdpBuy;
//import pages.MbLdp;
import pages.Mb_SRP;
import utils.TestUtil;
import utils.DBQueryUtils;
import utils.DBUtilsUpdated;
import java.util.Map;

/**
 * ContactTest - contains UI contact flow and DB validation test
 */
@Listeners(TestListener.class)
public class MsiteContactpageTest extends TestBase implements TestListener.WebDriverProvider {

	private ContactPage contact;
	private MsiteContactpage MsiteContactpage;
	private Homepage homepage;
	private MsiteHomepage MsiteHomepage;
	private Mb_SRP mbsrp;
	//private MbLdp mbldp;
	private LdpBuy mbldp;
	private String environment;

	public MsiteContactpageTest() {
		super();
	}
	
	 @Parameters({"env"})
	@BeforeClass
	public void initializeBrowser(@Optional("stg")String env) {
		 
		 if (env == null || env.isEmpty()) {
		        env = "stg";
		    }
		 this.environment = env;
	        logger.info("Test class loaded. Environment: " + environment);
		
	}

	@Override
	public WebDriver getDriver() {
		return driver;
	}

	@BeforeMethod
	public void setup() {
		super.setup("mobile");
		contact = new ContactPage(driver, environment);
		homepage = new Homepage(driver);
		mbsrp = new Mb_SRP(driver);
		mbldp = new LdpBuy(driver);
		
		MsiteHomepage = new MsiteHomepage(driver);
		MsiteContactpage = new MsiteContactpage(driver, environment);
		 DBUtilsUpdated.setEnvironment(environment);
		String url;
        switch (environment.toLowerCase()) {
            
            case "stg":
                url = prop.getProperty("urlstaging");
                break;
            case "prod":
                url = prop.getProperty("url");
                break;
            default:
                throw new RuntimeException("Unknown environment: " + environment);
        }

        driver.get(url);
	}

	@AfterMethod
	public void tearDown() {
		if (driver != null)
			driver.quit();
	}


	@Test(priority = 1, description = "Buy case - Validate the Contact Agent CTA journey on SRP for a new user.", 
			testName = "TC_01", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyContactAgent(Map<String, String> data) throws Exception {
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(1);
		MsiteContactpage.contactCTARedDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));	
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		MsiteContactpage.postContactHandle();
	
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().equalsIgnoreCase("WAP"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().equalsIgnoreCase("property_for_Sale_Contact Agent_RevampSRP_bt_Contact_Agent"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();

	}
	
	@Test(priority = 2, description = "Buy case - Validate the Get Phone No. CTA journey on SRP for a new use Agent.", 
			testName = "TC_02", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyContactAgentSrpGetPhoneCTA(Map<String, String> data) throws Exception {
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(1);
		MsiteContactpage.contactCTARedDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		MsiteContactpage.postContactHandle();

		String cardID2 = MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.srpCardGetPhoneNoDynamicClick(cardID2);
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().equalsIgnoreCase("WAP"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().equalsIgnoreCase("property_for_Sale_Get Phone No._RevampSRP_bt_Get_Phone_No."),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
	}
	
	
	@Test(priority = 3, description = "Buy case- Validate one click on LDP - CTA Contact Agent", 
			testName = "TC_03", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifycontactAgentSrpToLdp(Map<String, String> data) throws Exception {
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.contactCTARedDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		MsiteContactpage.postContactHandle();

		
		String cardID2 = contact.extractSrpCards(1);
		MsiteContactpage.openSrpCard(cardID2);
		MsiteContactpage.LDPContactAgentBuilderClick();
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().equalsIgnoreCase("WAP"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().equalsIgnoreCase("PropertyDetails_Sale_Call_bt_Contact_Agent"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
	}
	
	
	@Test(priority = 4, description = "Buy case- Validate one click on LDP - CTA Get Phone no.", 
			testName = "TC_04", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifycontactAgentSrpToLdpGetPhoneCta(Map<String, String> data) throws Exception {
		
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.contactCTARedDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		MsiteContactpage.postContactHandle();

		
		String cardID2 = contact.extractSrpCards(1);
		MsiteContactpage.openSrpCard(cardID2);
		
		MsiteContactpage.LDPGetPhoneNo();
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().equalsIgnoreCase("WAP"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().equalsIgnoreCase("PropertyDetails_Sale_viewMaskedContact_bt_Get_Phone_No."),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
	}
	
	@Test(priority = 5, description = "Validate One click on new homes PDP - Contact builder CTA", 
			testName = "TC_05", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyNewHomes(Map<String, String> data) throws Exception {
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.contactCTARedDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		MsiteContactpage.postContactHandle();

		MsiteContactpage.openMagicHomesSrpCard();
		MsiteContactpage.clickMagicHomeSrpCTA();
		Thread.sleep(2000);
		MsiteContactpage.magicHomePdpContactClick();
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains(
				"WAP_projectdetailpage_NH_PDP_project contact_about project_Contact Builder_2_8_Internal Search__one_click_20521"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(
				sbmData.get("SBMDINTERFACE").toString()
						.contains("ProjectDetailWAP_NH_PDP_Contact Builder_one_click_bt_Contact_Builder"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
	}
	
	
	@Test(priority = 6, description = "Validate One click on new homes PDP - Download brochure icon", 
			testName = "TC_06", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyHomePdp(Map<String, String> data) throws Exception {
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.contactCTARedDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		MsiteContactpage.postContactHandle();

		MsiteContactpage.clickMagicHomeSrpCTA();
		MsiteContactpage.openMagicHomesSrpCard();
		Thread.sleep(2000);
		MsiteContactpage.magicHomePdpBrochureClick();
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains(
				"WAP_projectdetailpage_NH_PDP_project contact_about project_Brochure_2_12_Internal Search__one_click_20521"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString()
				.contains("ProjectDetailWAP_NH_PDP_Brochure_one_click_bt_Brochure"), "SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
	}
	

	@Test(priority = 7, description = "Validate one click on New Homes SRP - Contact Seller CTA", 
			testName = "TC_07", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyNewHomesSrp(Map<String, String> data) throws Exception {
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.contactCTARedDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		MsiteContactpage.postContactHandle();

		MsiteContactpage.clickMagicHomeSrpCTA();
		
		MsiteContactpage.magicHomeSRPContactClick();
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().
				contains("WAP_new homes projectsearchpage_Internal Search_projectLeadShared_20521"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().
				contains("New homes project srp_projectContact_main srp_Contact Seller_bt_Contact_Seller"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
	}
	
	
	@Test(priority = 8, description = "Validate one click on New Homes SRP -Download brochure", 
			testName = "TC_08", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyNewHomeSrpDownloadBrochure(Map<String, String> data) throws Exception {
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.contactCTARedDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		MsiteContactpage.postContactHandle();

		MsiteContactpage.clickMagicHomeSrpCTA();
		
		MsiteContactpage.magicHomeSRPBrochureClick();
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().
				contains("WAP_new homes projectsearchpage_Internal Search_one_click_projectLeadShared"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().
				contains("New homes project srp_projectContact_main srp_Download Brochure_one_click_bt_Download_Brochure"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
	}
	
	
	@Test(priority = 9, description = "Validate Contact on LDP - Sign up _Photogallery", testName = "TC_09", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyLdpPhotpGallery(Map<String, String> data) throws Exception {
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID = contact.extractSrpCards(0);
		MsiteContactpage.openSrpCard(cardID);
		
		MsiteContactpage.photoGalleryLdpClick();
		
		MsiteContactpage.verifyContinueLinkClick();
		
		MsiteContactpage.registerOnMBCTA();
	
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		MsiteContactpage.postContactHandle();


		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().
				equalsIgnoreCase("wap"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().
				contains("ldp_ContactForm_PhotoGallery_bt_Sign_Up_Now"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
	}
	
	
	@Test(priority = 10, description = "Validate Contact on LDP -Sticky contact agent CTA ", 
			testName = "TC_10", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyLdpStickyCta(Map<String, String> data) throws Exception {
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.contactCTARedDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		
		MsiteContactpage.postContactHandle();

		TestUtil.waitForPageToLoad(driver);
		
		MsiteContactpage.openSrpCard(cardID);	
		TestUtil.waitForPageToLoad(driver);
		MsiteContactpage.LDPStickyRhsClick();
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().equalsIgnoreCase("WAP"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().equalsIgnoreCase("PropertyDetails_Sale_Call_bt_Contact_Agent"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("N"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
	}
	
	
	@Test(priority = 11, description = "Buy case - Validate the Get Phone No. CTA journey on SRP for a new user .", 
			testName = "TC_11", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyGetPhoneSrp(Map<String, String> data) throws Exception {
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.srpCardGetPhoneNoDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		
		MsiteContactpage.postContactHandle();
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().equalsIgnoreCase("WAP"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().equalsIgnoreCase("property_for_Sale_Get Phone No._RevampSRP_bt_Get_Phone_No."),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
	}
	
	
	
	@Test(priority = 12, description = "Validate Contact on LDP -Download brochure Icon", 
			testName = "TC_12", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyLdpDownloadBrochure(Map<String, String> data) throws Exception {
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.srpCardGetPhoneNoDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		
		MsiteContactpage.postContactHandle();
		
		TestUtil.waitForPageToLoad(driver);
		
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		String cardID2 =MsiteContactpage.extractSrpCards(1);
		MsiteContactpage.openSrpCard(cardID2);	
		TestUtil.waitForPageToLoad(driver);
		
		MsiteContactpage.downloadBrochureLdpClick();
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().equalsIgnoreCase("WAP"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().equalsIgnoreCase("PropertyDetails_Sale_Download Brochure_bt_Download_Brochure"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
	}
	
	
	@Test(priority = 13, description = "Validate Contact on LDP section- Verified on magicbricks", testName = "TC_13", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyLdpVerified(Map<String, String> data) throws Exception {
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));

		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);

		String cardID = MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.srpCardGetPhoneNoDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"),data.get("UserType"));

		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));

		MsiteContactpage.postContactHandle();

		TestUtil.waitForPageToLoad(driver);

		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.clickVerifiedProperties();
		String cardID2 = MsiteContactpage.extractSrpCards(1);
		MsiteContactpage.openSrpCard(cardID2);
		TestUtil.waitForPageToLoad(driver);

		MsiteContactpage.LDPGetPhoneNo();

		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().equalsIgnoreCase("wap_iapprove_b_sv"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().equalsIgnoreCase("wap_bt_Get_Info"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();

	}
	
	@Test(priority = 14, description = "Validate contact on Ldp - Get Info", testName = "TC_14", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyLdpGetInfo(Map<String, String> data) throws Exception {
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));

		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);

		String cardID = MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.srpCardGetPhoneNoDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"),
				data.get("UserType"));
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		MsiteContactpage.postContactHandle();

		TestUtil.waitForPageToLoad(driver);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.clickVerifiedProperties();
		String cardID2 = MsiteContactpage.extractSrpCards(1);
		MsiteContactpage.openSrpCard(cardID2);
		TestUtil.waitForPageToLoad(driver);

		MsiteContactpage.LDPContactAgentBuilderClick();

		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().equalsIgnoreCase("WAP"), "Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString()
				.equalsIgnoreCase("PropertyDetails_Sale_Call Agent_bt_Contact_Agent"), "SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();

	}

	@Test(priority = 15, description = "Validate Contact On SRP - Contact Agent", 
			testName = "TC_15", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifySrpRent(Map<String, String> data) throws Exception {
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(1);
		MsiteContactpage.contactCTARedDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		MsiteContactpage.postContactHandle();
		
		

		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().equalsIgnoreCase("WAP"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().equalsIgnoreCase("property_for_Rent_Contact Agent_RevampSRP_bt_Contact_Agent"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();

	}
	
	
	@Test(priority = 16, description = "Validate Contact on LDP -Sticky contact agent CTA ", 
			testName = "TC_16", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyLdpRentSticky(Map<String, String> data) throws Exception {
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.contactCTARedDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		MsiteContactpage.postContactHandle();

		
		String cardID2 = contact.extractSrpCards(1);
		MsiteContactpage.openSrpCard(cardID2);
		MsiteContactpage.LDPContactAgentBuilderClick();
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().equalsIgnoreCase("WAP"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().equalsIgnoreCase("PropertyDetails_Rent_Call_bt_Contact_Agent"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
	}
	
	
	
	@Test(priority = 17, description = "Validate Contact on SRP - Request photos", 
			testName = "TC_17", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyRentSrpRequestPhotos(Map<String, String> data) throws Exception {
		
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(1);
		MsiteContactpage.contactCTARedDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		MsiteContactpage.postContactHandle();
		Thread.sleep(2000);
		
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType("Owners"); 
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		

		String cardID2 =MsiteContactpage.extractSrpCardsImage(0,2);
				
		MsiteContactpage.openSrpCard(cardID2);
		MsiteContactpage.requestPhotoLdpClick();
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().equalsIgnoreCase("WAP"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().equalsIgnoreCase("property_for_Rent_Request Photos_RevampSRP_bt_Request_Photos"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
	}
	
	
	@Test(priority = 18, description = "Validate Contact on LDP -photogallery - Contact now CTA", 
			testName = "TC_18", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyLdpRentPhotoGallery(Map<String, String> data) throws Exception {
		
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(1);
		MsiteContactpage.contactCTARedDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		MsiteContactpage.postContactHandle();
		Thread.sleep(2000);
		
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType("Owners"); 
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		

		String cardID2 =MsiteContactpage.extractSrpCardsImage(0,1);
				
		MsiteContactpage.openSrpCard(cardID2);
		MsiteContactpage.photoGalleryLdpClick();
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().equalsIgnoreCase("WAP"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().equalsIgnoreCase("PropertyDetails_Rent_Call_Icon_bt_Contact_Owner"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
	}
	
	
	@Test(priority = 19, description = "Validate Contact on SRP - Get Phone no.", 
			testName = "TC_19", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifySrpRentGetPhone(Map<String, String> data) throws Exception {
		
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(1);
		MsiteContactpage.contactCTARedDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		MsiteContactpage.postContactHandle();

		String cardID2 = MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.srpCardGetPhoneNoDynamicClick(cardID2);
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().equalsIgnoreCase("WAP"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().equalsIgnoreCase("property_for_Rent_Get Phone No._RevampSRP_bt_Get_Phone_No."),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
	}
	
	
	@Test(priority = 20, description = "Validate Contact on LDP- Get Phone no.", 
			testName = "TC_20", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyLdpRentGetPhone(Map<String, String> data) throws Exception {
		
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.contactCTARedDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		MsiteContactpage.postContactHandle();

		
		String cardID2 = contact.extractSrpCards(1);
		MsiteContactpage.openSrpCard(cardID2);
		
		MsiteContactpage.LDPGetPhoneNo();
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().equalsIgnoreCase("WAP"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().equalsIgnoreCase("PropertyDetails_Rent_viewMaskedContact_bt_Get_Phone_No."),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
	}
	
	@Test(priority = 21, description = "Validate Contact on LDP- Get Phone no.", 
			testName = "TC_21", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifycontactAgent21(Map<String, String> data) throws Exception {
		
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.contactCTARedDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		MsiteContactpage.postContactHandle();

		
		String cardID2 = contact.extractSrpCards(1);
		MsiteContactpage.openSrpCard(cardID2);
		
		MsiteContactpage.LDPGetPhoneNo();
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().equalsIgnoreCase("WAP"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().equalsIgnoreCase("PropertyDetails_Rent_viewMaskedContact_bt_Get_Phone_No."),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
	}
	
	
	@Test(priority = 22, description = "Validate One click on new homes PDP - Download brochure icon", 
			testName = "TC_22", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyNewHomesPdp(Map<String, String> data) throws Exception {
		
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.contactCTARedDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		MsiteContactpage.postContactHandle();

		MsiteContactpage.openMagicHomesSrpCard();
		MsiteContactpage.clickMagicHomeSrpCTA();
		Thread.sleep(2000);
		MsiteContactpage.magicHomePdpBrochureClick();
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains(
				"WAP_projectdetailpage_NH_PDP_project contact_about project_Brochure_2_12_Internal Search__one_click_20521"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString()
				.contains("ProjectDetailWAP_NH_PDP_Brochure_one_click_bt_Brochure"), "SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
	}
	
	@Test(priority = 23, description = "Validate Fresh Contact on Newhomes SRP-Contact Seller", 
			testName = "TC_23", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyMagicHomes(Map<String, String> data) throws Exception {
		
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.contactCTARedDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		MsiteContactpage.postContactHandle();

		MsiteContactpage.clickMagicHomeSrpCTA();
		
		MsiteContactpage.magicHomeSRPContactClick();
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().
				contains("WAP_new homes projectsearchpage_Internal Search_projectLeadShared_20521"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().
				contains("New homes project srp_projectContact_main srp_Contact Seller_bt_Contact_Seller"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
	}
	
	
	@Test(priority = 24, description = "Validate One click on new homes PDP - Download brochure icon", 
			testName = "TC_24", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyNewHomesPdpDownloadBrochure(Map<String, String> data) throws Exception {
		
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.contactCTARedDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		MsiteContactpage.postContactHandle();

		MsiteContactpage.clickMagicHomeSrpCTA();
		MsiteContactpage.openMagicHomesSrpCard();
		
		Thread.sleep(2000);
		MsiteContactpage.magicHomePdpBrochureClick();
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains(
				"WAP_projectdetailpage_NH_PDP_project contact_about project_Brochure_2_12_Internal Search__one_click_20521"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString()
				.contains("ProjectDetailWAP_NH_PDP_Brochure_one_click_bt_Brochure"), "SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
	}
	
	
	@Test(priority = 25, description = "Validate Fresh contact on new homes PDP - Contact builder CTA", 
			testName = "TC_25", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyNewHomesPdpFresh(Map<String, String> data) throws Exception {
		
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		
		MsiteContactpage.clickMagicHomeSrpCTA();
		MsiteContactpage.magicHomesSrpCBuilderClickandOpen();
		
		Thread.sleep(2000);
		MsiteContactpage.magicHomePdpContactClick();
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		MsiteContactpage.postContactHandle();

		Thread.sleep(2000);
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains(
				"WAP_projectdetailpage_NH_PDP_project contact_about project_Contact Builder_2_8_Internal Search__20521"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString()
				.contains("ProjectDetailWAP_NH_PDP_Contact Builder_one_click_bt_Contact_Builder"), "SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("SBMPRJRFNUM"), "SBMPRJRFNUM value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
	}
	
	
	@Test(priority = 26, description = "Validate contact on property section -  PDP ", 
			testName = "TC_26", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyNewHomesPropSection(Map<String, String> data) throws Exception {
		
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		
		MsiteContactpage.clickMagicHomeSrpCTA();
		MsiteContactpage.magicHomesSrpCBuilderClickandOpen();
		
		Thread.sleep(2000);
		MsiteContactpage.magicHomePdpContactClick();
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		MsiteContactpage.postContactHandle();

		Thread.sleep(2000);
		MsiteContactpage.clickMbLogo();
	
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains(
				"WAP_projectdetailpage_NH_PDP_project contact_about project_Contact Builder_2_8_Internal Search__20521"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString()
				.contains("ProjectDetailWAP_NH_PDP_Contact Builder_one_click_bt_Contact_Builder"), "SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("SBMPRJRFNUM"), "SBMPRJRFNUM value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
	}
	
	
	
	@Test(priority = 27, description = "Buy case - Validate the Get Phone No. CTA journey on SRP", 
			testName = "TC_27", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyPdptoSrp(Map<String, String> data) throws Exception {
		
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		
		MsiteContactpage.clickMagicHomeSrpCTA();
		MsiteContactpage.magicHomesSrpCBuilderClickandOpen();
		
		Thread.sleep(2000);
		MsiteContactpage.magicHomePdpContactClick();
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		MsiteContactpage.postContactHandle();

		Thread.sleep(2000);
		MsiteContactpage.clickMbLogo();
	
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
	
		
		String cardID2 = MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.srpCardGetPhoneNoDynamicClick(cardID2);

		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("WAP"),"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().contains("property_for_Sale_Get Phone No._RevampSRP_bt_Get_Phone_No."));
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"SbmdmobileVerified value mismatch");
		softAssert.assertAll();
		
	}
	
	
	
	@Test(priority = 29, description = "Validate One click on new homes PDP - Download brochure icon", 
			testName = "TC_29", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyPdpInactive(Map<String, String> data) throws Exception {
		
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		
		MsiteContactpage.clickMagicHomeSrpCTA();
		MsiteContactpage.magicHomesSrpCBuilderClickandOpen();
		
		Thread.sleep(2000);
		MsiteContactpage.magicHomePdpContactClick();
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		MsiteContactpage.postContactHandle();

		Thread.sleep(2000);
		MsiteContactpage.magicHomesSrpCBuilderClickandOpen();
	
		MsiteContactpage.magicHomePdpBrochureClick();
	

		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("WAP_projectdetailpage_NH_PDP_project contact_about project_Brochure_2_12_Internal Search__one_click_20521"));
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().contains("ProjectDetailWAP_NH_PDP_Brochure_one_click_bt_Brochure"));
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("N"),"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("SBMPRJRFNUM"), "SBMPRJRFNUM value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("N"),
				"SbmdmobileVerified value mismatch");
		softAssert.assertAll();
		
	}
	
	
	
	@Test(priority = 32, description = "Buy case Validate topmatch contact - Yes, connect me ", 
			testName = "TC_32", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyTopMatchYes(Map<String, String> data) throws Exception {
		
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.contactCTARedDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		MsiteContactpage.postContactHandle();
		Thread.sleep(3000);
		MsiteContactpage.LDPGetPhoneNo();
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		
		
		
		MsiteContactpage.postContactHandleWithoutTopmMatchCTAback();
	
		MsiteContactpage.topMatchCardClick("Yes");
		Thread.sleep(2000);
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().equalsIgnoreCase("property_Detail_wap_top_matches"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().equalsIgnoreCase("AC-PROPERTY_TOP_MATCHES_Sds_LDP"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
	}
	
	
	@Test(priority = 33, description = "Buy case-Validate the Contact Agent CTA journey on SRP for a new user", 
			testName = "TC_33", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifycontactAgent33(Map<String, String> data) throws Exception {
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.contactCTARedDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		MsiteContactpage.postContactHandle();
		Thread.sleep(3000);
		MsiteContactpage.LDPGetPhoneNo();
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		
		
		
		MsiteContactpage.postContactHandleWithoutTopmMatchCTAback();
	
		MsiteContactpage.topMatchCardClick("No");
		Thread.sleep(2000);
		
		// no assertions as no entry is passed on marking NO to topMatch card
		
	}
	
	
	@Test(priority = 34, description = "Rent case Validate topmatch contact - Yes, connect me ", 
			testName = "TC_34", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyRentTopMatchYes(Map<String, String> data) throws Exception {
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.srpCardGetPhoneNoDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		
		MsiteContactpage.postContactHandleWithoutTopmMatchCTAback();
	
		MsiteContactpage.topMatchCardClick("Yes");
		Thread.sleep(2000);
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().equalsIgnoreCase("property_Search_wap_top_matches"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().equalsIgnoreCase("AA-PROPERTY_TOP_MATCHES_SRCH_SRP"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
	}
	
	@Test(priority = 35, description = "Rent case Validate topmatch contact - not interested CTA", 
			testName = "TC_35", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyTopMatchRentNo(Map<String, String> data) throws Exception {
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.srpCardGetPhoneNoDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		
		MsiteContactpage.postContactHandleWithoutTopmMatchCTAback();
	
		MsiteContactpage.topMatchCardClick("Yes");
		Thread.sleep(2000);
		// no assertions as no entry is passed on marking NO to topMatch card
	
	}

	@Test(priority = 36, description = "Rent case Validate topmatch contact - Yes, connect me ", 
			testName = "TC_36", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyRentLdpTopMatchYes(Map<String, String> data) throws Exception {
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.contactCTARedDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		MsiteContactpage.postContactHandle();
		Thread.sleep(3000);
		MsiteContactpage.LDPGetPhoneNo();
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		
		
		
		MsiteContactpage.postContactHandleWithoutTopmMatchCTAback();
	
		MsiteContactpage.topMatchCardClick("Yes");
		Thread.sleep(2000);
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().equalsIgnoreCase("property_Search_wap_top_matches"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().equalsIgnoreCase("AA-PROPERTY_TOP_MATCHES_SRCH_SRP"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
	}
	
	

	@Test(priority = 37, description = "Rent case Validate topmatch contact - not interested CTA", 
			testName = "TC_37", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyRentLdpTopMatchNo(Map<String, String> data) throws Exception {
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.contactCTARedDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		MsiteContactpage.postContactHandle();
		Thread.sleep(3000);
		MsiteContactpage.LDPGetPhoneNo();
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		
		
		
		MsiteContactpage.postContactHandleWithoutTopmMatchCTAback();
	
		MsiteContactpage.topMatchCardClick("No");
		Thread.sleep(2000);
		
		// no assertions as no entry is passed on marking NO to topMatch card
		
	}
	
	
	@Test(priority = 38, description = "Buy case Validate topmatch contact - Yes, connect me ", 
			testName = "TC_38", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifySrpYesTopMatch(Map<String, String> data) throws Exception {
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.srpCardGetPhoneNoDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		
		MsiteContactpage.postContactHandleWithoutTopmMatchCTAback();
	
		MsiteContactpage.topMatchCardClick("Yes");
		Thread.sleep(2000);
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().equalsIgnoreCase("property_Search_wap_top_matches"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().equalsIgnoreCase("AA-PROPERTY_TOP_MATCHES_SRCH_SRP"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
	}
	
	@Test(priority = 39, description = "Buy case Validate topmatch contact - not interested CTA", 
			testName = "TC_39", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifySrpNoTopMatch(Map<String, String> data) throws Exception {
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.srpCardGetPhoneNoDynamicClick(cardID);
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		
		MsiteContactpage.postContactHandleWithoutTopmMatchCTAback();
	
		MsiteContactpage.topMatchCardClick("Yes");
		Thread.sleep(2000);
		
		// no assertions as no entry is passed on marking NO to topMatch card
	}
	
	
	
	@Test(priority = 40, description = "Validate Topmatch card  click", 
			testName = "TC_40", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyTopMatchCard(Map<String, String> data) throws Exception {
		
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.srpCardGetPhoneNoDynamicClick(cardID);
		
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		
		MsiteContactpage.postContactHandleWithoutTopmMatchCTAback();
		
		MsiteContactpage.openTopMatchCard();		

		MsiteContactpage.LDPGetPhoneNo();
	
		
		Thread.sleep(2000);
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().equalsIgnoreCase("WAP"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().equalsIgnoreCase("property_for_Sale_Get Phone No._RevampSRP_bt_Get_Phone_No."),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
	}
	
	
	

	@Test(priority = 41, description = "Validate Topmatch card  click	Buy LDP", testName = "TC_41", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyTopMatch(Map<String, String> data) throws Exception {
		
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID = contact.extractSrpCards(1);
		MsiteContactpage.openSrpCard(cardID);
		MsiteContactpage.LDPContactAgentBuilderClick();
		
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		
		MsiteContactpage.postContactHandleWithoutTopmMatchCTAback();
		
		MsiteContactpage.openTopMatchCard();		

		MsiteContactpage.LDPGetPhoneNo();
	
		
		Thread.sleep(2000);
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().equalsIgnoreCase("WAP"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().equalsIgnoreCase("PropertyDetails_Sale_viewMaskedContact_bt_Get_Phone_No."),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
	}
	
	
	@Test(priority = 42, description = "Validate Topmatch card  click	Rent SRP", 
			testName = "TC_42", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyTopMatchCardRentSrp(Map<String, String> data) throws Exception {
		
		MsiteHomepage.moveToHomePageRentTab();
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID =MsiteContactpage.extractSrpCards(0);
		MsiteContactpage.srpCardGetPhoneNoDynamicClick(cardID);
		
		MsiteContactpage.LDPContactAgentBuilderClick();
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		
		MsiteContactpage.postContactHandleWithoutTopmMatchCTAback();
		
		MsiteContactpage.openTopMatchCard();		

		MsiteContactpage.LDPGetPhoneNo();
	
		
		Thread.sleep(2000);
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().equalsIgnoreCase("WAP"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().equalsIgnoreCase("property_for_Rent_Contact Agent_RevampSRP_bt_Contact_Agent"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
	}
	

	@Test(priority = 43, description = "Validate Topmatch card  click	Rent LDP", 
			testName = "TC_43", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyTopmacthRentLdp(Map<String, String> data) throws Exception {
		
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID = contact.extractSrpCards(1);
		MsiteContactpage.openSrpCard(cardID);
		MsiteContactpage.LDPContactAgentBuilderClick();
		
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		
		MsiteContactpage.postContactHandleWithoutTopmMatchCTAback();
		
		MsiteContactpage.openTopMatchCard();		

		MsiteContactpage.LDPGetPhoneNo();
		
		Thread.sleep(2000);
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().equalsIgnoreCase("WAP"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().equalsIgnoreCase("PropertyDetails_Rent_Call_bt_Contact_Agent"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
	}
	
	
	@Test(priority = 44, description = "Validate Topmatch card count after contact	Buy SRP", 
			testName = "TC_44", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class 
			)
	public void verifyTopMatchCount(Map<String, String> data) throws Exception {
		
		MsiteHomepage.searchOnMsite(data.get("CityName"));
		MsiteHomepage.openSearchScreenFromSrp();
		MsiteHomepage.advanceFilterButtonClick();
		MsiteHomepage.selectUserType(data.get("UserType"));
		MsiteHomepage.viewSearchResultClick();
		Thread.sleep(2000);
		
		String cardID = contact.extractSrpCards(1);
		MsiteContactpage.openSrpCard(cardID);
		MsiteContactpage.LDPContactAgentBuilderClick();
		
		MsiteContactpage.registerOnMBCTA();
		MsiteContactpage.contactPopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		
		MsiteContactpage.fetchandSubmitOTP(data.get("Mobile"));
		
		MsiteContactpage.postContactHandleWithoutTopmMatchCTAback();
			
		softAssert.assertTrue(MsiteContactpage.getTopMatchCardCount()>0,"top match count mismatch");
		Thread.sleep(2000);
		
	
		
	}
	
	
}