package homeLoanTestCases;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ddf.EscherColorRef.SysIndexSource;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import HomeLoanPages.CalculatorPages;
import HomeLoanPages.HLCompareOffers;

import java.lang.reflect.Method;

import listeners.*;
import pages.*;
import pages.ContactPage;
import pages.Homepage;
import pages.Mb_SRP;
import base.TestBase;
import utils.TabSwitch;
import utils.TestUtil;
import utils.WaitUtils;
import utils.DBUtilsUpdated;
import utils.DataProviders;
import utils.ReportLogger;

@Listeners({ TestListener.class, DataProviderTransformer.class })

public class MsiteHomeLoanTest extends TestBase implements TestListener.WebDriverProvider {

	private Homepage homepage;
	private Mb_SRP srpPage;
	private ContactPage contact;
	private Mb_SRP mbsrp;
	private HomeLoanPages.HLHomePage HLHomePage;
	private String environment;
	private TabSwitch tabSwitch;
	private Map<String, String> data;
	private CalculatorPages calculaorPages;
	private HLCompareOffers hlcompareoffers;
	// protected static final Logger logger =
	// LogManager.getLogger(HomepageTest.class);

	public MsiteHomeLoanTest() {
		super();
	}

	@Parameters({ "env" })
	@BeforeClass
	public void initializeBrowser(@Optional("stg") String env) {

		if (env == null || env.isEmpty()) {
			env = "stg";
		}
		this.environment = env;
		logger.info("Test class loaded. Environment: " + environment);
		softAssert = new SoftAssert();

	}

	@Override
	public WebDriver getDriver() {
		return driver;
	}

	@SuppressWarnings("unchecked")
	@BeforeMethod
	public void setup(Method method) {
		super.setup("mobile");
		homepage = new Homepage(driver);
		srpPage = new Mb_SRP(driver);
		contact = new ContactPage(driver, environment);
		softAssert = new SoftAssert();
		HLHomePage = new HomeLoanPages.HLHomePage(driver);
		tabSwitch=new TabSwitch();
		softAssert = new SoftAssert();
		calculaorPages=new CalculatorPages(driver);
		hlcompareoffers=new HLCompareOffers(driver);
		DBUtilsUpdated.setEnvironment(environment);
		String url;
		switch (environment.toLowerCase()) {

		case "stg":
			url = prop.getProperty("urlHomeloan");
			break;
		case "prod":
			url = prop.getProperty("urlHomeloan");
			break;
		default:
			throw new RuntimeException("Unknown environment: " + environment);
		}

		driver.get(url);

		// Load test data
		//Object[][] allData = new DataProviders().getData(method);
		//data = (Map<String, String>) allData[0][0];
	}

	/*@AfterMethod
	public void tearDown() {
		if (driver != null)
			driver.quit();
	}*/

	// 🔹 Test: Search through keyword (Buy)

