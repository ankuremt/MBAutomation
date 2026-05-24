package search_testcases;


import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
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
import utils.DBQueryUtils;
import utils.DBUtilsUpdated;

import java.util.Map;

/**
 * ContactTest - contains UI contact flow and DB validation test
 */
@Listeners(TestListener.class)
public class ContactTest extends TestBase implements TestListener.WebDriverProvider {

	private ContactPage contact;
	private Homepage homepage;
	private Mb_SRP mbsrp;
	private MbLdp ldpPage;
	private String environment;

	public ContactTest() {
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
		super.setup("web");
		 contact = new ContactPage(driver, environment);
		homepage = new Homepage(driver);
		mbsrp = new WebSrp(driver);
		//mbldp = new MbLdp(driver);
		 ldpPage = new LdpBuy(driver);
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
	  
	  public void tearDown()
	  {   
		 
		  if (driver != null) 
			  driver.quit(); 
		  
	  }
	 

	@Test(priority = 1, description = "Buy case-Validate the Contact Agent CTA journey on SRP for a new user", testName = "TC_01", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifycontactAgent(Map<String, String> data) throws Exception {

		homepage.search(data.get("CityName"), data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
	//	mbsrp.budgetFilter(environment, environment)
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(4);

		contact.contactCTARedDynamicClick(cardID);

		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));

		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("propertySearch"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().contains("AA-Contact_bt_Contact_Agent"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();

	}

	@Test(priority = 2, description = "Buy case - Validate the Check Availability CTA journey on SRP for a new user", testName = "TC_02", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifygetPhoneAgent(Map<String, String> data) throws Exception {
		homepage.search(data.get("CityName"), data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(1);

		contact.contactCTARedDynamicClick(cardID);

		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		String sbmrfnum1 = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("FIRST SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum1);
		
		TestUtil.navigateBrowser("refresh", driver);

		String cardID2 = contact.extractSrpCards(0);
	
		mbsrp.filterPostedBy("owner");
		contact.checkAvailabilityDynamicClick(cardID2);
		
	
	Thread.sleep(5000);
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("LATEST SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("propertySearch"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().contains("AA-Contact_bt_Contact_Agent"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();

	}

	@Test(priority = 3, description = "Buy case - Validate the Contact owner CTA journey on SRP for a new user", testName = "TC_03", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyContactOwner(Map<String, String> data) throws Exception {
		homepage.search(data.get("CityName"), data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(2);

		contact.contactCTARedDynamicClick(cardID);

		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		TestUtil.navigateBrowser("refresh", driver);
		mbsrp.filterPostedBy(data.get("UserType"));
		String cardID2 = contact.extractSrpCards(1);
		contact.contactCTARedDynamicClick(cardID2);
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("propertySearch"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().contains("AA-Contact_bt_Contact_Owner"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();

	}

	@Test(priority = 4, description = "Perform SRP page Photo gallery contact", testName = "TC_04", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)

	public void verifycontactLDP(Map<String, String> data) throws Exception {

		homepage.search(data.get("CityName"), data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(1);

		contact.contactCTARedDynamicClick(cardID);

		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));

		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);

		contact.photogalleryClickSRP(); // to open
		contact.openPhotoGallery(); // click


		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("propertySearch"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().contains("AA-Contact_Photo_Gallery_bt_Contact_Agent"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
	}

	@Test(priority = 5, description = "Buy case - Validate the Contact owner CTA journey on SRP for a new user", testName = "TC_05", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifySRPtoLDPContactAgent(Map<String, String> data) throws Exception {
		homepage.search(data.get("CityName"), data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(4);
		contact.contactCTARedDynamicClick(cardID);
		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		TestUtil.navigateBrowser("refresh", driver);
		
		TestUtil.waitForPageToLoad(driver);
		mbsrp.filterPostedBy(data.get("UserType"));
		String cardID2 = contact.extractSrpCards(2);
		contact.openSrpCard(cardID2);
		
		TabSwitch.tabswitchchild();
		contact.LDPContactAgentClick();
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("property_Details"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().contains("AC-Main-Contact-B_bt_Contact_Agent"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();

	}

	@Test(priority = 6, description = "Buy case- Validate one click on LDP - CTA Get Phone no", testName = "TC_06", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifySRPtoLDPgetPhoneNoAgent(Map<String, String> data) throws Exception {
		homepage.search(data.get("CityName"), data.get("UserType"));
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(4);
		contact.contactCTARedDynamicClick(cardID);
		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		mbsrp.filterPostedBy(data.get("UserType"));
		String cardID2 = contact.extractSrpCards(2);
		contact.openSrpCard(cardID2);
		TabSwitch.tabswitchchild();

		contact.LDPGetPhoneNo();
		
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("property_Details"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().contains("AC-Main-Contact-Get Phone No_bt_Get_Phone_No."),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
	}

	
	@Test(priority = 7, description = "Buy case- Validate one click on LDP - CTA Contact Owner", testName = "TC_07", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifySRPtoLDPContactOwner(Map<String, String> data) throws Exception {
		homepage.search(data.get("CityName"), data.get("UserType"));
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(4);
		contact.contactCTARedDynamicClick(cardID);
		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID2 = contact.extractSrpCards(1);
		contact.openSrpCard(cardID2);
		TabSwitch.tabswitchchild();
		contact.LDPContactOwnerClick();
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("property_Details"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().contains("AC-Main-Contact-B_bt_Contact_Owner"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
	}
	
	@Test(priority = 8, description = "Validate one click on New Homes SRP - Contact Seller CTA from LDP", testName = "TC_08", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifySRPtoMagicHomesSRP(Map<String, String> data) throws Exception {
		homepage.search(data.get("CityName"), data.get("UserType"));
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(2);
		contact.contactCTARedDynamicClick(cardID);
		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile")); // Thread.sleep(3000);
		TestUtil.navigateBrowser("refresh", driver);
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(1000);
		mbsrp.openMagicHomesTab();
		Thread.sleep(2000);
		contact.magicHomeSRPCTAClick();
		Thread.sleep(2000);
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("Web_new homes projectsearchpage_Internal Search_one_click"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().contains("BA-new homes projectsearchpage_main srp_Contact Seller_one_click"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertEquals(sbmData.get("sbmprjrfnum"), "SBMPRJRFNUM value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();

	}

	@Test(enabled=false,priority = 9, description = "Validate one click on New Homes SRP - View Phone no. CTA for new Homes SRP itself", testName = "TC_09", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifySRPtoMagicHomesSRPNewPhoneNo(Map<String, String> data) throws Exception {
		homepage.search(data.get("CityName"), data.get("UserType"));
		mbsrp.openMagicHomesTab();
		TestUtil.waitForPageToLoad(driver);
		contact.magicHomeViewPhoneNoClick();
		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(1000);
		contact.magicHomeViewPhoneNoClick();
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum );
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);
		reportLogger.info(
			    "SBMRFNUM generated using "
			    + data.get("Mobile")
			    + " is : "
			    + sbmrfnum
			    + " | Exfield2 : "
			    + sbmData.get("Exfield2")
			    + " | SBMDINTERFACE : "
			    + sbmData.get("SBMDINTERFACE")
			);
		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("Web_new homes projectsearchpage_Internal Search_one_click_projectLeadShared_20519"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().contains("BA-new homes projectsearchpage_main srp_View Phone No._one_click_bt_View_Phone_No."),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmprjrfnum"), "SBMPRJRFNUM value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();

	}
	
	@Test(enabled=false,priority = 10, description = "Validate one click on PDP from magicHome SRP primary CTA", testName = "TC_10", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyMagicHomesSRPtoPDP(Map<String, String> data) throws Exception {
		homepage.search(data.get("CityName"), data.get("UserType"));
		mbsrp.openMagicHomesTab();
		TestUtil.waitForPageToLoad(driver);
		contact.magicHomeViewPhoneNoClick();
		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		TestUtil.navigateBrowser("refresh", driver);
		Thread.sleep(3000);
		TestUtil.waitForPageToLoad(driver);
		contact.magicHomeSRPCardClick();
		TabSwitch.switchToChildTab();
		contact.pDPprimaryCTAClick();

		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("Web_projectdetailpage_NH_PDP_project contact_photo gallary_Contact Seller_1_5_Internal Search_newhomes__one_click"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().contains("BC-ProjectDetail-WEB_NH_PDP_Contact Seller_one_click"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmprjrfnum"), "SBMPRJRFNUM value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
		
	}

	@Test(priority = 11, description = "Validate one click on PDP RHS CTA from magicHome SRP ", testName = "TC_11", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyMagicHomesSRPtoPDPRHSCTA(Map<String, String> data) throws Exception {
		homepage.search(data.get("CityName"), data.get("UserType"));
		mbsrp.openMagicHomesTab();
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(3000);
		contact.magicHomeViewPhoneNoClick();
		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		TestUtil.navigateBrowser("refresh", driver);
		Thread.sleep(3000);
		contact.magicHomeSRPCardClick();
		Thread.sleep(5000);	
		
		contact.pDPRHSCTAClick();
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("Web_projectdetailpage_nh_pdp_project contact_rhs_Get Contact Details"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().contains("BC-ProjectDetail-RHS-Contact-B"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmprjrfnum"), "SBMPRJRFNUM value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		

	}
	
	@Test(priority = 12, description = "Validate one click on PDP photgallery from magicHome SRP", testName = "TC_12", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyMagicHomesSRPtoPDPphotgallery(Map<String, String> data) throws Exception {
		homepage.search(data.get("CityName"), data.get("UserType"));
		mbsrp.openMagicHomesTab();
		TestUtil.waitForPageToLoad(driver);
		contact.magicHomeViewPhoneNoClick();
		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		TestUtil.navigateBrowser("refresh", driver);
		Thread.sleep(3000);
		contact.magicHomeSRPCardClick();
		contact.photogalleryClickPDP();

		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("Web_projectdetailpage_NH_PDP_project contact_photo gallary_Contact Seller_1_5_Internal Search_newhomes__one_click"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().contains("BC-ProjectDetail-WEB_NH_PDP_Contact Seller_one_click"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmprjrfnum"), "SBMPRJRFNUM value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
		
		
	}
	
	@Test(priority = 13, description = "Buy case - Validate one click on SRP - Contact builder CTA", testName = "TC_13", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifySRPContactBuilder(Map<String, String> data) throws Exception {
		homepage.search(data.get("CityName"), data.get("UserType"));
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(4);
		contact.contactCTARedDynamicClick(cardID);
		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		String sbmrfnum1 = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum1);
		contact.topMatchesBack();
		TestUtil.navigateBrowser("refresh", driver);
		mbsrp.filterPostedBy(data.get("UserType"));
		String cardID1 = contact.extractSrpCards(2);
		contact.contactCTARedDynamicClick(cardID1);
		//String cardID2 = contact.extractSrpCards(2);
		//contact.srpCardGetPhoneNoDynamicClick(cardID2);
		
		Thread.sleep(10000);
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);
		System.out.println("SBMRFNUM :: " + sbmrfnum);

		System.out.println("Actual Exfield2 :: ["
		        + sbmData.get("Exfield2") + "]");

		System.out.println("Actual SBMDINTERFACE :: ["
		        + sbmData.get("SBMDINTERFACE") + "]");

		
		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("propertySearch"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().contains("AA-Contact_bt_Contact_Builder"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		//softAssert.assertNotNull(sbmData.get("sbmprjrfnum"), "SBMPRJRFNUM value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();

	}

	@Test(priority = 14, description = "Buy case- Validate one click on LDP - CTA Contact Agent", testName = "TC_14", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyLDPContactAgentPhotoGallery(Map<String, String> data) throws Exception {
		homepage.search(data.get("CityName"), data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(3);
		contact.openSrpCard(cardID);
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		contact.photogalleryClickLDP();
		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);
		reportLogger.info(
			    "SBMRFNUM generated using "
			    + data.get("Mobile")
			    + " is : "
			    + sbmrfnum
			    + " | Exfield2 : "
			    + sbmData.get("Exfield2")
			    + " | SBMDINTERFACE : "
			    + sbmData.get("SBMDINTERFACE")
			);
		
		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("property_Details"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().contains("AC-propertycontact_propertydetail_property photos_centre_Sign Up Now_bt_Sign_Up_Now"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		

	}

	@Test(priority = 15, description = "Buy case - Validate the Get Phone No. CTA journey on SRP for a new user from LDP photogallery", testName = "TC_15", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyLDPtoSRPContactAgentGetPhoneNo(Map<String, String> data) throws Exception {
		homepage.search(data.get("CityName"), data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(2);
		TabSwitch.setMainWindowHandle();
		contact.openSrpCard(cardID);
		TabSwitch.switchToChildTab();
		TestUtil.waitForPageToLoad(driver);
		contact.photogalleryClickLDP();
		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		String sbmrfnum1 = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum1);
		TabSwitch.switchToMainWindow();
		String cardID2 = contact.extractSrpCards(3);
		contact.srpCardGetPhoneNoDynamicClick(cardID2);
		Thread.sleep(5000);
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);
		reportLogger.info(
			    "SBMRFNUM generated using "
			    + data.get("Mobile")
			    + " is : "
			    + sbmrfnum
			    + " | Exfield2 : "
			    + sbmData.get("Exfield2")
			    + " | SBMDINTERFACE : "
			    + sbmData.get("SBMDINTERFACE")
			);
		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("propertySearch"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().contains("AA-Phone_bt_Get_Phone_No."),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
	}

	@Test(priority = 16, description = "Buy case - Validate the Get Phone No. CTA journey on SRP for a new user", testName = "TC_16", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifySRPContactOwnerGetPhoneNo(Map<String, String> data) throws Exception {
		homepage.search(data.get("CityName"), data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(1);
		TabSwitch.setMainWindowHandle();
		contact.openSrpCard(cardID);
		TabSwitch.switchToChildTab();
		TestUtil.waitForPageToLoad(driver);
		contact.photogalleryClickLDP();
		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		TabSwitch.switchToMainWindow();
		String cardID2 = contact.extractSrpCards(2);
		contact.contactCTARedDynamicClick(cardID2);

		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);
		
		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("propertySearch"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().contains("AA-Contact_bt_Contact_Owner"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
		
	}
	
	  @Test(priority = 17, description = "Perform one click on Photo gallery  from SRP page",testName = "TC_17", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)

	    public void verifOneClickPhtoGalleycontactSRP(Map<String, String> data) throws Exception {

		  	homepage.search(data.get("CityName"), data.get("UserType"));
			mbsrp.filterPostedBy(data.get("UserType"));
			TestUtil.waitForPageToLoad(driver);
			String cardID = contact.extractSrpCards(4);
			contact.contactCTARedDynamicClick(cardID);
			
			contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
			contact.fetchandSubmitOTP(data.get("Mobile"));
			TestUtil.navigateBrowser("refresh", driver);
			mbsrp.filterPostedBy(data.get("UserType"));
			Thread.sleep(3000);
			contact.photogalleryClickSRP();            
			contact.openPhotoGallery();

			String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
			reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
			Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);
			
			softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("propertySearch"),
					"Exfield2 value mismatch");
			softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().contains("AA-Contact_Photo_Gallery_bt_Contact_Agent"),
					"SBMDINTERFACE value mismatch");
			softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
					"sbmisActive value mismatch");
			softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
			softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
					"Sbmdmobileverified value mismatch");
			softAssert.assertAll();
	  }


	@Test(priority = 18, description = "Buy case- Validate one click on LDP - CTA Get Phone no", testName = "TC_18", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyLDPGetPhoneNoAgent(Map<String, String> data) throws Exception {

		homepage.search(data.get("CityName"), data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(4);
		TabSwitch.setMainWindowHandle();
		contact.openSrpCard(cardID);
		TabSwitch.switchToChildTab();
		TestUtil.waitForPageToLoad(driver);
		contact.photogalleryClickLDP();
		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		Thread.sleep(2000);
		TestUtil.navigateBrowser("close", driver);
		TabSwitch.switchToMainWindow();
		TestUtil.navigateBrowser("refresh", driver);
		mbsrp.filterPostedBy(data.get("UserType"));
		

		String cardID2 = contact.extractSrpCards(5);

		contact.openSrpCard(cardID2);

		TabSwitch.switchToChildTab();
		contact.LDPGetPhoneNoRHSClick();
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);
		
		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("property_Details"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().contains("AC-RHS-Contact-B_bt_Get_Phone_No."),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();

	}

	@Test(priority = 19, description = "Buy case- Validate one click on LDP - CTA Contact Owner", testName = "TC_19", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyLDPGetPhoneNoOwner(Map<String, String> data) throws Exception {

		homepage.search(data.get("CityName"), data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(2);
		TabSwitch.setMainWindowHandle();
		contact.openSrpCard(cardID);
		TabSwitch.switchToChildTab();
		TestUtil.waitForPageToLoad(driver);
		contact.photogalleryClickLDP();
		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		Thread.sleep(2000);
		TestUtil.navigateBrowser("close", driver);
		TabSwitch.switchToMainWindow();
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		mbsrp.filterPostedBy("owner");
		String cardID2 = contact.extractSrpCards(1);

		contact.openSrpCard(cardID2);

		TabSwitch.switchToChildTab();
		contact.LDPContactOwnerClick();
		
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);
		
		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("property_Details"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().contains("AC-Main-Contact-B_bt_Contact_Owner"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();

	}
	
	@Test(priority = 20, description = "One Click contact on  magicHome SRP on VIewPhoneNo CTA from LDP", testName = "TC_20", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyMagicHomesSRPCTA(Map<String, String> data) throws Exception {
		
		
		homepage.search(data.get("CityName"), data.get("UserType"));
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(2);
		contact.contactCTARedDynamicClick(cardID);
		//contact.LDPContactOwnerClick();
		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile")); // Thread.sleep(3000);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(1000);
		mbsrp.openMagicHomesTab();
		contact.magicHomeSRPCTAClick();
		Thread.sleep(5000);
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);
		
		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("Web_new homes projectsearchpage_Internal Search_one_click"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().equalsIgnoreCase("BA-new homes projectsearchpage_main srp_Contact Seller_one_click_bt_Contact_Seller"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		//softAssert.assertNotNull(sbmData.get("sbmprjrfnum"), "SBMPRJRFNUM value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		

		
	}
	
	@Test(enabled=false,priority = 21, description = "Validate one click contact on  magicHome SRP on VIewPhoneNo CTA form magic srp", testName = "TC_21", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyOneClickPDPRHSCTAfromMagicHomesSRP(Map<String, String> data) throws Exception {
		homepage.search(data.get("CityName"), data.get("UserType"));
		mbsrp.openMagicHomesTab();
		TestUtil.waitForPageToLoad(driver);
		contact.magicHomeViewPhoneNoClick();
		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		TestUtil.navigateBrowser("refresh", driver);
		contact.magicHomeViewPhoneNoClick();
	}
	
	@Test(enabled=false,priority = 22, description = "Validate one click click contact on PDP seller CTA from  ", testName = "TC_22", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyOneClickPDPprimaryConactCTAfrommagicSRP(Map<String, String> data) throws Exception {
		homepage.search(data.get("CityName"), data.get("UserType"));
		mbsrp.openMagicHomesTab();
		TestUtil.waitForPageToLoad(driver);
		contact.magicHomeSRPCTAOneClick();
		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		TestUtil.navigateBrowser("refresh", driver);
		contact.magicHomeSRPCardClick();
		contact.pDPprimaryCTAClick();

	}

	@Test(enabled=false,priority = 23, description = "Validate one click click contact on PDP seller CTA on VIewPhoneNo CTA ", testName = "TC_23", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyOneClickPDPprimaryConactCTA(Map<String, String> data) throws Exception {
		homepage.search(data.get("CityName"), data.get("UserType"));
		mbsrp.openMagicHomesTab();
		TestUtil.waitForPageToLoad(driver);
		contact.magicHomeSRPCTAOneClick();
		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		TestUtil.navigateBrowser("refresh", driver);
		contact.magicHomeSRPCardClick();
		contact.pDPRHSCTAClick();

		
	}
	
	
	@Test(enabled=false,priority = 24, description = "Validate one click on PDP photgallery from magicHome SRP", testName = "TC_24", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyOneClickPDPphotgalleryfromMagcicSRP(Map<String, String> data) throws Exception {
		homepage.search(data.get("CityName"), data.get("UserType"));
		mbsrp.openMagicHomesTab();
		TestUtil.waitForPageToLoad(driver);
		contact.magicHomeViewPhoneNoClick();
		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		TestUtil.navigateBrowser("refresh", driver);
		Thread.sleep(3000);
		contact.magicHomeSRPCardClick();
		contact.openPhotoGallery();

	}
	
	@Test(priority = 25, description = "Buy Case - Validate one click on SRP - Contact builder CTA", testName = "TC_25", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyLDPtoSRPContactBuilderConverted(Map<String, String> data) throws Exception {

		homepage.search(data.get("CityName"), data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(2);
		TabSwitch.setMainWindowHandle();
		contact.openSrpCard(cardID);
		TabSwitch.switchToChildTab();
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(10000);
		contact.photogalleryClickLDP();
		Thread.sleep(2000);
		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		Thread.sleep(2000);
		TestUtil.navigateBrowser("close", driver);
		TabSwitch.switchToMainWindow();
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		mbsrp.filterPostedBy("builder");
		String cardID2 = contact.extractSrpCards(2);

		contact.contactCTARedDynamicClick(cardID2);
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);
		
		
		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("propertySearch"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().contains("AA-Contact_bt_Contact_Builder"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
	//	softAssert.assertNotNull(sbmData.get("SBMPRJRFNUM"), "SBMPRJRFNUM value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();

	}

	@Test(enabled=false,priority = 26, description = "Validate One click on new homes PDP - Contact Seller CTA", testName = "TC_26", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyMagicHomePDP(Map<String, String> data) throws Exception {

		homepage.search(data.get("CityName"), data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		mbsrp.openMagicHomesTab();
		TabSwitch.setMainWindowHandle();
		contact.extractAndOpenMagicHomesCard(2);
		TestUtil.waitForPageToLoad(driver);
		TabSwitch.switchToChildTab();
		contact.photogalleryClickPDPNew();

		contact.contactpopup(data.get("UserType"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));

	}
	
	@Test(priority = 27, description = "Validate One click on Magic homes SRP - Contact Seller CTA", testName = "TC_27", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void VerifyOneClickOnMagichomesSRP(Map<String, String> data) throws Exception {

		
		homepage.search(data.get("CityName"), data.get("UserType"));
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(2);
		contact.contactCTARedDynamicClick(cardID);
		contact.LDPContactOwnerClick();
		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile")); // Thread.sleep(3000);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(1000);
		mbsrp.openMagicHomesTab();
		contact.magicHomeSRPCTAClick();

	}
	

	@Test(enabled=false,priority = 28, description = "Validate One click on view Phone no CTA in Magic homes SRP from Magic homes SRP itself", testName = "TC_28", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void VerifyOneClickOnMagichomesViewPhoneSRP(Map<String, String> data) throws Exception {

	homepage.search(data.get("CityName"), data.get("UserType"));
	mbsrp.openMagicHomesTab();
	TestUtil.waitForPageToLoad(driver);
	contact.magicHomeViewPhoneNoClick();
	contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
	contact.fetchandSubmitOTP(data.get("Mobile"));
	TestUtil.navigateBrowser("refresh", driver);
	TestUtil.waitForPageToLoad(driver);
	Thread.sleep(1000);
	contact.magicHomeViewPhoneNoClick();
	
	}

	@Test(priority = 29, description = "Buy Case - Validate one click on SRP - Contact builder CTA", testName = "TC_29", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyNewHomesPDPtoSRPGetPhoneNo(Map<String, String> data) throws Exception {

		homepage.search(data.get("CityName"), data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(1);
		TabSwitch.setMainWindowHandle();
		contact.openSrpCard(cardID);
		TabSwitch.switchToChildTab();
		TestUtil.waitForPageToLoad(driver);
		contact.photogalleryClickLDP();
		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		Thread.sleep(1000);
		TestUtil.navigateBrowser("close", driver);
		TabSwitch.switchToMainWindow();
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		mbsrp.filterPostedBy("builder");
		String cardID2 = contact.extractSrpCards(1);
		contact.srpCardGetPhoneNoDynamicClick(cardID2);
		
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);
		
		softAssert.assertTrue(sbmData.get("Exfield2").toString().equalsIgnoreCase("propertySearch"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().equalsIgnoreCase("AA-Phone_bt_Get_Phone_No."),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();

	}

	@Test(priority = 30, description = "Buy case - Validate the Contact owner CTA journey on SRP for a new user.", testName = "TC_30", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyNewHomesPDPtoSRPGetPhoneNoOwner(Map<String, String> data) throws Exception {

		homepage.search(data.get("CityName"), data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		mbsrp.openMagicHomesTab();
		TabSwitch.setMainWindowHandle();
		contact.extractAndOpenMagicHomesCard(1);

		TestUtil.waitForPageToLoad(driver);
	TabSwitch.tabswitchchild();
		contact.photogalleryClickPDPNew();

		contact.contactpopup(data.get("UserType"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));

		TestUtil.navigateBrowser("close", driver);
		TabSwitch.switchToMainWindow();
		TestUtil.navigateBrowser("refresh", driver);
		mbsrp.filterPostedBy("agent");
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(4);
		contact.contactCTARedDynamicClick(cardID);
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);
		
		softAssert.assertTrue(sbmData.get("Exfield2").toString().equalsIgnoreCase("propertySearch"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().equalsIgnoreCase("AA-Contact_bt_Contact_Owner"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();

	}
	
	
	@Test(enabled=false,priority = 31, description = "Validate One click on SRP photgallery from Magic homes SRP itself", testName = "TC_31", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void VerifyOneClickOnSRPPhotgalleryfromMagichomesSRP(Map<String, String> data) throws Exception {

		homepage.search(data.get("CityName"), data.get("UserType"));
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(2);
		contact.contactCTARedDynamicClick(cardID);
		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile")); // Thread.sleep(3000);
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		contact.photogalleryClickSRP();            
		contact.openPhotoGallery();
		
	
		
	}

	@Test(priority = 32, description = "Buy case- Validate one click on LDP - CTA Get Phone no.", testName = "TC_32", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyNewHomesPDPtoLDPGetPhoneNo(Map<String, String> data) throws Exception {

		homepage.search(data.get("CityName"), data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		mbsrp.openMagicHomesTab();
		TabSwitch.setMainWindowHandle();
		contact.extractAndOpenMagicHomesCard(1);

		TestUtil.waitForPageToLoad(driver);
		TabSwitch.tabswitchchild();
		contact.photogalleryClickPDPNew();

		contact.contactpopup(data.get("UserType"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));

		TestUtil.navigateBrowser("close", driver);
		TabSwitch.switchToMainWindow();

		homepage.search(data.get("CityName"), data.get("UserType")); // agent
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(4);

		contact.openSrpCard(cardID);
		TabSwitch.tabswitchchild();
		contact.LDPGetPhoneNoRHSClick();
		
		
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);
		
		softAssert.assertTrue(sbmData.get("Exfield2").toString().equalsIgnoreCase("property_Details"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().equalsIgnoreCase("AC-Main-Contact-Get Phone No_bt_Get_Phone_No."),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
	}

	@Test(priority = 33, description = "Buy case- Validate one click on LDP - CTA Contact Owner", testName = "TC_33", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyNewHomesPDPtoLDPContactOwner(Map<String, String> data) throws Exception {

		homepage.search(data.get("CityName"), data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		mbsrp.openMagicHomesTab();
		TabSwitch.setMainWindowHandle();
		contact.extractAndOpenMagicHomesCard(1);

		TestUtil.waitForPageToLoad(driver);
		TabSwitch.tabswitchchild();
		contact.photogalleryClickPDPNew();

		contact.contactpopup(data.get("UserType"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));

		TestUtil.navigateBrowser("close", driver);
		TabSwitch.switchToMainWindow();

		homepage.search(data.get("CityName"), data.get("UserType")); // agent
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(4);

		contact.openSrpCard(cardID);
		TabSwitch.tabswitchchild();

		contact.LDPContactOwnerClick();

		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);
		
		softAssert.assertTrue(sbmData.get("Exfield2").toString().equalsIgnoreCase("property_Details"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().equalsIgnoreCase("AC-Main-Contact-B_bt_Contact_Owner"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
	}
	
	
	@Test(priority = 34, description = "Validate One click on new homes PDP", testName = "TC_34", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void VerifyValidateOneClickOnNewhomesPDPfromMagichomesSRP(Map<String, String> data) throws Exception {

		homepage.search(data.get("CityName"), data.get("UserType"));
		mbsrp.openMagicHomesTab();
		TestUtil.waitForPageToLoad(driver);
		contact.magicHomeViewPhoneNoClick();
		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		TestUtil.navigateBrowser("refresh", driver);
		Thread.sleep(3000);
		contact.magicHomeSRPCardClick();
		contact.pDPprimaryCTAClick();
		
	
	}

	
	@Test(priority = 35, description = "Validate One click on new homes PDP", testName = "TC_35", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void VerifyValidateOneClickOnPDPRHSmagichomesfrommagicSRP(Map<String, String> data) throws Exception {

		homepage.search(data.get("CityName"), data.get("UserType"));
		mbsrp.openMagicHomesTab();
		TestUtil.waitForPageToLoad(driver);
		contact.magicHomeViewPhoneNoClick();
		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		TestUtil.navigateBrowser("refresh", driver);
		Thread.sleep(3000);
		contact.magicHomeSRPCardClick();
		contact.pDPRHSCTAClick();
		
	
	}
	
	@Test(priority = 36, description = "Buy Case - Validate one click on SRP - Contact builder CTA", testName = "TC_36", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyNewHomesPDPtoSRPContactBuilder(Map<String, String> data) throws Exception {

		homepage.search(data.get("CityName"), data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		mbsrp.openMagicHomesTab();
		TabSwitch.setMainWindowHandle();
		contact.extractAndOpenMagicHomesCard(1);

		TestUtil.waitForPageToLoad(driver);
		TabSwitch.tabswitchchild();
		contact.photogalleryClickPDPNew();

		contact.contactpopup(data.get("UserType"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));

		TestUtil.navigateBrowser("close", driver);
		TabSwitch.switchToMainWindow();
		Thread.sleep(2000);
		TestUtil.navigateBrowser("close", driver);
		TabSwitch.switchToMainWindow();
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		mbsrp.filterPostedBy("builder");

		String cardID = contact.extractSrpCards(4);
		contact.contactCTARedDynamicClick(cardID);

		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);
		
		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("propertySearch"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().contains("AA-Contact_bt_Contact_Builder"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("SBMPRJRFNUM"), "SBMPRJRFNUM value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
		
	}

	@Test(priority = 37, description = "Rent case - Validate the Contact Agent CTA journey on SRP for a new user", testName = "TC_37", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifycontactAgentRent(Map<String, String> data) throws Exception {

		homepage.moveToHomePageRentTab();
		homepage.search(data.get("CityName"), data.get("UserType"));
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(2);

		contact.contactCTARedDynamicClick(cardID);

		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);
		
		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("propertySearch"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().contains("AA-Contact_bt_Contact_Agent"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();

	}

	@Test(priority = 38, description = "Rent case - Validate the Get Phone No. CTA journey on SRP for a new user", testName = "TC_38", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifygetPhoneAgentRent(Map<String, String> data) throws Exception {

		homepage.moveToHomePageRentTab();
		homepage.search(data.get("CityName"), data.get("UserType"));
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(3);

		contact.contactCTARedDynamicClick(cardID);

		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		Thread.sleep(2000);
		TestUtil.navigateBrowser("refresh", driver);
		mbsrp.filterPostedBy(data.get("UserType"));

		String cardID2 = contact.extractSrpCards(2);
		contact.srpCardGetPhoneNoDynamicClick(cardID2);
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);
		
		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("propertySearch"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().contains("AA-Phone_bt_Get_Phone_No."),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();

	}

	@Test(priority = 39, description = "Rent case - Validate the Contact owner CTA journey on SRP for a new user", testName = "TC_39", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyContactOwnerRent(Map<String, String> data) throws Exception {

		homepage.moveToHomePageRentTab();
		homepage.search(data.get("CityName"), data.get("UserType"));
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(2);

		contact.contactCTARedDynamicClick(cardID);

		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		Thread.sleep(2000);
		TestUtil.navigateBrowser("refresh", driver);
		
		mbsrp.filterPostedBy(data.get("UserType"));
		String cardID2 = contact.extractSrpCards(1);
		contact.srpCardGetPhoneNoDynamicClick(cardID2);

		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);
		
		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("propertySearch"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().contains("AA-Contact_bt_Contact_Owner"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();

	}

	@Test(priority = 40, description = "Rent case -validate One Click  Photogallery from Rent SRP.", testName = "TC_40", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifyOneClickPhotogalleryfromRentSRP (Map<String, String> data) throws Exception {

		homepage.moveToHomePageRentTab();
		homepage.search(data.get("CityName"), data.get("UserType"));
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(2);
		contact.contactCTARedDynamicClick(cardID);
		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		TestUtil.navigateBrowser("refresh", driver);
		TestUtil.waitForPageToLoad(driver);
		contact.photogalleryClickSRP();            
		contact.openPhotoGallery();
		
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);
		
		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("propertySearch"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().contains("AA-Contact_Photo_Gallery_bt_Contact_Agent"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();

	}
	
	@Test(priority = 41, description = "Rent case- Validate one click on LDP - CTA Contact Agent", testName = "TC_41", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifySRPtoLDPContactAgentCTARent(Map<String, String> data) throws Exception {

		homepage.moveToHomePageRentTab();
		homepage.search(data.get("CityName"), data.get("UserType"));
		Thread.sleep(5000);
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(7);

		contact.contactCTARedDynamicClick(cardID);

		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));
		
		Thread.sleep(2000);
		TestUtil.navigateBrowser("refresh", driver);
		
		mbsrp.filterPostedBy(data.get("UserType"));

		String cardID2 = contact.extractSrpCards(6);
		contact.openSrpCard(cardID2);
		TabSwitch.tabswitchchild();
		contact.LDPContactAgentClick();
		
		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);
		
		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("property_Details"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString().contains("AC-Main-Contact-B_bt_Contact_Agent"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();

	}

	@Test(priority = 42, description = "Rent case- Validate one click on LDP - CTA Get Phone no.", testName = "TC_42", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifySRPtoLDPGetPhoneNumberCTARent(Map<String, String> data) throws Exception {

		homepage.moveToHomePageRentTab();
		homepage.search(data.get("CityName"), data.get("UserType"));
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(3);

		contact.contactCTARedDynamicClick(cardID);

		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));

		Thread.sleep(2000);
		TestUtil.navigateBrowser("refresh", driver);

		mbsrp.filterPostedBy(data.get("UserType"));
		String cardID2 = contact.extractSrpCards(6);
		contact.openSrpCard(cardID2);
		TabSwitch.tabswitchchild();
		contact.LDPGenericCTAOwnerclick();

		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().contains("property_Details"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(sbmData.get("SBMDINTERFACE").toString()
				.contains("AC-Main-Contact-Get Phone No_bt_Get_Phone_No."), "SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();
	}

	@Test(priority = 43, description = "Rent case- Validate one click on LDP - CTA Contact Owner", testName = "TC_43", dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void verifySRPtoLDPContactOwnerCTARent(Map<String, String> data) throws Exception {

		homepage.moveToHomePageRentTab();
		homepage.search(data.get("CityName"), data.get("UserType"));
		mbsrp.filterPostedBy(data.get("UserType"));
		TestUtil.waitForPageToLoad(driver);
		String cardID = contact.extractSrpCards(2);

		contact.contactCTARedDynamicClick(cardID);

		contact.contactpopup(data.get("UserName"), data.get("Mobile"), data.get("Email"), data.get("UserType"));
		contact.fetchandSubmitOTP(data.get("Mobile"));

		Thread.sleep(2000);
		TestUtil.navigateBrowser("refresh", driver);

		mbsrp.filterPostedBy("Agent");

		String cardID2 = contact.extractSrpCards(4);
		contact.openSrpCard(cardID2);
		TabSwitch.tabswitchchild();
		contact.LDPContactOwnerClick();

		String sbmrfnum = DBQueryUtils.getSbmrfnumByMobile(data.get("Mobile"));
		reportLogger.info("SBMRFNUM generated using " + data.get("Mobile") + " is :" + sbmrfnum);
		Map<String, Object> sbmData = DBQueryUtils.getTpsbmRow(sbmrfnum);

		softAssert.assertTrue(sbmData.get("Exfield2").toString().equalsIgnoreCase("property_Details"),
				"Exfield2 value mismatch");
		softAssert.assertTrue(
				sbmData.get("SBMDINTERFACE").toString().equalsIgnoreCase("AC-Main-Contact-B_bt_Contact_Owner"),
				"SBMDINTERFACE value mismatch");
		softAssert.assertTrue(sbmData.get("sbmisActive").toString().equalsIgnoreCase("Y"),
				"sbmisActive value mismatch");
		softAssert.assertNotNull(sbmData.get("sbmpmtrfnum"), "sbmpmtrfnum value is null");
		softAssert.assertTrue(sbmData.get("Sbmdmobileverified").toString().equalsIgnoreCase("Y"),
				"Sbmdmobileverified value mismatch");
		softAssert.assertAll();

	}

}
