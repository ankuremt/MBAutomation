package Prime_TestCases;

import java.lang.reflect.Method;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import MsitePages.MsiteContactpage;

import org.testng.Assert;

import PrimePage.primePages;
import listeners.DataProviderTransformer;

import base.TestBase;
import listeners.TestListener;
import postProperty.DbPropertyValidation;
import utils.AutoLoginUtils;
import utils.ConfigReader;
import utils.DBUtilsUpdated;
import utils.TestUtil;

@Listeners({ TestListener.class, DataProviderTransformer.class })

public class prime_test extends TestBase implements TestListener.WebDriverProvider {

	private String environment;
	private primePages prime;

	public prime_test() {
		super();
	}

	@Parameters({ "env" })
	@BeforeClass
	public void initializeBrowser(@Optional("prod") String env) {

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

	@SuppressWarnings("unchecked")
	@BeforeMethod
	public void setup(Method method) {
		super.setup("web");
		softAssert = new SoftAssert();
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
		prime = new primePages(driver);

	}

	@Test(priority = 1, description = "Verify visibilty of prime banner under default tab(Buy)	", testName = "TC_01", groups = {
			"P0" })
	public void prime_visibiltyOfPrimeBanner() throws Exception {
		Assert.assertTrue(prime.visibiltyOfPrimeBanner(), "Prime banner is not visible");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 2, description = "Verify Prime banner landing screen for Buy tab when user click on prime banner", testName = "TC_02", groups = {
			"P0" })
	public void prime_buy() throws Exception {
		prime.visibiltyOfPrimeBanner();
		Assert.assertTrue(prime.primeVerificationOnBuy(), "Prime banner is not visible");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 3, description = "Verify Prime banner landing screen for Rent tab when user click on prime banner", testName = "TC_03", groups = {
			"P0" })
	public void prime_rent() throws Exception {
		Assert.assertTrue(prime.primeVerificationOnRent(), "Prime banner is not visible");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 4, description = "Verify Prime banner landing screen for Plot tab when user click on prime banner", testName = "TC_04", groups = {
			"P0" })
	public void prime_plot() throws Exception {
		prime.visibiltyOfPrimeBanner();
		Assert.assertTrue(prime.primeVerificationOnPlot(), "Prime banner is not visible");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 5, description = "Verify Prime banner landing screen for Commercial tab when user click on prime banner", testName = "TC_05", groups = {
			"P0" })
	public void prime_commercial() throws Exception {
		prime.visibiltyOfPrimeBanner();
		Assert.assertTrue(prime.primeVerificationOnCommercial(), "Prime banner is not visible");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();

	}

	@Test(priority = 6, description = "Verify prime popup closure when user click to close the prime grid tab", testName = "TC_06", groups = {
			"P0" })
	public void prime_Popup() throws Exception {
		prime.primeVerificationOnBuy();
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 7, description = "Verify that user should be able to select diffrent diffrent package via radio button", testName = "TC_07", groups = {
			"P0" })
	public void prime_selectPackages() throws Exception {
		prime.visibiltyOfPrimeBanner();
		prime.primeVerificationOnBuy();
		Assert.assertTrue(prime.checkRadioButton(), "Radio button not clicked");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 8, description = "Verify when user click on Request call back button", testName = "TC_08", groups = {
			"P0" })
	public void prime_verifyCallBackButton() throws Exception {
		prime.visibiltyOfPrimeBanner();
		prime.primeVerificationOnBuy();
		Assert.assertTrue(prime.requestCallBackCTA(), "request CTA not clicked");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 9, description = "Verify that user should be able to select diffrent diffrent package via radio button for sticky grid section", testName = "TC_09", groups = {
			"P0" })
	public void prime_selectFreePackages() throws Exception {
		prime.visibiltyOfPrimeBanner();
		prime.primeVerificationOnBuy();
		Assert.assertTrue(prime.freeCheckRadioButton(), "Radio button not clicked");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 10, description = "Verify the prime package purchase flow  via Contunie button", testName = "TC_10", groups = {
			"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void prime_selectBasicPackages(Map<String, String> data) throws Exception {
		prime.visibiltyOfPrimeBanner();
		prime.primeVerificationOnBuy();
		Assert.assertTrue(prime.BasicPackage(), "Radio button not clicked");
		prime.verifyContactform(data.get("UserName"), data.get("Mobile"), data.get("Email"));
		MsiteContactpage contactPage = new MsiteContactpage(driver, "prod");
		contactPage.fetchandSubmitOTP(data.get("Mobile"));
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 11, description = "Verify Prime banner landing screen for Buy, Rent, Plot and Commercial tab when user click on prime banner", testName = "TC_11", groups = {
			"P0" })
	public void prime_bannerVerification() throws Exception {
		prime.visibiltyOfPrimeBanner();
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("6100002330@yopmail.com", "times@123");
		Assert.assertTrue(prime.verifyPrimeAfterLogin(), "Prime is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 12, description = "Verify retarget prime banner  when user logged in", testName = "TC_12", groups = {
			"P0" })
	public void prime_retargetPrimeBannerOnPGI() throws Exception {
		prime.visibiltyOfPrimeBanner();
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("6100002330@yopmail.com", "times@123");
		prime.verifyPrimeAfterLogin();
		Assert.assertTrue(prime.verifyPGIPage(), "PGI page is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 13, description = "Verify Prime Purchase failure  Flow ", testName = "TC_13", groups = { "P0" })
	public void prime_failure() throws Exception {
		prime.visibiltyOfPrimeBanner();
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("6100002330@yopmail.com", "times@123");
		prime.primeVerificationOnBuyLatestTab();
		Assert.assertTrue(prime.continueWithBasicClick(), " PGI page is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 14, description = "Validate All request section that all request are dispalying or not", testName = "TC_14", groups = {
			"P0" })
	public void prime_requestValidation() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("6100002330@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("shortListUrl"));
		Assert.assertTrue(prime.diffRequest(), " Request page is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 15, description = "Validate Book site visit landing screen under Approved tab", testName = "TC_15", groups = {
			"P0" })
	public void prime_verifyBookSiteVisitCTA() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("6100002330@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerDashboardUrl"));
		Assert.assertTrue(prime.validateBookSiteVisit(), " Request page is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 16, description = "Validate overlay screen ", testName = "TC_16", groups = { "P0" })
	public void prime_verifyOverlayScreen() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("6100002330@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerDashboardUrl"));
		Assert.assertTrue(prime.verifyOverlayScreen(), " Request page is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 17, description = "Validate Prime Grid screen when user click on Exclusive owner section", testName = "TC_17", groups = {
			"P0" })
	public void prime_verifyPrimeGrid() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("6100002330@yopmail.com", "times@123");
		prime.clickOnSearch();
		Assert.assertTrue(prime.primeGridOnSRP(), " Prime grid is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	// prime user P0 test cases

	@Test(priority = 18, description = "Validate the prime paid user icon(Right side of screen)", testName = "TC_18", groups = {
			"P1" })
	public void prime_verifyPrimeGridScreen() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("meeka@yopmail.com", "times@123");
		Assert.assertTrue(prime.verifyMbPrimeLogo(), " Prime logo is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 19, description = "Validate unlock No now  functionality", testName = "TC_19", groups = { "P0" })
	public void prime_verifyUnlockNow() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("meeka@yopmail.com", "times@123");
		prime.clickOnSearch();
		Assert.assertTrue(prime.selectOwnerAndContact(), " Prime logo is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 20, description = "Validate All request section that all request are dispalying or not", testName = "TC_20", groups = {
			"P0" })
	public void primeBuyer_requestValidation() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("meeka@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("shortListUrl"));
		Assert.assertTrue(prime.diffRequest(), " Request page is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 21, description = "Verify Unlock no button functionality whnen user click on call now under pending tab", testName = "TC_21", groups = {
			"P0" })
	public void primeBuyer_unlockNo() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("meeka@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerDashboardUrl"));
		prime.verifyPendingrequests();
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 22, description = "Verify Unlock no button functionality whnen user click on Not now under pending tab", testName = "TC_22", groups = {
			"P0" })
	public void primeBuyer_NotNowCTA() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("meeka@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerDashboardUrl"));
		prime.verifyPendingNotNow();
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 23, description = "Verify Unlock no button functionality whnen user click on call now under pending tab & click on i will wait button", testName = "TC_23", groups = {
			"P0" })
	public void primeBuyer_verifyIWillWait() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("meeka@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerDashboardUrl"));
		prime.iwillwait();
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 24, description = "Validate Book site visit landing screen under Approved tab", testName = "TC_24", groups = {
			"P0" })
	public void primeBuyer_validateBookSiteVisit() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("meeka@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerDashboardUrl"));
		prime.validateBookSiteVisit();
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 25, description = "Verify prime exclusive tag avaliabilty over owner property", testName = "TC_25", groups = {
			"P0" })
	public void primeBuyer_verifyPrimeExclusive() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("meeka@yopmail.com", "times@123");
		prime.gotoHomePage();
		prime.clickOnSearch();
		prime.selectOwner();
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	// P1 cases

	@Test(priority = 26, description = "Verify prime popup closure when user click to close the prime grid tab", testName = "TC_26", groups = {
			"P1" })
	public void prime_popUpClosure() throws Exception {
		prime.primeVerificationOnBuy();
		// prime.waitForPopUp();
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 27, description = "Verify when user click on Get Started button", testName = "TC_27", groups = {
			"P1" })
	public void prime_GetStartButton() throws Exception {
		prime.primeVerificationOnBuy();
		Assert.assertTrue(prime.getStartedCTA(), "Get Started is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 28, description = "Verify previous/next icon functionality under review section", testName = "TC_28", groups = {
			"P1" })
	public void prime_previousNext() throws Exception {
		prime.primeVerificationOnBuy();
		Assert.assertTrue(prime.previousNext(), "Review section is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 29, description = "Validate click on button functionality when user clik on chatboat icon", testName = "TC_29", groups = {
			"P1" })
	public void prime_chatbot() throws Exception {
		prime.primeVerificationOnBuy();
		Assert.assertTrue(prime.chatbotIcon(), "chatbot section is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 30, description = "Verify the prime banner unavaliabilty for New Project and PG tab", testName = "TC_30", groups = {
			"P1" })
	public void prime_unavailablityOfBanner() throws Exception {
		Assert.assertTrue(prime.verifyPrimeNotAvailableForPG(), "PG section is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 31, description = "Verify the prime banner unavaliabilty for New Project and PG tab", testName = "TC_31", groups = {
			"P1" })
	public void prime_unavailablityOfBannerAfterLogin() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("6100002330@yopmail.com", "times@123");
		Assert.assertTrue(prime.verifyPrimeNotAvailableForPg(), "PG section is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 32, description = "Validate all request section is clickable for diffrent diffrent request type", testName = "TC_32", groups = {
			"P1" })
	public void prime_validateAllRequest() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("6100002330@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerDashboardUrl"));
		Assert.assertTrue(prime.checkForPending(), "Pending tab is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 33, description = "Validate Request count for any sub request(Approved/Pending/expired/declined)", testName = "TC_33", groups = {
			"P1" })
	public void prime_validationForCount() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("6100002330@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerDashboardUrl"));
		prime.checkForPending();
		Assert.assertTrue(prime.verifyPendingCardCount(), "Pending tab is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 34, description = "Validate See Photos redirection when user click on this under approved tab'", testName = "TC_34", groups = {
			"P1" })
	public void prime_validationSeePhotos() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("6100002330@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerDashboardUrl"));
		Assert.assertTrue(prime.verifyPhotosFromAccepted(), "Accepted tab is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 35, description = "Validate Check Market Value link redirection whne user click on this under pending tab", testName = "TC_35", groups = {
			"P1" })
	public void prime_validatMarketValue() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("6100002330@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerDashboardUrl"));
		prime.checkForPending();
		Assert.assertTrue(prime.verifyPropworth(), "propeWorth is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 36, description = "Verify View Similar property redirection under Declined redirection", testName = "TC_36", groups = {
			"P1" })
	public void prime_validateDecline() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("6100002330@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerDashboardUrl"));
		Assert.assertTrue(prime.verifyDeclineToSrp(), "Declined tab is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 37, description = "Validate Previous & next icon functionality under overlay screen", testName = "TC_37", groups = {
			"P1" })
	public void prime_validateOverlayScreen() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("6100002330@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerUrl"));
		prime.nextAndPrevious();
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 38, description = "Validate prime grid from buyer overlay scren", testName = "TC_38", groups = {
			"P1" })
	public void prime_validatePrimeGrid() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("6100002330@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerUrl"));
		Assert.assertTrue(prime.callOwnerNowCTA(), "call owner now CTA is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 39, description = "Validate Prime grid under pending tab via View phone no button", testName = "TC_39", groups = {
			"P1" })
	public void prime_validatePrimeGridViewPhoneNo() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("6100002330@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerDashboardUrl"));
		Assert.assertTrue(prime.viewAllPhoneNoCTA(), "View phone no CTA is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 40, description = "Validate Prime grid under acceted tab via Upgrade to prime button", testName = "TC_40", groups = {
			"P1" })
	public void prime_validatePrimeGridPrimeCTA() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("6100002330@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerDashboardUrl"));
		Assert.assertTrue(prime.primeGridCTA(), "Prime Grid CTA is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 41, description = "Validate Requset Accepted tag under Accepted tab", testName = "TC_41", groups = {
			"P1" })
	public void prime_requestAcceptedTag() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("6100002330@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerDashboardUrl"));
		Assert.assertTrue(prime.verifyRequest(), "Request tag is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 42, description = "Validate Requset Pending tag under Pending tab", testName = "TC_42", groups = {
			"P1" })
	public void prime_ContactSTag() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("6100002330@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerDashboardUrl"));
		Assert.assertTrue(prime.verifyContactTagPending(), "contact tag is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 43, description = "Validate Requset Declined tag under Declined tab", testName = "TC_43", groups = {
			"P1" })
	public void prime_requestDeclineTag() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("6100002330@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerDashboardUrl"));
		Assert.assertTrue(prime.verifydeclineTag(), "contact tag is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 44, description = "Validate prime paid user icon with logo", testName = "TC_44", groups = { "P1" })
	public void primePaid_IconVerification() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("meeka@yopmail.com", "times@123");
		prime.clickOnSearch();
		Assert.assertTrue(prime.visibiltyOfPrimeBannerOnSRP(), "tag is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 45, description = "Validate all request section is clickable for diffrent diffrent request type", testName = "TC_45", groups = {
			"P1" })
	public void primePaid_validateAllRequest() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("meeka@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerDashboardUrl"));
		Assert.assertTrue(prime.checkForPending(), "Pending tab is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 46, description = "Validate Request count for any sub request(Approved/Pending/expired/declined)", testName = "TC_46", groups = {
			"P1" })
	public void primePaid_validationForCount() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("meeka@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerDashboardUrl"));
		prime.checkForPending();
		Assert.assertTrue(prime.verifyPendingCardCount(), "Pending tab is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 47, description = "Validate See Photos redirection when user click on this under approved tab'", testName = "TC_47", groups = {
			"P1" })
	public void primePaid_validationSeePhotos() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("meeka@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerDashboardUrl"));
		Assert.assertTrue(prime.verifyPhotosFromAccepted(), "Accepted tab is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 48, description = "Validate Check Market Value link redirection whne user click on this under pending tab", testName = "TC_48", groups = {
			"P1" })
	public void primePaid_validatMarketValue() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("meeka@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerDashboardUrl"));
		Assert.assertTrue(prime.checkForPending(), "Pending tab is not available");
		Assert.assertTrue(prime.verifyPropworth(), "propeWorth is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 49, description = "Verify View Similar property redirection under Declined redirection", testName = "TC_49", groups = {
			"P1" })
	public void primePaid_validateDecline() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("meeka@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerDashboardUrl"));
		Assert.assertTrue(prime.verifyDeclineToSrp(), "Declined tab is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 50, description = "Validate overlay screen ", testName = "TC_50", groups = { "P1" })
	public void primePaid_verifyOverlayScreen() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("meeka@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerDashboardUrl"));
		Assert.assertTrue(prime.verifyOverlayScreen(), " Request page is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 51, description = "Validate Previous & next icon functionality under overlay screen", testName = "TC_51", groups = {
			"P1" })
	public void primePaid_validateOverlayScreen() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("meeka@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerUrl"));
		driver.get("https://www.magicbricks.com/primedashboard/buyer-dashboard");
		prime.nextAndPrevious();
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 52, description = "Validate Requset Accepted tag under Accepted tab", testName = "TC_52", groups = {
			"P1" })
	public void primePaid_requestAcceptedTag() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("meeka@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerDashboardUrl"));
		Assert.assertTrue(prime.verifyRequest(), "Request tag is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 53, description = "Validate Requset Pending tag under Pending tab", testName = "TC_53", groups = {
			"P1" })
	public void primePaid_ContactSTag() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("meeka@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerDashboardUrl"));
		Assert.assertTrue(prime.verifyContactTagPending(), "contact tag is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 54, description = "Validate Requset Declined tag under Declined tab", testName = "TC_54", groups = {
			"P1" })
	public void primePaid_requestDeclineTag() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("meeka@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerDashboardUrl"));
		Assert.assertTrue(prime.verifydeclineTag(), "contact tag is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 55, description = "Verify Payment Failure DB Entry", testName = "TC_55", groups = { "P0" })
	public void prime_failureDBCheck() throws Exception {
		prime.visibiltyOfPrimeBanner();
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("6100002330@yopmail.com", "times@123");
		prime.changeCity();
		prime.clickOnSearch();
		prime.gotoHomePage();
		prime.primeVerificationOnBuyLatestTab();
		Assert.assertTrue(prime.continueWithBasicClickDB(), " PGI page is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 56, description = "Validate book a site visit DB entry when user submit the sloct from Approved tab", testName = "TC_56", groups = {
			"P0" })
	public void prime_verifyBookSiteVisitCTASlot() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("6100002330@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerDashboardUrl"));
		Assert.assertTrue(prime.validateBookSiteVisit(), " site visit is not available");
		prime.selectDateAndTime();
		DbPropertyValidation dbValidation = new DbPropertyValidation();
		dbValidation.validateBookSiteVisitDB();
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 57, description = "Validate prime grid from rent Thank you page", testName = "TC_57", groups = {
			"P0" })
	public void prime_verifyPrimeGridThankYou() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("6100002330@yopmail.com", "times@123");
		prime.clickOnRent();
		prime.clickOnSearch();
		prime.selectOwnerAndContactRent();
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 58, description = "Validate book a site visit DB entry when user submit the sloct from Approved tab", testName = "TC_58", groups = {
			"P0" })
	public void primePaid_verifyBookSiteVisitCTASlot() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("meeka@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("buyerDashboardUrl"));
		Assert.assertTrue(prime.validateBookSiteVisit(), " site visit is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 59, description = "Validate grid landing screen when user click on prime banner", testName = "TC_59", groups = {
			"P0" })
	public void primeAgent_verifyPrimeBanner() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("maan@yopmail.com", "times@123");
		driver.get(ConfigReader.getProperty("url"));
		Assert.assertTrue(prime.primeVerificationOnBuy(), " Prime banner is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 60, description = "Validate prime icon avaliabilty in  Response section", testName = "TC_60", groups = {
			"P0" })
	public void primeAgent_IconAvailability() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("maan@yopmail.com", "times@123");
		driver.get("https://www.magicbricks.com/bricks/getWantedAdsLeads.html?type=property");
		Assert.assertTrue(prime.verifyMbPrimeOnMMB(), " Prime banner is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 61, description = "Validate the landing screen when user click on prime banner", testName = "TC_61", groups = {
			"P0" })
	public void primeAgent_PrimeBannerClicked() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("maan@yopmail.com", "times@123");
		driver.get("https://www.magicbricks.com/bricks/getWantedAdsLeads.html?type=property");
		Assert.assertTrue(prime.primeVerificationOnGrid(), " Prime banner is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@Test(priority = 62, description = "Validate the grid landing scren when user click on free owner property", testName = "TC_62", groups = {
			"P0" })
	public void primeAgent_gridLandingScreen() throws Exception {
		AutoLoginUtils login = new AutoLoginUtils(driver);
		login.loginIfRequired("maan@yopmail.com", "times@123");
		driver.get("https://www.magicbricks.com/bricks/getWantedAdsLeads.html?type=property");
		prime.gotoHomePage();
		prime.clickOnSearch();
		prime.selectOwnerAndContactPrime();
		Assert.assertTrue(prime.primeVerificationOnSRP(), " Prime banner is not available");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		if (driver != null)
			driver.quit();
	}

}