	@Test(priority = 0, description = "Search through keyword on homepage", testName = "TC_01", groups = { "P0" })
	public void verifyLogin() throws Exception {
		HLHomePage.clickLoginButton();
		TabSwitch.setMainWindowHandle();
		TabSwitch.switchToChildTab();
		HLHomePage.userLogin();
    	//loginpage.closebutton();
    	//loginpage.packagepopup();
    	// Get window handles
       // ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        Thread.sleep(5000);
        TabSwitch.switchToMainWindow();
       // driver.switchTo().window(tabs.get(0));		// Switch back to the original tab
        // Refresh the original tab
        TestUtil.navigateBrowser("refresh", driver);
     //  WebElement userloggedin= driver.findElement(By.xpath("//div[text()='Welcome back!']"));
       // String expected1="Welcome back!";
        //System.out.println("-------======================================" + userloggedin);
       softAssert.assertTrue(HLHomePage.verifyLogin().trim().equalsIgnoreCase("Welcome back!"),"User is not loggedin in homeloan");
        //softAssert.assertTrue(driver.getTitle().startsWith("Home Loan - Check & Apply for the Best Suited Housing Loan"), "Title not match with Expected Title");
        HLHomePage.loanamount();
        HLHomePage.city();
       // loginpage.propfinalized();
        HLHomePage.propfin();
        HLHomePage.tokenamount();
        HLHomePage.checkOfferCTA();
        System.out.println("HL application form 1: " + driver.getCurrentUrl());
        //soft.assertEquals(driver.getCurrentUrl(), "https://www.magicbricks.com/homeloan/question?loanId=", );
        softAssert.assertTrue(driver.getCurrentUrl().startsWith("https://www.magicbricks.com/homeloan/question?loanId="), "HL application form 1 URL is not generated");
        String idPart = driver.getCurrentUrl().substring(driver.getCurrentUrl().lastIndexOf("=") + 1);
	}
   @Test(priority = 1, description = "Search through keyword on homepage", testName = "TC_02", groups = { "P0" })
   public void hlFormFirst() throws Exception { 
        HLHomePage.fullname();
        HLHomePage.loantype();
        HLHomePage.salaried();
        HLHomePage.enterincome();
        HLHomePage.nextpage();
        } 
    @Test(priority = 2, description = "Search through keyword on homepage", testName = "TC_03", groups = { "P0" })
    public void hlFormSecond() throws Exception {
        Thread.sleep(5000);
        HLHomePage.dateselect(0);
        HLHomePage.selecttimeSlot();
        HLHomePage.nextpage();
        //loginpage.creditscore();
        //loginpage.finalpage();
        HLHomePage.loyaltyscreen();
        //loginpage.thankyoupage();
       // System.out.println("Your reference no. is"+RefNo );
        String refno = HLHomePage.bankrefnumber();
        System.out.println("Bank reference number" + refno); 
        if(refno !=null && !refno.isEmpty()) {	
        System.out.println("No bank refrence generated");
        		}
        else {
        	System.out.println("refrence number has generated" + refno);
        }
        Thread.sleep(4000);
        HLHomePage.thankyoupage();
        Thread.sleep(8000);
        HLHomePage.compare();
        HLHomePage.compareCTA();
        HLHomePage.claim();
        HLHomePage.offersuccesspage();
        driver.get("https://www.magicbricks.com/homeloan/home");
        HLHomePage.refnumber();
        softAssert.assertAll();   
    }
	
	@Test(priority=3, description="Verify all the calculator from HL home page", testName="TC_04", groups= {"P0"} )
	public void homePageEMICalculator() throws Exception {
			        // ===== EMI Calculation =====
			        HLHomePage.scrollIntoview();
			        HLHomePage.emiloanamount();
			        HLHomePage.tenureclick();
			        HLHomePage.tenure();
			        HLHomePage.interestrate();
			        String[] emiValues = HLHomePage.calculateemi();
			        softAssert.assertFalse(emiValues[0].isEmpty());
			        softAssert.assertFalse(emiValues[1].isEmpty());
			        softAssert.assertFalse(emiValues[2].isEmpty());
	}
	
	@Test(priority = 4, description = "Search through keyword on homepage", testName = "TC_05", groups = { "P0" })
	public void homePageEligibilityCalculator() throws Exception {       
			        // ===== Eligibility Check =====
			        HLHomePage.scrollerToCalculatorSection();
			        HLHomePage.eligibilitycheck();
			        HLHomePage.monthlyincome();
			        HLHomePage.tenureeligible();
			        HLHomePage.eligibletenure();
			        HLHomePage.eligintrate();
			        String[] eligableCalculate=HLHomePage.eligcalbox();
			        softAssert.assertFalse(eligableCalculate[0].isEmpty());
	}
	@Test(priority = 5, description = "Search through keyword on homepage", testName = "TC_06", groups = { "P0" })
	public void homePageBalanceTransferCalculator() throws Exception {		        
			        // ===== Balance Transfer =====
			        HLHomePage.balancetransfer();
			        HLHomePage.loanvalue();
			        HLHomePage.intrate();
			        HLHomePage.installmentpaid();
			        HLHomePage.clickoncompare();
			        String[] saveInterest = HLHomePage.saveInterest();
			        softAssert.assertFalse(saveInterest[0].isEmpty());
			        //System.out.println(saveInterest +"Balance Transfer calculation");
	}
	@Test(priority = 6, description = "Check pre-payment calculator from HL homepage", testName = "TC_07", groups = { "P0" })
	public void homePagePrepaymentCalculator() throws Exception {        
			        // ===== Prepayment Calculator =====
			        HLHomePage.prepayment();
			        HLHomePage.prelanamount();
			        HLHomePage.InstallmentPaidValue();
			        HLHomePage.outstandingTenure(1);
			        HLHomePage.choosePaymentOption("One time Payment");
			        HLHomePage.prepaymentcalculateclick();
	
			        // Execute all soft assertions
			        softAssert.assertAll();
			    }
	
	@Test(priority = 7, description = "Search through keyword on homepage", testName = "TC_08", groups = { "P0" })
	public void topBankPage() throws Exception {  
					HLHomePage.clickLoginButton();
					TabSwitch.setMainWindowHandle();
					TabSwitch.switchToChildTab();
					HLHomePage.userLogin();
					Thread.sleep(5000);
					TabSwitch.closeCurrentTabAndSwitchBack();
			        //TabSwitch.switchToMainWindow();
			        TestUtil.navigateBrowser("refresh", driver);
			        softAssert.assertTrue(HLHomePage.verifyLogin().trim().equalsIgnoreCase("Welcome back!"),"User is not loggedin in homeloan");    
			        String currentURL=HLHomePage.topBnakPartnerList(1);
			        System.out.println("SSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSS"+currentURL);  
			        String bankName="central-bank-of-india";  
			        softAssert.assertTrue(
			        		currentURL.toLowerCase().contains(bankName.toLowerCase()),
			                "URL does not contain bank name: " + bankName
			        );
			        softAssert.assertAll();
				
				}
	
	@Test(priority=8, description="Login with HL bank page ", testName="TC_09", groups= {"P0"})
	public void bankPagelogin() throws InterruptedException{			
					HLHomePage.clickLoginButton();
					TabSwitch.setMainWindowHandle();
					TabSwitch.switchToChildTab();
					HLHomePage.userLogin();
					Thread.sleep(5000);
					TabSwitch.closeCurrentTabAndSwitchBack();
			        //TabSwitch.switchToMainWindow();
			        TestUtil.navigateBrowser("refresh", driver);
			        HLHomePage.selectBankFromHeader(0);
			        HLHomePage.loanamount();
			        HLHomePage.city();
			       // loginpage.propfinalized();
			        HLHomePage.propfin();
			        HLHomePage.tokenamount();
			        HLHomePage.checkOfferCTA();
			        System.out.println("HL Bank Application form 1: " + driver.getCurrentUrl());
	}
	
	@Test(priority=9, description="Login with emi calculator page ", testName="TC_10", groups= {"P0"})
	public void emicalculator() throws InterruptedException {
		HLHomePage.clickLoginButton();
		TabSwitch.setMainWindowHandle();
		TabSwitch.switchToChildTab();
		HLHomePage.userLogin();
        Thread.sleep(5000);
        calculaorPages.popupclose();
		TabSwitch.closeCurrentTabAndSwitchBack();
        calculaorPages.selectEmiCalculatorFromHeader(0);
        TabSwitch.switchToChildTab();
		HLHomePage.emiloanamount();
		Thread.sleep(5000);
		calculaorPages.tenure(1);
        HLHomePage.interestrate();
        boolean result=calculaorPages.propertyFinText();
        ArrayList<String> addr=new ArrayList<String>(driver.getWindowHandles());
		System.out.println(addr.size() +"TTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTT");
        boolean cityresult=calculaorPages.selectCity(); 
        HLHomePage.interestrate();
        String[] emiValues = HLHomePage.calculateemi();
        softAssert.assertFalse(emiValues[0].isEmpty());
        softAssert.assertFalse(emiValues[1].isEmpty());
        softAssert.assertFalse(emiValues[2].isEmpty());
        softAssert.assertAll();
	}
	@Test(priority=10, description="Bank home loan offer section is displaying on HL home page", testName="TC_11", groups={"P0"})
	public void bankOffersSection() throws InterruptedException {
	    int size = HLHomePage.homeLoanOffers();
	    System.out.println("Home loan bank offers count: " + size);
	    softAssert.assertTrue(size > 0, "No bank offer cards found on HL home page");

	    String url = HLHomePage.exploreMoreOfferCTA();
	    System.out.println("Explore More Offers URL: " + url);
	    softAssert.assertNotNull(url, "New tab URL should not be null");
	    softAssert.assertFalse(url.isEmpty(), "New tab URL should not be empty");

	    softAssert.assertAll();
	}
	
	@Test(priority=11, description="Check in home loan offers section explore more cta is showing or claimed offer is shwoing", testName="TC_12", groups= {"p0"})
	public void exploreClickText() throws InterruptedException {

	    HLHomePage.clickLoginButton();
	    TabSwitch.setMainWindowHandle();
	    TabSwitch.switchToChildTab();
	    HLHomePage.userLogin();

	    Thread.sleep(5000);

	    calculaorPages.popupclose();
	    TabSwitch.closeCurrentTabAndSwitchBack();

	    driver.navigate().refresh();

	    String offerResult = HLHomePage.clickMoreOffer(1);

	    softAssert.assertNotEquals(offerResult, "NO_OFFER", "Offer was not available");

	    softAssert.assertAll();
	}

	
	@Test(priority=12, description="Verify top bank title is showing or not", testName="TC_13", groups= {"p1"})
	public void verifyTopBankPartnerText() {
		String topBankText=HLHomePage.topHomeLoanPartnerText();
		softAssert.assertEquals(topBankText, "Top Home Loan Bank Partners", "Top Bank Partner are not showing on HL Home page");
	}
	@Test(priority=13, description="Verify emi calculator is displaying", testName="TC_14", groups= {"p0"})
	public void checkAllCauculatorSection() throws InterruptedException {
		String allCalculatorSectionText=HLHomePage.scrollerToCalculatorSection();
		softAssert.assertEquals(allCalculatorSectionText, "Home Loan Calculator", "All Home Loan Calculators Section Is Not Displaying");
	}
	@Test(priority=14, description="Calculate emi from header", testName="TC_14", groups= {"p0"})
	public void clickEMILinkFromHeader() throws InterruptedException {
		HLHomePage.clickLoginButton();
		TabSwitch.setMainWindowHandle();
		TabSwitch.switchToChildTab();
		HLHomePage.userLogin();
		TabSwitch.closeCurrentTabAndSwitchBack();
        Thread.sleep(5000);
        TabSwitch.switchToMainWindow();
        TestUtil.navigateBrowser("refresh", driver);
        softAssert.assertTrue(HLHomePage.verifyLogin().trim().equalsIgnoreCase("Welcome back!"),"User is not loggedin in homeloan");
		calculaorPages.selectCalculatorLinkFromHeader(0);
		//TabSwitch.switchToChildTabAndStay(); *to be corrected*
		String emiCurrentUrl=driver.getCurrentUrl();
		Assert.assertEquals(emiCurrentUrl, "https://www.magicbricks.com/homeloan/emi-calculator");
		HLHomePage.emiloanamount();
        calculaorPages.tenure(5);
        HLHomePage.interestrate();
        String[] emiValues = HLHomePage.calculateemi();
        softAssert.assertFalse(emiValues[0].isEmpty());
        softAssert.assertFalse(emiValues[1].isEmpty());
        softAssert.assertFalse(emiValues[2].isEmpty());
	}
	@Test(priority=15, description="Calculate eligibility from header", testName="TC_15", groups= {"p0"})
	public void clickEligibilityLinkFromHeader() throws InterruptedException {
		HLHomePage.clickLoginButton();
		TabSwitch.setMainWindowHandle();
		TabSwitch.switchToChildTab();
		HLHomePage.userLogin();
		TabSwitch.closeCurrentTabAndSwitchBack();
        Thread.sleep(5000);
        TabSwitch.switchToMainWindow();
        TestUtil.navigateBrowser("refresh", driver);
        softAssert.assertTrue(HLHomePage.verifyLogin().trim().equalsIgnoreCase("Welcome back!"),"User is not loggedin in homeloan");
		calculaorPages.selectCalculatorLinkFromHeader(1);
		//TabSwitch.switchToChildTabAndStay(); *to be corrected*
		String emiCurrentUrl=driver.getCurrentUrl();
		Assert.assertEquals(emiCurrentUrl, "https://www.magicbricks.com/homeloan/eligibility-calculator");
		HLHomePage.monthlyincome();
		calculaorPages.clickTenure();
		HLHomePage.eligibletenure();
		HLHomePage.eligintrate();
        String[] eligableCalculate=calculaorPages.eligibleCalBox();
        softAssert.assertFalse(eligableCalculate[0].isEmpty());
	}
	@Test(priority=16, description="Open compare offer pahe from header", testName="TC_16", groups= {"p0"})
	public void VerifyCompreOffersPage() throws InterruptedException {
		HLHomePage.clickLoginButton();
		TabSwitch.setMainWindowHandle();
		TabSwitch.switchToChildTab();
		HLHomePage.userLogin();
		TabSwitch.closeCurrentTabAndSwitchBack();
        Thread.sleep(5000);
        TabSwitch.switchToMainWindow();
        TestUtil.navigateBrowser("refresh", driver);
        softAssert.assertTrue(HLHomePage.verifyLogin().trim().equalsIgnoreCase("Welcome back!"),"User is not loggedin in homeloan");
		calculaorPages.selectCalculatorLinkFromHeader(2);
	//	TabSwitch.switchToChildTabAndStay(); *to be corrected*
		String emiCurrentUrl=driver.getCurrentUrl();
		Assert.assertEquals(emiCurrentUrl, "https://www.magicbricks.com/homeloan/compare-offers?inc=MB_homepage_topnav");
	
}
	@Test(priority=17)
	public void checkBreCompareOfferPageTitle() throws InterruptedException {
		HLHomePage.clickLoginButton();
		TabSwitch.setMainWindowHandle();
		TabSwitch.switchToChildTab();
		HLHomePage.userLogin();
		TabSwitch.closeCurrentTabAndSwitchBack();
        Thread.sleep(5000);
        TabSwitch.switchToMainWindow();
        TestUtil.navigateBrowser("refresh", driver);
		calculaorPages.selectCalculatorLinkFromHeader(2);
		//TabSwitch.switchToChildTabAndStay();*to be corrected*
		hlcompareoffers.compareOfferPageTitle(); 
	}
	@Test(priority=18)
	public void getStarted() throws InterruptedException {
		HLHomePage.clickLoginButton();
		TabSwitch.setMainWindowHandle();
		TabSwitch.switchToChildTab();
		HLHomePage.userLogin();
		TabSwitch.closeCurrentTabAndSwitchBack();
        Thread.sleep(5000);
        TabSwitch.switchToMainWindow();
        TestUtil.navigateBrowser("refresh", driver);
		calculaorPages.selectCalculatorLinkFromHeader(2);
		//TabSwitch.switchToChildTabAndStay(); *to be corrected*
		hlcompareoffers.clickedGetStarted();
		//hlcompareoffers.getActivePage();
		String cityName=hlcompareoffers.compareOfferApplicationForm(2);
		System.out.println(cityName);
		
		  String state = hlcompareoffers.getActiveForm();
		    System.out.println("Initial State: " + state);

		    hlcompareoffers.handleCurrentForm();

		    hlcompareoffers.clickNext();
		
	}
	
	   @Test(priority=19)
	    public void testProgressFlow() throws InterruptedException {
		   HLHomePage.clickLoginButton();
			TabSwitch.setMainWindowHandle();
			TabSwitch.switchToChildTab();
			HLHomePage.userLogin();
			TabSwitch.closeCurrentTabAndSwitchBack();
	        Thread.sleep(5000);
	        TabSwitch.switchToMainWindow();
	        TestUtil.navigateBrowser("refresh", driver);
			calculaorPages.selectCalculatorLinkFromHeader(2);
		//	TabSwitch.switchToChildTabAndStay(); *to be corrected*
			hlcompareoffers.clickedGetStarted();
			hlcompareoffers.getActivePage();
//			String cityName=hlcompareoffers.compareOfferApplicationForm(2);
//			System.out.println(cityName);
			
			  String state = hlcompareoffers.getActiveForm();
			    System.out.println("Initial State: " + state);

			    hlcompareoffers.handleCurrentForm();

			   // hlcompareoffers.clickNext();

	        // Example: Handle current form dynamically
		   hlcompareoffers.handleCurrentForm();

//	        // OR manual steps
//	        String state = hlcompareoffers.getActiveForm();
//	        System.out.println("State from Test: " + state);

	        if (state.equals("STEP_1_COMPLETED")) {
	        	hlcompareoffers.clickNext();
	        }
	    }
	   
	   @Test(priority=20, description="Verify balance transfer link from home loan header.", testName="TC_20", groups= {"p0"})
	   public void balanceTransferHeaderLink() {
		  String currentUrl = HLHomePage.balanceHeaderTransferLink(1);
		   softAssert.assertEquals(currentUrl, "https://www.magicbricks.com/homeloan/balance-transfer?inc=desktop_bt_menu_linkage", "Balance transfer page is open");  
	   }
	   
	   @Test(priority=21, description="Verify rate change calculator on HL home page.", testName="TC_21", groups= {"p0"})
	   public void rateChangeCalculator() {
		   HLHomePage.rateChangeCalculator();
	   }
	   
	   @Test(priority=22,description= "Verify monthly loan repayment calculator" , testName="TC_22", groups= {"p0"})
	   public void MonthlyLoanRepaymentCalculator() throws InterruptedException {
		   HLHomePage.monthlyLoanRepayment();
	   }
	   @Test(priority=23,description= "Verify home loan headers apply now section." , testName="TC_23", groups= {"p0"})
	   public void Applynowheader() {
			  String currentUrl = HLHomePage.checkApplynowLinkFromHeader(0);
			   softAssert.assertEquals(currentUrl, "https://www.magicbricks.com/homeloan/home?inc=desktop_homeloan_menu_linkage", "Home Loan Home page is open");  
		   }
	   @Test(priority=24,description= "Verify home loan headers partners section.." , testName="TC_24", groups= {"p0"})
	   public void Partnerslinksheader() {
			  String currentUrl = HLHomePage.checkPartnersLinkFromHeader(0);
			   softAssert.assertEquals(currentUrl, "https://www.magicbricks.com/homeloan/sbi", "Bank page is open");  
		   }
	   @Test(priority=25,description= "Verify home loan headers apply now section." , testName="TC_23", groups= {"p0"})
	   public void ExploreLinkheader() throws InterruptedException {
			  String currentUrl = HLHomePage.checkExploreLinkFromHeader(0);
			   softAssert.assertEquals(currentUrl, "https://www.magicbricks.com/homeloan/emi-calculator", "EMI page is open");  
		   }
	   @Test(priority=26,description= "Verify home loan headers apply now section." , testName="TC_23", groups= {"p0"})
	   public void EMILinkheader() {
			  String currentUrl = HLHomePage.cheEMILinkFromHeader(0);
			   softAssert.assertEquals(currentUrl, "https://www.magicbricks.com/homeloan/sbi-home-loan-emi-calculator", "SBI Bank EMI page is open");  
		   }
	   @Test(priority=27,description= "Verify home loan headers apply now section." , testName="TC_23", groups= {"p0"})
	   public void InterestRateheader() {
			  String currentUrl = HLHomePage.checkInterestRateLinkFromHeader(0);
			   softAssert.assertEquals(currentUrl, "https://www.magicbricks.com/homeloan/sbi-home-loan-interest-rate", "SBI Bank Interest rate page is open");  
		   }
	  
	   @Test(priority = 28, description = "Verify all calculator tabs are visible in Home Loan Calculator section", testName = "TC_28", groups = {"P0"})
			public void verifyAllCalculatorTabsDisplayed() {

			    List<String> expectedTabs = Arrays.asList(
			        "EMI Calculator",
			        "Loan Eligibility Calculator",
			        "Balance Transfer",
			        "Prepayment",
			        "Rate Change",
			        "Monthly Loan Repayment"
			    );

			    List<String> actualTabs = HLHomePage.getAllCalculatorTabNames();

			    softAssert.assertEquals(actualTabs.size(), expectedTabs.size(),
			        "Tab count mismatch. Expected: " + expectedTabs.size() + " | Actual: " + actualTabs.size());

			    for (String expected : expectedTabs) {
			        boolean found = actualTabs.stream()
			            .anyMatch(actual -> actual.equalsIgnoreCase(expected));
			        softAssert.assertTrue(found, "MISSING TAB: " + expected);
			        System.out.println(found ? "PASS - Tab present: " + expected : "FAIL - Tab missing: " + expected);
			    }

			    softAssert.assertAll();
			}
	   
	   @Test(priority = 29, description = "Verify Matching Properties title text is displaying on EMI calculator page",
			      testName = "TC_29", groups = {"P0"})
			public void verifyMatchingPropertiesTitleDisplayed() {

			    // Navigate to EMI calculator page
			    driver.get("https://www.magicbricks.com/homeloan/emi-calculator");

			    String actualTitle = HLHomePage.getMatchingPropertiesTitle();

			    // Title contains "Matching Properties in" (city name appended dynamically)
			    softAssert.assertTrue(
			        actualTitle.toLowerCase().contains("matching properties in"),
			        "Matching Properties title not displayed. Actual: " + actualTitle
			    );
			    System.out.println("Matching Properties Title Verified: " + actualTitle);
			    softAssert.assertAll();
			}
	   
	   @Test(priority = 30, dependsOnMethods = {"ExploreLinkheader"}, description = "Verify all matching property cards are displaying and one is clickable", testName = "TC_30", groups = {"P0"})
			public void verifyMatchingPropertyCardsAndClick() {
			    // Navigate to EMI calculator page
			   driver.get("https://www.magicbricks.com/homeloan/emi-calculator");
			    // Uses current page from ExploreLinkheader — no hardcoded driver.get()
		// TC_25 already landed here — no driver.get() needed
	      // System.out.println("Current URL: " + driver.getCurrentUrl());
			   // Verify we are on the correct page before proceeding
			    String currentUrl = driver.getCurrentUrl();
			    softAssert.assertTrue(
			        currentUrl.contains("homeloan/emi-calculator"),
			        "Not on EMI calculator page. Current URL: " + currentUrl
			    );

			    // Check card count > 0
			    int cardCount = HLHomePage.getMatchingPropertyCardsCount();
			    softAssert.assertTrue(cardCount > 0,
			        "No matching property cards found on the page");
			    System.out.println("Property cards count verified: " + cardCount);
			    // Click on a random card and verify navigation
			    String resultUrl = HLHomePage.clickOnMatchingPropertyCard();
			    softAssert.assertNotNull(resultUrl,	"Property card click did not return any URL");
			    softAssert.assertFalse(resultUrl.isEmpty(), "URL after clicking property card is empty");
			    System.out.println("Property card click verified. URL: " + resultUrl);
			    softAssert.assertAll();
			}
			
			@Test(priority = 31, description = "Verify See All Properties CTA opens correct URL in new tab",
				      testName = "TC_31", groups = {"P0"})
				public void verifySeeAllPropertiesCTA() {

				    // Navigate to EMI calculator page
				    driver.get("https://www.magicbricks.com/homeloan/emi-calculator");

				    String expectedUrlPart = "magicbricks.com/property-for-sale";

				    String actualUrl = HLHomePage.clickSeeAllPropertiesAndGetUrl();

				    // Assert new tab URL is not null and not empty
				    Assert.assertNotNull(actualUrl, 
				        "See All Properties new tab URL is null");
				    Assert.assertFalse(actualUrl.isEmpty(), 
				        "See All Properties new tab URL is empty");

				    // Assert correct URL opened
				    Assert.assertTrue(
				        actualUrl.toLowerCase().contains(expectedUrlPart.toLowerCase()),
				        "See All Properties URL mismatch.\nExpected to contain: " + expectedUrlPart 
				        + "\nActual URL: " + actualUrl
				    );

				    System.out.println("TC_31 PASS — See All Properties URL verified: " + actualUrl);
				}
			@Test(priority = 32,
				      description = "Navigate to Compare Offers page from header link index 2",
				      testName = "TC_32", groups = {"P0"})
				public void navigateToCompareOffersPage() throws InterruptedException {

				    // Use existing method with index 2 → compare-offers
				    String currentUrl = HLHomePage.checkExploreLinkFromHeader(2);
				    softAssert.assertEquals(
				            currentUrl,
				            "https://www.magicbricks.com/homeloan/compare-offers?inc=MB_homepage_topnav",
				            "Compare Offers page is not open"
				    );
				    System.out.println("TC_32 — Compare Offers URL: " + currentUrl);
				    softAssert.assertAll();
				}

				// ===================================================
				// TC_33 — Enter loan amount and click Get Started
				// ===================================================
				@Test(priority = 33,
				      description = "Enter random loan amount and click Get Started on Compare Offers page",
				      testName = "TC_33", groups = {"P0"},
				      dependsOnMethods = {"navigateToCompareOffersPage"})
				public void enterLoanAmountAndGetStarted() {

					hlcompareoffers.enterRandomLoanAmount();
					hlcompareoffers.clickGetStarted();

				    // Verify navigation to city selection page
				    //wait = new WebDriverWait(driver, Duration.ofSeconds(10));
				    //wait.until(ExpectedConditions.urlContains("details-form"));
				    //WaitUtils.waitForUrlToContain(driver, "details-form", 10);

				    String currentUrl = driver.getCurrentUrl();
				    softAssert.assertTrue(
				        currentUrl.contains("details-form"),
				        "City selection page not loaded. Actual: " + currentUrl
				    );
				    System.out.println("TC_33 — Landed on: " + currentUrl);
				    softAssert.assertAll();
				}

				// ===================================================
				// TC_34 — CASE 1: Select city from icon list
				// ===================================================
				@Test(priority = 34,
				      description = "CASE 1 — Verify city list count and select city from icon list",
				      testName = "TC_34", groups = {"P0"},
				      dependsOnMethods = {"enterLoanAmountAndGetStarted"})
				public void selectCityFromIconList() {

				    // Verify all 14 cities are displayed
				    int cityCount = hlcompareoffers.getCityListCount();
				    softAssert.assertEquals(cityCount, 14,
				        "City list count mismatch. Expected 14, Actual: " + cityCount);

				    // Select Noida from icon list
				    hlcompareoffers.selectCityFromList("Noida");
				    hlcompareoffers.clickNextAfterCitySelection();

				    System.out.println("TC_34 — Selected city from list and clicked Next");
				    softAssert.assertAll();
				}

				// ===================================================
				// TC_35 — CASE 2: Select city from dropdown
				// ===================================================
				@Test(priority = 35,
				      description = "CASE 2 — Select city Noida from dropdown search input",
				      testName = "TC_35", groups = {"P0"})
				public void selectCityFromDropdown() {

				    // Navigate fresh to details-form for dropdown case
				    driver.get("https://www.magicbricks.com/homeloan/compare-offers/details-form");

				    hlcompareoffers.selectCityFromDropdown("Noida");
				    hlcompareoffers.clickNextAfterCitySelection();

				    System.out.println("TC_35 — Selected city from dropdown and clicked Next");
				    softAssert.assertAll();
				}

				// ===================================================
				// TC_36 — Login modal: enter name, mobile, T&C, signup
				// ===================================================
				@Test(priority = 36,
				      description = "Fill login modal — name, mobile, T&C checkbox, Sign Up → OTP page",
				      testName = "TC_36", groups = {"P0"},
				      dependsOnMethods = {"selectCityFromIconList"})
				public void fillLoginModalAndVerifyOtpPage() {

				    // Verify login modal appeared
				    boolean modalDisplayed = hlcompareoffers.isLoginModalDisplayed();
				    softAssert.assertTrue(modalDisplayed,
				        "Login modal did not appear after city selection");

				    // Fill Name
				    hlcompareoffers.enterName("Test User");

				    // Fill Mobile Number
				    hlcompareoffers.enterMobileNumber("9876543210");

				    // Click T&C checkbox
				    hlcompareoffers.clickTnCCheckbox();

				    // Click Sign Up
				    hlcompareoffers.clickSignUp();

				    // Verify OTP page displayed
				    boolean otpDisplayed = hlcompareoffers.isOtpPageDisplayed();
				    softAssert.assertTrue(otpDisplayed,
				        "OTP page did not appear after Sign Up");

				    System.out.println("TC_36 — OTP page verified successfully");
				    softAssert.assertAll();
				}

	
}