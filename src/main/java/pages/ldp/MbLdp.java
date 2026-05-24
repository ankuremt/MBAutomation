package pages.ldp;

import java.time.Duration;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import base.TestBase;
import oldutils.JavaScriptExecutorUtils;
import utils.ReportLogger;
import utils.ScrollUtils;
import utils.TabSwitch;
import utils.TestUtil;
import utils.WaitUtils;

public abstract class MbLdp extends TestBase {

	protected WebDriver driver;
	protected WebDriverWait wait;
	public ScrollUtils scrollUtils;
	public SoftAssert softAssert = new SoftAssert();
	// public SoftAssert softAssert;
	// private WebDriverWait wait = new WebDriverWait(driver,
	// Duration.ofSeconds(15)); we have added in Base LDP
	protected static final Logger logger = LogManager.getLogger(MbLdp.class);

	// ===============================
	// Abstract Methods
	// ===============================

	protected abstract By getAppCTA() throws Exception;;

	protected abstract By getSearchIcon() throws Exception;;

	protected abstract By getStickyContactCTA() throws Exception;;

	protected abstract By getMoreDetailsCTA() throws Exception;;

	protected abstract By getShowMoreCTA() throws Exception;;

	protected abstract By getLandmarkViewMore() throws Exception;;

	protected abstract By getDisclaimerReadMore() throws Exception;;

	protected abstract By getPlayStoreLink() throws Exception;;

	protected abstract By getSocialIcons() throws Exception;;

	protected abstract By getContactForm() throws Exception;;

	protected abstract By getAmenitiesContactCTA() throws Exception;;

	protected abstract By getContactFormHeading() throws Exception;;

	protected abstract By getBackButton() throws Exception;;

	protected abstract By homeLoanLinkMoredetails() throws Exception;;

	protected abstract By readMoreInAboutSection() throws Exception;;

	public abstract boolean isViewALLDetailsLinkFunctional() throws Exception;

	public abstract String clickReadmoreinAboutSectionmobile() throws Exception;

	public abstract boolean isOpenAppCTAVisible() throws Exception;

	public abstract boolean isCTABottomStickyCTAVisible(By Locator) throws Exception;

	public abstract By whitebottmCTA() throws Exception;

	public abstract By redbottmCTA() throws Exception;

	public abstract boolean isMobileContactWhiteCTAFuncational() throws Exception;

	public abstract boolean isMobileContactRedCTAFuncational() throws Exception;

	public abstract boolean isProjectNameClickableMobile() throws Exception;

	public abstract boolean isDeveloperNameClickableMobile() throws Exception;

	public abstract boolean isLocationNavigatedMobile() throws Exception;

	public abstract boolean openPreelsCard() throws Exception;

	public abstract boolean openAllPreels() throws Exception;

	public abstract boolean verifyNeighborhoodAppCTA() throws Exception;

	public abstract boolean verifyLandmarksNearProjectVisibleMobile() throws Exception;

	public abstract boolean isAmenitiesSectionVisibleMobile() throws Exception;

	public abstract boolean verifyAmenitiesContactCTA() throws Exception;

	public abstract boolean isHotspotSectionVisibleMobile() throws Exception;

	public abstract void clickViewAllProjectsLink() throws Exception;

	public abstract boolean compareProjectMobile() throws Exception;

	public abstract boolean verifySponsoredContactBuilderCTAMobile() throws Exception;

	public abstract int isOtherPropertiesVisibleMobile() throws Exception;

	public abstract int isOwnerPropertiesVisibleMobile() throws Exception;

	public abstract int isVerifiedPropertiesVisibleMobile() throws Exception;

	public abstract int isSimilarPremiumPropertiesVisible() throws Exception;

	public abstract String isHomeInteriorsExpoCardVisible() throws Exception;

	public abstract String isPBLBSectionVisibleMobile() throws Exception;

	public abstract String clickEmiCalculatorMobile() throws Exception;

	public abstract boolean isPreferredAgentsVisible() throws Exception;

	// ==============================
	// Locators
	// ==============================

	// --- Header / Links ---
	private By emiLink = By.xpath("//a[contains(@href,'emi_calculator')]");
	private By homeLoanAnyLink = By.xpath(
			"//a[normalize-space()='Need Home Loan? Check Eligibility' or normalize-space()='Can I afford it?']");

	// private By homeLoanLink = By.xpath("//a[normalize-space()='Need Home Loan?
	// Check Eligibility']");
	// private By homeLoanLinksecond = By.xpath("//a[normalize-space()='Can I afford
	// it?']");

	// Header Menu Locators
	private By headerBuy = By.xpath("//span[normalize-space()='Buy']");
	private By headerRent = By.xpath("//span[normalize-space()='Rent']");
	private By headerSell = By.xpath("//span[normalize-space()='Sell']");
	private By headerHomeLoans = By.xpath("//span[normalize-space()='Home Loans']");
	private By headerPostProperty = By.xpath("//a[@href='https://post.magicbricks.com/']");

	// Login user (Hi Name) locator - generic
	private By headerHiUser = By.xpath("//span[contains(normalize-space(),'Hi')]");

	// Shareform
	private By shareFormTitle = By.xpath("//div[contains(@class,'share-form-title')]");

	// property price
	private By propertyprice = By.xpath("(//div[@class='mb-ldp__dtls__price'])[2] | //div[@class='ldp-m__dtl__price']");
	private By projectNameLDP = By.xpath("(//a[@class='mb-ldp__dtls__body__list--link'])[2]");

	// Premium tag locator
	private By premiumProjectTag = By.xpath("//span[@class='mb-ldp__dtls__tags--premium']");

	private By superBuiltupUnitDropdownSqft = By.xpath("//span[normalize-space()='sqft']");
	private By hectareOption = By.xpath("//li[normalize-space()='hectare']");
	private By superBuiltupAreaBlock = By.xpath("//div[@class='mb-ldp__dtls__body__list']");

	private By seeAllAgentsLink = By.xpath("//a[normalize-space()='See all Agents']");

	// On Agent page (H1 text locator) - you already have this in your code, reuse
	// same locator:
	private By topagenth1text = By.xpath("//h1[@id='agentTitle']"); // update if your existing locator is different

	private By topagentRHSprofile = By.xpath("//a[normalize-space()='View Profile']");
	private By topagentRHSProperty = By.xpath("//a[normalize-space()='View Properties']");

	// prfereed agent Locators

	By howerOnAgentCard = By.xpath("//div[@class='mb-ldp__agent__card--content']");
	By clickOnAgent = By.xpath("//*[contains(text(),'View Details')]");
	// private By agentNameLdp = By.xpath("(//div[@class='text-bold aname'])[1]");
	private By agentNameLdp = By.xpath("((//div[contains(@class,'text-bold') and contains(@class,'aname')])[1] | "
			+ "//div[contains(normalize-space(),'Buyers Served')])[1]");
	private By agentNameDetail = By.xpath("//div[@class='agntbanner__agntname']");
	private By agentDetailPageReraText = By.xpath("//span[contains(@class,'mb-ldp__agent--actbtn') and text()='View Details']");

	/// hotspot swaper

	private By projectSwaper = By.xpath("//div[@id='prjhotspot-swiper-next']");
	private By ProjectlinkinPRKSection = By.xpath("(//div[@class='mb-ldp__prjhotspot__prjname'])[4]");

	// --- Share Property ---
	private By threeDots = By.xpath("//span[@class='mb-ldp__dtls__sort--doat']");
	private By sharebutton = By.xpath("//a[@id='submitReqBtn']");
	private By shareMenu = By.xpath("//li[normalize-space()='Share Property']");
	private By reportIssue = By.xpath("//li[normalize-space()='Report an issue']");
	private By sharePopup = By.xpath("//div[@id='fillSaveYourSearch']//div[@class='search-wrap m-r-f']");
	private By shareWhatsapp = By.xpath("//a[contains(@class,'share-whatsapp')]");
	private By shareFacebook = By.xpath("//a[contains(@class,'share-facebook')]");
	private By shareEmail = By.xpath("//a[contains(@class,'share-email')]");

	// --- Property Info ---
	private By propertyLocation = By
			.xpath("//div[@class='mb-ldp__dtls__title--text1']//a[@class='mb-ldp__dtls__title--link']");
	private By LdpImage = By.xpath("//span[@class=\"icon-video\"]");
	// By.xpath("//body[1]/div[1]/div[1]/div[1]/div[4]/div[2]/div[1]/div[1]/div[1]/section[1]/div[1]/div[3]/div[1]/div[1]/img[1]");
	private By LdpImagesecond = By.xpath(
			"//div[contains(@class,'mb-ldp__premium-dtls__photo-wrap')]//img");
	// By.xpath("(//img)[3]");
	private By signUppopuptext = By.xpath("//div[@class='glry-pop__txt']");
	private By signUppopup = By.xpath("//div[@class='glry-pop__body']");
	
	private By imageGallery =
			By.xpath("//div[contains(@class,'mb-ldp__premium-dtls__photo-wrap')]");
	
	private By imageGallery1 =
			By.xpath("//div[@class='mb-ldp__dtls__photo__fig posRel']");
	//div[@class='mb-ldp__dtls__photo__fig posRel']

	private By signUpPopup =
			By.xpath("//div[contains(text(),'unlocking these Photos')]");
	private By developerName = By.xpath(
			"//div[contains(@class,'list--label')] [normalize-space()='Builder' or normalize-space()='Developer' or normalize-space()='Builder Name'] /following-sibling::div[contains(@class,'list--value')]//a");
	// commercialcomplexname
	private By commercialcomplexName = By.xpath("//a[@class='mb-ldp__dtls__body__list--link']");
	private By projectName = By
			.xpath("(//a[@class='mb-ldp__dtls__body__list--link'][//div['mb-ldp__dtls__body__list--value']])[2]");
	private By projectNamesecond = By.xpath("//a[@class='mb-ldp__dtls__body__list--link']");

	// --- Contact & CTAs ---
	private By contactCTARed = By.xpath(
			"//div[@class='mb-ldp__action action--inline ']//a[@class='mb-ldp__action--btn large btn-red' and contains(normalize-space(), 'Contact')]");
	private By contactCTAWhite = By.xpath("//a[normalize-space()='Get Phone No.']");
	private By rhsContactCTA = By.xpath("//button[contains(@class,'contact-form__btn')]");

	private By contactform = By.xpath("//div[@class='contact-form__heading']");
	public By contactFormHeading = By
			.xpath("//div[@class='contact-form__heading'] | //div[@class='contact-continue-whatsapp__register-btn']");
	private By contactFormClose = By.xpath("//div[@class='contact-form__close']");

	// Homloanlinkin moredeatils
	// private By homeLoanLinkMoredetails = By.xpath("//a[normalize-space()='Apply
	// for Home Loan']");
	// DownLoad Brochuer In Aminity Section
	private By downloadBrochureCTAAminitySection = By.xpath("//span[@class='mb-ldp__amenities--download']");
	// private By downloadBrochureCTA = By.xpath("//a[@class='mb-ldp__action--btn
	// large btn-white']");
	private By downloadBrochureCTA = By.xpath("//a[@class='mb-ldp__action--btn large btn-white freecab']");

	private By downloadBrochurelinkCommercial = By.xpath("//span[@class='mb-ldp__about-proj__cta dwnldBroch']");
	private By getPhoneNoCTACTA = By.xpath("//a[normalize-space()='Get Phone No.']");
	private By downloadBrochureForm = By.xpath("(//div[contains(@class,'contact-form__heading')])[1]");
	// private By homeInteriorsCTA = By.xpath("//div[@class='id__offer__right']");
	private By homeInteriorsCTA = By
			.xpath("(//div[contains(text(),'Register for Home Interiors Expo to get furnishing')])[1]");
	private By homeInteriorsHeading = By.xpath("//div[@class='interior-search__heading']");
	private By contactAgentUnderMoreDetails = By
			.xpath("//a[contains(@class,'mb-ldp__action--btn') and contains(@class,'btn-red')]");
	// By.xpath("//div[contains(@class,'mb-ldp__more-dtl')]//a[contains(@class,'mb-ldp__action--btn')
	// and contains(normalize-space(),'Contact')]");
	private By exploreProjectLink = By.xpath("//a[normalize-space()='Explore Project']");
	// private By readMoreInAboutSeaction=
	// By.xpath("//span[@class='readMore-text']");
	private By downloadBrochureCTAAboutProject = By
			.xpath("//span[contains(@class,'mb-ldp__action--btn')][normalize-space()='Download Brochure']");
	private By compareProjectCTA = By.xpath("//span[contains(@class,'mb-ldp__about-proj__cta cmpPrj')]");
	private By compareProjectCTACommercial = By.xpath("//span[@class='mb-ldp__about-proj__cta cmpPrj']");
	private By compareLocalitiesCommercial = By.xpath("//a[normalize-space()='Compare Localities']");
	private By compareProjectCTAPageheading = By.xpath("//h1[normalize-space()='Compare Projects']");
	private By compareLocalitiesPageheading = By.xpath("//h1[normalize-space()='Compare Localities']");

	// prfereed agent Locators
	private By LandmarkVerify = By.xpath("//div[contains(@class,'mb-ldp__section__title--text1') and contains(.,'Landmarks Near')]");

	// Sponsored Builder CTA check

	private By SponsoredBuilderCTA = By.xpath("//div[@class='mb-ldp__itarget__card--content']");

	private By clickOnBuilderCTA = By
			.xpath("//div[contains(@class,'mb-ldp__itarget__card')]//span[contains(text(),'Contact Builder')]");
	private By verifyContactForm = By.xpath("//div[@class='contact-form__heading']");

	// verify home interior, book your spot

	private By homeInteriorCTACheck = By.xpath("(//a[@class='hiexpo-bnr__cta'])[1]");
	// ==============================

	// --- Section Elements ---
	// private By amenitiesViewAll =
	// By.xpath("//span[@class='mb-ldp__amenities--viewall']");
	protected By getAmenitiesViewAll() {
		return By.xpath("//span[@class='mb-ldp__amenities--viewall']");
	}

	private By amenitiesItem = By.xpath("//li[@class='mb-ldp__amenities__list--item']");
	private By hotspotProject = By.xpath("(//div[@class='mb-ldp__prjhotspot__prjname'])[1]");
	private By otherPropertiesCard = By.xpath("(//div[@class='mb-ldp__other-prop-near__card--graphic'])[1]");
	private By ownerPropertiesCard = By
			.xpath("(//div[contains(@class,'mb-ldp__owner-prop__card card-shadow-hover')])[1]");
	private By PropertiesMBCommercial = By
			.xpath("(//div[contains(@class,'swiper-slide')]//img[contains(@class,'img-lazy')])[1]");

	private By verifiedPropertiesCard = By
			.xpath("(//div[contains(@class,'mb-ldp__mb-verified-prop__card card-shadow-hover')])[1]");
	// private By
	// similarPropertiesCard=By.xpath("(//div[contains(@class,'mb-ldp__people-prop-view__card
	// card-shadow-hover')])[1]");
	private By similarPropertiesCard = By.xpath(
			"(//div[contains(@class,'mb-ldp__people-prop-view__card') and contains(@class,'card-shadow-hover')])[1] | "
					+ "//div[contains(@class,'mb-ldp__simProj__cardBlock--graphicSec')]//img[contains(@class,'img-lazy')] | "
					+ "//div[contains(@class,'swiper-slide') and contains(@class,'active')]//div[contains(@class,'similar-plot-near-proj__card') and contains(@class,'card-shadow-hover')]//img[contains(@class,'img-lazy')]");

	private By topInvestCard = By.xpath("(//div[@class='mb-ldp__top-invest__card--graphic'])[1]");
	private By topInvestCardSRPPageText = By.xpath("//div[@class='mb-srp__bnr-plot-corridor__title--text1']");

	private By peopleAlsoLikedVisible = By.xpath("//div[contains(@class,'people-also-liked')]");
	private By exploreLocalityLink = By.xpath("//a[contains(.,'Explore Locality')]");
	private By localityh1 = By.xpath("//div[@class='loc-det__blocks__heading']//h1");
	private By ratingSection = By.xpath("//div[@class='abtExtsn__rating--reviewsCount']");
	private By reviewSection = By.xpath("//div[@class='abtExtsn__rating--totalReviews']");

	// Price Trend section WebElement Locators
	private By priceTrendSection = By.xpath("//section[@id='pricTrendDiv']");
	private By priceTrendGraph = By.cssSelector("div.mb-ldp__price-trend__graph canvas");
	private By properyvaluation = By.xpath(
			"//a[contains(@href,'https://www.magicbricks.com/propertyservices/property-valuation')]//div[contains(@class,'mb-ldp__tool-help__card--content')]//div[contains(@class,'mb-ldp__action')]//span[contains(@class,'mb-ldp__action--link-red-arrow')][normalize-space()='Read more']");
	private By reraSection = By.xpath("//span[@class='reraRecords__cta']");
	private By reraWidget = By.xpath("//div[@class='rera__lockstate__heading']");
	private By PBLBSection = By.xpath(" (//img[@class='pdp__hibnr--img customLazy'])[1]");
	private By landmarksSection = By.xpath("//div[contains(@class,'landmarks')]");
	private By ownerPropertiesTag = By.xpath("//*[contains(text(),'Owner Properties Available Only on MB')]");
	private By verifiedTag = By.xpath("//*[contains(text(),'Verified on Magicbricks')]");
	private By similarProjectsSection = By.xpath("//div[contains(@class,'similar-projects')]");
	private By pblbSection = By.xpath("//*[contains(text(),'#PataBadloLifeBadlo')]");
	private By preferredAgentsSection = By.xpath("//div[contains(@class,'preferred-agents')]");
	private By toolsAdviceSection = By.xpath("//div[contains(@class,'tools-advice')]");
	private By seoLinks = By.xpath("//div[contains(@class,'seo-links')]");

	private By propertyServiceEmiCalculator = By.xpath("//a[normalize-space()='Home Loan Calculator']");
	private By propertyServiceHomeLoan = By
			.xpath("//a[@class='mb-ldp__tool-help__card__title'][normalize-space()='Home Loan']");
	private By propertyServiceinteriorBudget = By.xpath("//a[normalize-space()='Interiors Budget Estimator']");
	private By propertyServicePropertyValuation = By.xpath("//a[normalize-space()='Interiors Budget Estimator']");
	private By propertyServiceBesthomeloanOfferPlot = By.xpath("//a[normalize-space()='Best Home Loan Offers']");
	private By propertyServiceInvestmentHotspot = By
			.xpath("//a[@class='mb-ldp__tool-help__card__title'][normalize-space()='Investment Hotspot']");

	private By seeAllcorridorLink = By.xpath("//a[normalize-space()='See all Corridors']");
	// By.xpath("//div[normalize-space()='EMI Calculator']");

	/// Plot LDp
	private By viewOnMapCTA = By.xpath("//span[@class='mb-ldp__dtls__title--view-map view-map']");

	// Map canvas (strong indicator map is loaded)
	private By mapCanvas = By.xpath("//span[@class='mb-ldp__prop-map--btn']");
	private By zoom_btn = By.xpath("//a[normalize-space()='+']");

	// Mobile Locators
	private By sharelink = By
			.xpath("//div[@class='ldp-m__hero__header--rightSec']//div[@class='ldp-m__hero__icon share-icon']");
	private By LdpImageMobile = By
			.xpath("//div[@class='ldp-m__hero']//img[1] | //span[@class='ldp-m__hero__photo-count']");

	// ("//body[1]/div[1]/div[1]/div[1]/div[4]/div[2]/div[2]/img[1]");
	private By getAppText = By.xpath("//div[@class='vrf__getapp']");
	private By signUppopupMobile = By.xpath("//div[@class='glry-pop__body']");
	private By registerScreen = By.xpath("//div[@class='contact-continue-whatsapp__register-btn']");
	private By mobileSticky = By.xpath("//div[@class='footer-sticky-bottom__appdownload__button']");

	private By getSrpCardById(String dynamicId) {
		return By.xpath("//div[@id='" + dynamicId + "']");
	}

	// ==============================
	// Constructor
	// =============================

	public MbLdp(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		this.scrollUtils = new ScrollUtils(driver, 8);
	}

	// ==============================
	// Reusable Helpers
	// ==============================

	protected boolean isElementPresent(By locator) {
		try {
			WaitUtils.waitForElementVisible(driver, locator, 5);
			return driver.findElement(locator).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	protected void safeClick(By locator) {

		try {
			WaitUtils.waitForElementClickable(driver, locator, 10);
			driver.findElement(locator).click();

		} catch (Exception e) {

			WebElement el = driver.findElement(locator);

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", el);

			((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
		}
	}

	protected boolean isDisplayed(By locator) {
		try {
			WaitUtils.waitForElementVisible(driver, locator, 5);
			return driver.findElement(locator).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	protected void waitVisible(By locator) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	private void clickElement(By locator) {
		wait.until(ExpectedConditions.elementToBeClickable(locator));
		driver.findElement(locator).click();
	}

	private void waitForVisibility(By locator) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	private void switchToChildTab() throws InterruptedException {
		TabSwitch.tabswitchchild();
	}

	private void switchToParentTab() throws InterruptedException {
		TabSwitch.tabswitch();
	}

	private boolean verifyTextPresent(By locator, String expectedText) {
		String actualText = driver.findElement(locator).getText();
		return actualText.contains(expectedText);
	}

	// ==============================
	// Test Methods
	// ==============================

	public boolean isEmiLinkNavigated() throws InterruptedException {
		logger.info("Verifying EMI Link Navigation...");
		clickElement(emiLink);
		switchToChildTab();
		return driver.getCurrentUrl().contains("emi-calculator");
	}

	public boolean isHomeLoanLinkNavigated() throws InterruptedException {
		WaitUtils.explicit_wait(driver, homeLoanAnyLink);
		// scrollToElement(homeLoanAnyLink);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", driver.findElement(homeLoanAnyLink));

		switchToChildTab();
		return driver.getCurrentUrl().contains("homeloan");
	}

	/*
	 * public boolean isHomeLoanLinkNavigated() throws InterruptedException {
	 * logger.info("Verifying Home Loan Link Navigation...");
	 * 
	 * if (isElementPresent(homeLoanLink)) { clickElement(homeLoanLink); } else if
	 * (isElementPresent(homeLoanLinksecond)) { clickElement(homeLoanLinksecond); }
	 * else { Assert.fail("❌ Home Loan link not found on LDP page"); }
	 * 
	 * switchToChildTab(); return driver.getCurrentUrl().contains("homeloan"); }
	 */

	public boolean isPremiumProjectTagVisible() {
		try {
			WaitUtils.waitForElementVisible(driver, premiumProjectTag, 10);
			return driver.findElement(premiumProjectTag).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public String getprojectName() throws InterruptedException {
		Thread.sleep(2000);
		String projectName = driver.findElement(projectNameLDP).getText().toLowerCase();
		logger.info("Property price text: " + projectName);
		return projectName;

	}

	public int propertyPrice() throws InterruptedException {
		Thread.sleep(2000);
		String priceText = driver.findElement(propertyprice).getText().toLowerCase();
		logger.info("Property price text: " + priceText);

		// extract numeric part
		Matcher matcher = Pattern.compile("(\\d+(?:\\.\\d+)?)").matcher(priceText);

		double value = 0;
		if (matcher.find()) {
			value = Double.parseDouble(matcher.group());
		}

		if (priceText.contains("cr")) {
			value = value * 10000000; // 1 Cr = 1 crore = 10,000,000
		} else if (priceText.contains("lac") || priceText.contains("lakh")) {
			value = value * 100000; // 1 Lac = 100,000
		} else if (priceText.contains("k")) {
			value = value * 1000;
		}

		return (int) value;
	}

	public boolean isHeaderBuyVisible() {
		try {
			WaitUtils.waitForElementVisible(driver, headerBuy, 10);
			WaitUtils.waitForElementClickable(driver, headerBuy, 10);
			return driver.findElement(headerBuy).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public boolean isHeaderRentVisible() {
		try {
			WaitUtils.waitForElementVisible(driver, headerRent, 10);
			WaitUtils.waitForElementClickable(driver, headerRent, 10);
			return driver.findElement(headerRent).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public boolean isHeaderSellVisible() {
		try {
			WaitUtils.waitForElementVisible(driver, headerSell, 10);
			WaitUtils.waitForElementClickable(driver, headerSell, 10);
			return driver.findElement(headerSell).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public boolean isHeaderHomeLoanVisible() {
		try {
			WaitUtils.waitForElementVisible(driver, headerHomeLoans, 10);
			WaitUtils.waitForElementClickable(driver, headerHomeLoans, 10);
			return driver.findElement(headerHomeLoans).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public boolean isHeaderPostPropertyVisible() {
		try {
			WaitUtils.waitForElementVisible(driver, headerPostProperty, 10);
			WaitUtils.waitForElementClickable(driver, headerPostProperty, 10);
			return driver.findElement(headerPostProperty).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public boolean isHeaderHiUserVisible() {
		try {
			WaitUtils.waitForElementVisible(driver, headerHiUser, 10);
			return driver.findElement(headerHiUser).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public boolean selectSuperBuiltupUnitToHectare() {
		try {
			// 1) Capture old value
			WaitUtils.waitForElementVisible(driver, superBuiltupAreaBlock, 10);
			String beforeValue = driver.findElement(superBuiltupAreaBlock).getText().trim();

			reportLogger.info("Super Built-up Area BEFORE selection: " + beforeValue);

			// 2) Click dropdown (sqft)
			WaitUtils.waitForElementClickable(driver, superBuiltupUnitDropdownSqft, 10);
			driver.findElement(superBuiltupUnitDropdownSqft).click();

			// 3) Select hectare
			WaitUtils.waitForElementClickable(driver, hectareOption, 10);
			driver.findElement(hectareOption).click();

			Thread.sleep(1000); // wait for UI update

			// 4) Capture new value
			String afterValue = driver.findElement(superBuiltupAreaBlock).getText().trim();
			reportLogger.info("Super Built-up Area AFTER selection: " + afterValue);

			// ✅ Verification: value changed and contains hectare
			return !beforeValue.equalsIgnoreCase(afterValue) && afterValue.toLowerCase().contains("hectare");

		} catch (Exception e) {
			reportLogger.error("Failed to select hectare unit in Super Built-up Area dropdown : " + e.getMessage());

			return false;
		}
	}

	public boolean clickSeeAllAgentsAndValidate() {
		try {
			// ScrollUtils scrollUtils = new ScrollUtils(driver, 8);
			WebElement element = scrollUtils.scrollUntilVisible(seeAllAgentsLink);
			// Scroll into view if needed
			/*
			 * WebElement el = driver.findElement(seeAllAgentsLink); ((JavascriptExecutor)
			 * driver).executeScript("arguments[0].scrollIntoView({block:'center'});", el);
			 */
			// Click "See all Agents"
			WaitUtils.waitForElementClickable(driver, seeAllAgentsLink, 10);
			// driver.findElement(seeAllAgentsLink)
			element.click();

			Thread.sleep(3000);

			TabSwitch.tabswitchchild();
			// Validate Agent page heading contains "Agents in"
			WaitUtils.waitForElementVisible(driver, topagenth1text, 10);
			String topagentpagetext = driver.findElement(topagenth1text).getText();

			reportLogger.info("Agent page H1 text: " + topagentpagetext);

			return topagentpagetext.contains("Agents in");

		} catch (Exception e) {
			reportLogger.error("Failed in clickSeeAllAgentsAndValidate(): " + e.getMessage());
			return false;
		}
	}

	public boolean openNewProjectFromSection() throws Exception {
		Thread.sleep(1000);
		WebElement prjswiperNext = scrollUtils.scrollUntilVisible(projectSwaper);
		WaitUtils.waitForElementClickable(driver, projectSwaper, 10);
		prjswiperNext.click();

		WaitUtils.waitForElementClickable(driver, ProjectlinkinPRKSection, 10);
		driver.findElement(ProjectlinkinPRKSection).click();

		TabSwitch.tabswitchchild();
		new WebDriverWait(driver, Duration.ofSeconds(15)).until(ExpectedConditions.urlContains("pdpid"));
		return driver.getCurrentUrl().contains("pdpid");

	}

	/*
	 * public boolean topAgentrhscardviewProfileSection() throws Exception {
	 * 
	 * ScrollUtils scrollUtils = new ScrollUtils(driver, 8);
	 * 
	 * WebElement rhsAgentProfile =
	 * scrollUtils.scrollUntilVisible(topagentRHSprofile);
	 * 
	 * WaitUtils.waitForElementClickable(driver, topagentRHSprofile, 10);
	 * rhsAgentProfile.click();
	 * 
	 * // if opens in new tab TabSwitch.tabswitchchild(); Thread.sleep(2000);
	 * 
	 * String currentUrl = driver.getCurrentUrl();
	 * reportLogger.info("Top Agent Profile URL: " + currentUrl);
	 * 
	 * // ✅ generic URL validation return
	 * currentUrl.contains("/top-agent-details/"); }
	 */

	/*
	 * Moved to BaseLDP
	 * 
	 * public void safeClick(By locator) throws InterruptedException { try { // 1)
	 * Normal click WaitUtils.waitForElementClickable(driver, locator, 10);
	 * driver.findElement(locator).click();
	 * 
	 * } catch (org.openqa.selenium.ElementClickInterceptedException e) {
	 * 
	 * // 2) Scroll to center and try again WebElement el =
	 * driver.findElement(locator); ((JavascriptExecutor) driver).executeScript(
	 * "arguments[0].scrollIntoView({block:'center', inline:'nearest'});", el);
	 * Thread.sleep(1000);
	 * 
	 * try { el.click(); } catch (Exception ex) {
	 * 
	 * // 3) Final fallback: JS click ((JavascriptExecutor)
	 * driver).executeScript("arguments[0].click();", el); } } }
	 * 
	 */

	public boolean topAgentrhscardviewProfileSection() throws Exception {

		// ScrollUtils scrollUtils = new ScrollUtils(driver, 8);
		scrollUtils.scrollUntilVisible(topagentRHSprofile);

		safeClick(topagentRHSprofile);

		TabSwitch.tabswitchchild();
		Thread.sleep(2000);

		String currentUrl = driver.getCurrentUrl();
		reportLogger.info("Top Agent Profile URL: " + currentUrl);

		return currentUrl.contains("/top-agent-details/");
	}

	public void topAgentrhscardviewPropertyLink() throws Exception {

		// ScrollUtils scrollUtils = new ScrollUtils(driver, 8);

		// scroll until visible
		scrollUtils.scrollUntilVisible(topagentRHSProperty);

		// ✅ Safe click to avoid ElementClickInterceptedException
		safeClick(topagentRHSProperty);

		// if opens in new tab
		TabSwitch.tabswitchchild();
		Thread.sleep(2000);
	}

	public boolean topAgentrhscardviewPropertySection() throws Exception {
		// ScrollUtils scrollUtils = new ScrollUtils(driver, 8);
		WebElement rhsAgentProperty = scrollUtils.scrollUntilVisible(topagentRHSProperty);
		WaitUtils.waitForElementClickable(driver, topagentRHSProperty, 10);
		rhsAgentProperty.click();
		return false;

	}

	/*
	 * public String isShareFormOpened() throws InterruptedException {
	 * logger.info("Verifying Share Property Form..."); clickElement(threeDots);
	 * Thread.sleep(3000); clickElement(shareMenu); Thread.sleep(3000); //
	 * waitForVisibility(sharebutton); driver.switchTo().frame(0); String
	 * shareformtext= driver.findElement(By.
	 * xpath("(//div[@class='req-photo-title share-form-title'])[1]")).getText();
	 * return shareformtext; }
	 */

	private String openShareFormWithRetry(int attempts) {

		for (int i = 1; i <= attempts; i++) {
			try {
				// Always reset frame context
				driver.switchTo().defaultContent();

				// Open 3-dots menu
				WaitUtils.waitForElementClickable(driver, threeDots, 5);
				driver.findElement(threeDots).click();

				// Click Share Property
				WaitUtils.waitForElementClickable(driver, shareMenu, 5);
				driver.findElement(shareMenu).click();

				// Wait for iframe and switch safely
				WebElement iframe = WaitUtils.explicit_wait(driver, By.cssSelector("iframe"));
				driver.switchTo().frame(iframe);

				// Wait for Share form title
				WaitUtils.waitForElementVisible(driver, shareFormTitle, 10);

				String text = driver.findElement(shareFormTitle).getText();

				// Switch back safely
				driver.switchTo().defaultContent();
				return text;

			} catch (StaleElementReferenceException e) {
				logger.warn("Stale element detected while opening Share form. Retry attempt: " + i);
			} catch (Exception e) {
				logger.error("Error while opening Share form. Attempt: " + i, e);
			}
		}

		driver.switchTo().defaultContent();
		Assert.fail("Share Property form did not open after retries");
		return null;
	}

	public String isShareFormOpened() {
		logger.info("Verifying Share Property Form...");

		return openShareFormWithRetry(2);
	}

	public boolean openReportIssueModalAndValidate() {

		By popheading = By.xpath("//*[contains(normalize-space(),'Are the details of the listing correct')]");
		By yesBtn = By.xpath("//span[normalize-space()='Yes']");
		By noBtn = By.xpath("//span[normalize-space()='No']");
		By successHeading = By.xpath("//div[@class='mb-share-feed__title--text1']");

		for (int i = 1; i <= 2; i++) {
			try {
				driver.switchTo().defaultContent();

				// Open 3 dots menu
				WaitUtils.waitForElementClickable(driver, threeDots, 5);
				driver.findElement(threeDots).click();

				// Click Report an issue
				WaitUtils.waitForElementClickable(driver, reportIssue, 5);
				driver.findElement(reportIssue).click();

				// Validate question popup appears
				// WaitUtils.waitForElementVisible(driver, reportIssueQuestion, 10);

				// Validate Yes/No buttons exist
				WaitUtils.waitForElementVisible(driver, yesBtn, 5);
				WaitUtils.waitForElementVisible(driver, noBtn, 5);

				// Click YES
				WaitUtils.waitForElementClickable(driver, yesBtn, 5);
				driver.findElement(yesBtn).click();

				// Validate success heading text
				WaitUtils.waitForElementVisible(driver, successHeading, 10);
				String headingText = driver.findElement(successHeading).getText().trim();

				reportLogger.info("Report Issue YES popup heading: " + headingText);

				// ✅ Correct validation (exact expected text)
				return headingText.equalsIgnoreCase("Yes, all information is correct.");

			} catch (org.openqa.selenium.StaleElementReferenceException e) {
				logger.warn("Stale element detected while opening Report Issue modal. Retry attempt: " + i);
			} catch (Exception e) {
				logger.error("Error while validating Report Issue modal. Attempt: " + i + " Error: " + e.getMessage());
			}
		}

		return false;
	}

	public String isReportFormOpened() {
		logger.info("Verifying Share Property Form...");

		return openShareFormWithRetry(2);
	}

	public boolean areShareOptionsDisplayed() {
		logger.info("Verifying Share Options (WhatsApp/Facebook/Email)...");
		return isElementPresent(shareWhatsapp) && isElementPresent(shareFacebook) && isElementPresent(shareEmail);
	}

	public boolean isRportPropertyOptionsDisplayed() {
		logger.info("report the property");
		return isElementPresent(shareWhatsapp) && isElementPresent(shareFacebook) && isElementPresent(shareEmail);
	}

	public boolean isLocationNavigated() throws InterruptedException {
		logger.info("Verifying Property Location Navigation...");
		String location = getWordAfterComma(driver.findElement(propertyLocation).getText());
		clickElement(propertyLocation);
		switchToChildTab();
		System.out.println(location);
		// String location = getWordAfterComma(heading); // Hyderabad

		return driver.getCurrentUrl().toLowerCase().contains(location.toLowerCase());

	}

	// Used in above function
	public String getWordAfterComma(String text) {

		Pattern pattern = Pattern.compile("(?<=, ).+");
		Matcher matcher = pattern.matcher(text);

		if (matcher.find()) {
			return matcher.group().trim();
		} else {
			return null;
		}
	}

	public boolean isGalleryLocked() {

	    try {

	        // Wait for gallery visibility
	        WebElement gallery = new WebDriverWait(driver,
	                Duration.ofSeconds(15))
	                .until(ExpectedConditions
	                        .visibilityOfElementLocated(imageGallery1));

	        // Scroll to gallery
	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block:'center'});",
	                gallery);

	        Thread.sleep(5000);

	        // JS click (better for image galleries)
	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].click();",
	                gallery);

	        // Wait for signup popup
	        WebElement popup = new WebDriverWait(driver,
	                Duration.ofSeconds(10))
	                .until(ExpectedConditions
	                        .visibilityOfElementLocated(signUpPopup));
	        System.out.print(popup);

	        return popup.isDisplayed();

	    } catch (Exception e) {

	        System.out.println(
	                "Gallery lock validation failed : "
	                        + e.getMessage());

	        return false;
	    }
	}	
	
	public boolean isDeveloperNameClickable() throws InterruptedException {
		logger.info("Verifying Developer Name...");
		Thread.sleep(3000);
		String developerText = driver.findElement(developerName).getText();
		System.out.println(developerText);

		// Convert name to URL slug
		String expectedSlug = developerText.toLowerCase().replace(" ", "-");
		Thread.sleep(3000);
		clickElement(developerName);
		switchToChildTab();

		String currentUrl = driver.getCurrentUrl().toLowerCase();
		boolean devOk = currentUrl.contains(expectedSlug);

		return devOk;
	}

	// commercial complex link
	public boolean isommercialComplexLinkClickable() throws InterruptedException {
		logger.info("Verifying Developer Name...");
		Thread.sleep(3000);
		String commercialText = driver.findElement(commercialcomplexName).getText();
		System.out.println(commercialText);

		// Convert name to URL slug
		String expectedSlug = commercialText.toLowerCase().replace(" ", "-");
		clickElement(commercialcomplexName);
		switchToChildTab();

		String currentUrl = driver.getCurrentUrl().toLowerCase();
		boolean devOk = currentUrl.contains(expectedSlug);

		return devOk;
	}

	public boolean isProjectNameClickable() throws InterruptedException {

		try {
			logger.info("Verifying Project Name...");
			WaitUtils.waitForElementClickable(driver, projectNamesecond, 10);
			String projecttext = driver.findElement(projectName).getText();
			System.out.println(projecttext);

			// Convert name to URL slug
			String expectedSlug = projecttext.toLowerCase().replace(" ", "-");
			clickElement(projectName);
			switchToChildTab();

			String currentUrl = driver.getCurrentUrl().toLowerCase();
			boolean projOk = currentUrl.contains(expectedSlug);
			return projOk;
		}

		catch (Exception e) {

			logger.info("Verifying Project Name...");
			WaitUtils.waitForElementClickable(driver, projectNamesecond, 10);
			String projecttext = driver.findElement(projectNamesecond).getText();
			System.out.println(projecttext);

			// Convert name to URL slug
			String expectedSlug = projecttext.toLowerCase().replace(" ", "-");
			clickElement(projectNamesecond);
			switchToChildTab();

			String currentUrl = driver.getCurrentUrl().toLowerCase();
			boolean projOk = currentUrl.contains(expectedSlug);
			return projOk;
		}
	}

	public boolean isContactRedCTAFuncational() throws InterruptedException {
		logger.info("Verifying Primary Contact CTA...");
		Thread.sleep(2000);
		clickElement(contactCTARed);
		waitForVisibility(contactFormHeading);
		boolean formVisible = isElementPresent(contactFormHeading);
		driver.findElement(contactFormClose).click();
		return formVisible;
	}

	public boolean isContactWhiteCTAFuncational() throws InterruptedException {
		logger.info("Verifying Primary Contact CTA...");
		Thread.sleep(2000);
		try {
			clickElement(contactCTAWhite);
		} catch (Exception e) {
			clickElement(downloadBrochureCTA);
		}
		waitForVisibility(contactFormHeading);
		boolean formVisible = isElementPresent(contactFormHeading);
		driver.findElement(contactFormClose).click();
		return formVisible;
	}

	public boolean isRHSContactCTAFuncational() throws InterruptedException {
		logger.info("Verifying Primary Contact CTA...");
		Thread.sleep(2000);
		waitForVisibility(rhsContactCTA);
		clickElement(rhsContactCTA);
		waitForVisibility(contactFormHeading);
		boolean formVisible = isElementPresent(contactFormHeading);
		driver.findElement(contactFormClose).click();
		return formVisible;
	}

	public void contactpopupverify() {
		String formmessage = driver.findElement(contactform).getText();
		Assert.assertTrue(formmessage.contains("Fill out"));
		Assert.assertEquals(formmessage, "Fill out this one-time form");

	}

	public boolean isDownloadBrochureFunctional() throws InterruptedException {
		logger.info("Verifying Download Brochure CTA...");
		Thread.sleep(3000);
		WebElement link = scrollUtils.scrollUntilVisible(downloadBrochureCTA);
		link.click();
		waitForVisibility(downloadBrochureForm);
		boolean valid = verifyTextPresent(downloadBrochureForm, "Fill out this one-time form");
		driver.findElement(contactFormClose).click();
		return valid;
	}

	public void downloaddbrochurepopupverify() {
		String formmessage = driver.findElement(downloadBrochureForm).getText();
		Assert.assertEquals(formmessage, "Download brochure");

	}

	public boolean isRHSContactCTAFunctional() {
		logger.info("Verifying RHS Contact CTA...");
		clickElement(rhsContactCTA);
		waitForVisibility(contactFormHeading);
		boolean formVisible = isElementPresent(contactFormHeading);
		driver.findElement(contactFormClose).click();
		return formVisible;
	}

	public boolean isHomeInteriorsOfferDisplayed() throws InterruptedException {
		logger.info("Verifying Home Interiors Offer...");
		// Thread.sleep(3000);
		WaitUtils.waitForElementClickable(driver, homeInteriorsCTA, 10);
		// ScrollUtils scrollUtils = new ScrollUtils(driver, 8);
		scrollUtils.scrollUntilVisible(homeInteriorsCTA);
		// interiorElement.click();
		// JavaScriptExecutorUtils.scrollToElement(driver,homeInteriorsCTA);
		WaitUtils.waitForElementClickable(driver, homeInteriorsCTA, 10);
		driver.findElement(homeInteriorsCTA).click();
		switchToChildTab();
		// Thread.sleep(3000);
		boolean valid = driver.getCurrentUrl().contains("home-interior");
		// driver.close();
		// switchToParentTab();
		return valid;
	}

	public boolean isContactAgentUnderMoreDetailsFunctional() throws InterruptedException {

		logger.info("Verifying Contact Agent under More Details...");
		WebElement link = scrollUtils.scrollUntilVisible(contactAgentUnderMoreDetails);
		link.click();
		waitForVisibility(contactFormHeading);
		boolean valid = verifyTextPresent(contactFormHeading, "Fill out this one-time form");
		driver.findElement(contactFormClose).click();
		return valid;
	}

	public boolean isExploreProjectFunctional() throws InterruptedException {
		// Thread.sleep(3000);
		logger.info("Verifying Explore Project Link...");

		// ScrollUtils scrollUtils = new ScrollUtils(driver, 8);
		scrollUtils.scrollUntilVisible(exploreProjectLink);
		WaitUtils.waitForElementClickable(driver, exploreProjectLink, 10);
		clickElement(exploreProjectLink);
		switchToChildTab();
		boolean valid = driver.getCurrentUrl().contains("pdpid");
		return valid;
	}

	public String clickReadmoreinAboutSection() throws Exception {

		logger.info("Verifying Read more Link...");

		// ScrollUtils scrollUtils = new ScrollUtils(driver, 8);
		scrollUtils.scrollUntilVisible(readMoreInAboutSection());
		Thread.sleep(3000);
		WaitUtils.waitForElementClickable(driver, readMoreInAboutSection(), 10);
		clickElement(readMoreInAboutSection());
		WaitUtils.waitForElementClickable(driver, readMoreInAboutSection(), 10);
		String text = driver.findElement(readMoreInAboutSection()).getText();
		Thread.sleep(3000);
		return text;
	}

	public boolean downloadBrochureInAboutProject() throws InterruptedException {

		logger.info("Verifying Download Brochure CTA...");
		Thread.sleep(3000);

		WebElement link = scrollUtils.scrollUntilVisible(downloadBrochurelinkCommercial);
		waitForVisibility(downloadBrochurelinkCommercial);
		link.click();
		// clickElement(downloadBrochurelinkCommercial);
		waitForVisibility(downloadBrochureForm);
		boolean valid = verifyTextPresent(downloadBrochureForm, "Download");
		driver.findElement(contactFormClose).click();
		return valid;

		// return isElementPresent(downloadBrochureCTAAboutProject);
	}

	public boolean downloadBrochureInAboutProjectCommercial() throws InterruptedException {

		logger.info("Verifying Download Brochure CTA...");
		Thread.sleep(3000);
		WebElement link = scrollUtils.scrollUntilVisible(downloadBrochurelinkCommercial);
		link.click();
		Thread.sleep(2000);
		boolean valid = verifyTextPresent(downloadBrochureForm, "Download");
		driver.findElement(contactFormClose).click();
		return valid;

		// return isElementPresent(downloadBrochureCTAAboutProject);
	}

	public boolean compareProjectInAboutOptions() throws InterruptedException {

		logger.info("Verifying Compare Project Options...");
		Thread.sleep(3000);
		WebElement link = scrollUtils.scrollUntilVisible(compareProjectCTA);
		link.click();
		switchToChildTab();
		Thread.sleep(3000);
		waitForVisibility(compareProjectCTAPageheading);
		boolean valid = verifyTextPresent(compareProjectCTAPageheading, "Compare Projects");
		// driver.close();
		// switchToParentTab();
		return valid;

	}

	public boolean compareProjectInAboutOptionsCommercail() throws InterruptedException {

		logger.info("Verifying Compare Project Options...");
		// Thread.sleep(3000);
		// ScrollUtils scrollUtils = new ScrollUtils(driver, 20);
		// Scroll and wait until visible
		WebElement link = scrollUtils.scrollUntilVisible(compareProjectCTACommercial);
		link.click();

		switchToChildTab();
		// Thread.sleep(3000);
		waitForVisibility(compareProjectCTAPageheading);
		boolean valid = verifyTextPresent(compareProjectCTAPageheading, "Compare Projects");
		// driver.close();
		// switchToParentTab();
		return valid;

	}

	public boolean clickCompareLocalitiesCommercial() throws InterruptedException {

		logger.info("Verifying Compare Localities Options...");
		// Thread.sleep(3000);
		// ScrollUtils scrollUtils = new ScrollUtils(driver, 20);
		// Scroll and wait until visible
		WebElement link = scrollUtils.scrollUntilVisible(compareLocalitiesCommercial);
		link.click();

		switchToChildTab();
		// Thread.sleep(3000);
		waitForVisibility(compareLocalitiesPageheading);
		boolean valid = verifyTextPresent(compareLocalitiesPageheading, "Compare Localities");
		// driver.close();
		// switchToParentTab();
		return valid;
	}

	public boolean isAmenitiesSectionVisible() throws InterruptedException {
		WaitUtils.waitForElementClickable(driver, getAmenitiesViewAll(), 10);
		logger.info("Verifying Amenities Section...");
		// clickElement(amenitiesViewAll);
		safeClick(getAmenitiesViewAll());// newly added

		int size = driver.findElements(amenitiesItem).size();

		List<WebElement> amenities = driver.findElements(amenitiesItem);

		for (WebElement str : amenities) {
			// Use the getText() method to extract the visible text of the element
			logger.info("The amenity is: " + str.getText());
		}

		logger.info("the size of Amenitis section is " + size);

		return driver.findElements(amenitiesItem).size() > 0;
	}

	public boolean isHotspotSectionVisible() throws InterruptedException {
		logger.info("Verifying Hotspot Section...");
		clickElement(hotspotProject);
		switchToChildTab();
		boolean valid = driver.getCurrentUrl().contains("pdpid");
		// driver.close();
		switchToParentTab();
		return valid;
	}

	public int isOtherPropertiesVisible() throws InterruptedException {

		// ScrollUtils scrollUtils = new ScrollUtils(driver, 20);
		Thread.sleep(2000);
		// Scroll and wait until visible
		WebElement link = scrollUtils.scrollUntilVisible(otherPropertiesCard);
		link.click();

		// Switch window
		switchToChildTab();

		int price = propertyPrice();
		return price;

	}

	public int isPeopleAlsoLikedVisible() throws InterruptedException {

		logger.info("Verifying 'Similar Properties Available Only on MB'...");

		// ScrollUtils scrollUtils = new ScrollUtils(driver, 20);

		// Scroll and wait until visible
		WebElement link = scrollUtils.scrollUntilVisible(peopleAlsoLikedVisible);

		link.click();

		// Switch window
		switchToChildTab();

		int price = propertyPrice();
		return price;

	}

	public boolean isExploreLocalityFunctional() throws InterruptedException {
		logger.info("Verifying Explore Locality...");

		// ScrollUtils scrollUtils = new ScrollUtils(driver, 20);
		// By exploreLocality =
		// By.xpath("//section[@id='localityDetailTabId']//a[contains(@class,'mb-ldp__section__title--see-all')]");
		// Scroll and wait until visible
		WebElement link = scrollUtils.scrollUntilVisible(exploreLocalityLink);

		// Click only ONCE
		link.click();

		// Switch window
		switchToChildTab();

		// Validate Locality page heading
		String text = driver.findElement(localityh1).getText();
		boolean valid = text != null && !text.trim().isEmpty();

		return valid;
	}

	public double isRatingVisible() {

		logger.info("Verifying Rating Section...");

		// ScrollUtils scrollUtils = new ScrollUtils(driver, 20);

		// Scroll and wait until visible
		WebElement link = scrollUtils.scrollUntilVisible(ratingSection);

		String ratingText = link.getText().trim();
		logger.info("Property Rating is: " + ratingText);

		// Convert rating to decimal value (example: 4.1, 3.8 etc.)
		double value = Double.parseDouble(ratingText);
		return value;
	}

	public double isReviewVisible() {
		logger.info("Verifying Review  Section...");

		// ScrollUtils scrollUtils = new ScrollUtils(driver, 20);

		// Scroll and wait until visible
		WebElement link = scrollUtils.scrollUntilVisible(reviewSection);

		String reviewText = link.getText().trim();
		logger.info("Property Review is: " + reviewText);

		Matcher matcher = Pattern.compile("\\d+").matcher(reviewText);

		int number = 0;
		if (matcher.find()) {
			number = Integer.parseInt(matcher.group());
		}

		System.out.println(number);
		return number;
	}

	public boolean areLandmarksVisible() {
		logger.info("Verifying Landmarks Visibility...");
		return isElementPresent(landmarksSection);
	}

	public int isOwnerPropertiesVisible() throws InterruptedException {

		logger.info("Verifying 'Owner Properties Available Only on MB'...");
		Thread.sleep(3000);
		// ScrollUtils scrollUtils = new ScrollUtils(driver, 20);

		// Scroll and wait until visible
		WebElement link = scrollUtils.scrollUntilVisible(ownerPropertiesCard);
		Thread.sleep(3000);
		link.click();

		// Switch window
		switchToChildTab();

		int price = propertyPrice();
		return price;
		// return isElementPresent(ownerPropertiesTag);
	}

	public int isPropertiesMBCommercialVisible() throws InterruptedException {

		logger.info("Verifying 'Owner Properties Available Only on MB'...");
		Thread.sleep(3000);
		// ScrollUtils scrollUtils = new ScrollUtils(driver, 20);

		// Scroll and wait until visible
		WebElement link = scrollUtils.scrollUntilVisible(PropertiesMBCommercial);
		Thread.sleep(3000);
		link.click();

		// Switch window
		switchToChildTab();

		int price = propertyPrice();
		return price;
		// return isElementPresent(ownerPropertiesTag);
	}

	public int isVerifiedPropertiesVisible() throws InterruptedException {

		logger.info("Verifying 'Verfied Properties Available Only on MB'...");
		Thread.sleep(3000);
		// ScrollUtils scrollUtils = new ScrollUtils(driver, 20);

		// Scroll and wait until visible
		WebElement link = scrollUtils.scrollUntilVisible(verifiedPropertiesCard);
		Thread.sleep(3000);
		link.click();

		// Switch window
		switchToChildTab();

		int price = propertyPrice();
		return price;
		// return isElementPresent(ownerPropertiesTag);
	}

	public int isSimilarPropertiesVisible() throws InterruptedException {

		logger.info("Verifying 'Similar Properties Available Only on MB'...");
		Thread.sleep(4000);
		// ScrollUtils scrollUtils = new ScrollUtils(driver, 20);

		// Scroll and wait until visible
		WebElement link = scrollUtils.scrollUntilVisible(similarPropertiesCard);
		Thread.sleep(3000);
		link.click();

		// Switch window
		switchToChildTab();

		int price = propertyPrice();
		return price;
		// return isElementPresent(ownerPropertiesTag);
	}

	public void isInvestmentCorridorNavigationWorking() throws InterruptedException {

		logger.info("Verifying 'Similar Properties Available Only on MB'...");
		Thread.sleep(4000);
		// ScrollUtils scrollUtils = new ScrollUtils(driver, 20);

		// Scroll and wait until visible
		WebElement link = scrollUtils.scrollUntilVisible(topInvestCard);
		Thread.sleep(3000);
		link.click();

		// Switch window
		switchToChildTab();
		/*
		 * WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		 * wait.until(ExpectedConditions.visibilityOfElementLocated(
		 * topInvestCardSRPPageText)).isDisplayed();
		 * 
		 * String corridor_Text=driver.findElement(topInvestCardSRPPageText).getText();
		 * return corridor_Text;
		 */
		// return isElementPresent(ownerPropertiesTag);
	}

	public boolean isVerifiedTagVisible() {
		logger.info("Verifying 'Verified on Magicbricks' Tag...");
		return isElementPresent(verifiedTag);
	}

	public boolean isSimilarProjectsVisible() {
		logger.info("Verifying 'Properties in Similar Projects'...");
		return isElementPresent(similarProjectsSection);
	}

	public boolean isPriceTrendGraphLoaded() {
		logger.info("Verifying Price Trend Section visibility and graph load...");

		// Scroll to Price Trend block
		// ScrollUtils scrollUtils = new ScrollUtils(driver, 20);
		scrollUtils.scrollUntilVisible(priceTrendSection);

		String text = driver.findElement(By.xpath("//div[contains(text(),'Price Trends in ')]")).getText();
		// Wait for the chart canvas to appear
		logger.info("Price trend information  " + text);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		boolean visible = wait.until(ExpectedConditions.visibilityOfElementLocated(priceTrendGraph)).isDisplayed();

		logger.info("Price Trend graph visibility status: " + visible);
		return visible;
	}

	public boolean isPropertyValuationSection() throws InterruptedException {
		logger.info("Verifying Property Valuation Section...");
		// ScrollUtils scrollUtils = new ScrollUtils(driver, 20);
		WebElement link = scrollUtils.scrollUntilVisible(properyvaluation);
		Thread.sleep(3000);

		link.click();
		// Switch window
		switchToChildTab();

		return driver.getCurrentUrl().contains("property-valuation");

	}

	public String isRERASectionVisible() throws InterruptedException {
		logger.info("RERA Section...");

		Thread.sleep(3000);
		// Scroll to Price Trend block
		// scrollUtils = new ScrollUtils(driver, 20);
		WebElement link = scrollUtils.scrollUntilVisible(reraSection);
		Thread.sleep(3000);

		link.click();
		// clickElement(PBLBSection);
		switchToChildTab();
		scrollUtils.scrollUntilVisible(reraWidget);
		String reraText = driver.findElement(reraWidget).getText();
		return reraText;
	}

	public boolean isPBLBSectionVisible() throws InterruptedException {
		logger.info("Verifying #PataBadloLifeBadlo Section...");
		Thread.sleep(3000);
		// Scroll to Price Trend block
		// ScrollUtils scrollUtils = new ScrollUtils(driver, 20);
		WebElement link = scrollUtils.scrollUntilVisible(PBLBSection);
		Thread.sleep(3000);

		link.click();
		// clickElement(PBLBSection);
		switchToChildTab();

		return driver.getCurrentUrl().contains("patabadlolifebadlo");

	}

	public void clickEmiCalculator() throws InterruptedException {

		Thread.sleep(2000);
		// ScrollUtils scrollUtils = new ScrollUtils(driver, 8);
		WebElement emiElement = scrollUtils.scrollUntilVisible(propertyServiceEmiCalculator);
		emiElement.click();
	}

	public void clickpropertyServiceHomeLoan() throws InterruptedException {

		Thread.sleep(2000);
		// ScrollUtils scrollUtils = new ScrollUtils(driver, 8);
		WebElement emiElement = scrollUtils.scrollUntilVisible(propertyServiceHomeLoan);
		emiElement.click();
	}

	public void clickpropertyServiceHomeLoanPlot() throws InterruptedException {

		Thread.sleep(2000);
		// ScrollUtils scrollUtils = new ScrollUtils(driver, 8);
		WebElement emiElement = scrollUtils.scrollUntilVisible(propertyServiceBesthomeloanOfferPlot);
		emiElement.click();
	}

	public void clickpropertyServiceinteriorBudget() throws InterruptedException {

		Thread.sleep(2000);
		// ScrollUtils scrollUtils = new ScrollUtils(driver, 8);
		WebElement emiElement = scrollUtils.scrollUntilVisible(propertyServiceinteriorBudget);
		emiElement.click();
	}

	public void clickpropertyServicePropertyValuation() throws InterruptedException {

		Thread.sleep(2000);
		// ScrollUtils scrollUtils = new ScrollUtils(driver, 8);
		WebElement emiElement = scrollUtils.scrollUntilVisible(propertyServicePropertyValuation);
		emiElement.click();
	}

	public boolean clickHomeLoanLinkAndValidate() throws Exception {
		logger.info("Verifying Price Trend Section visibility and graph load...");

		// Scroll to Price Trend block
		// ScrollUtils scrollUtils = new ScrollUtils(driver, 20);
		WebElement homeloanLink = scrollUtils.scrollUntilVisible(homeLoanLinkMoredetails());

		homeloanLink.click();
		switchToChildTab();
		return driver.getCurrentUrl().contains("homeloan");
	}

	public boolean clickDownloadBrochureInAmenitiesSection() throws InterruptedException {

		logger.info("Verifying Price Trend Section visibility and graph load...");

		// Scroll to Price Trend block
		// ScrollUtils scrollUtils = new ScrollUtils(driver, 20);
		WebElement downloadbrochure = scrollUtils.scrollUntilVisible(downloadBrochureCTAAminitySection);

		downloadbrochure.click();
		waitForVisibility(downloadBrochureForm);
		boolean valid = verifyTextPresent(downloadBrochureForm, "Download");
		driver.findElement(contactFormClose).click();
		return valid;

	}

	public void clickpropertyServiceInvestmentHotspot() throws InterruptedException {

		Thread.sleep(2000);
		// ScrollUtils scrollUtils = new ScrollUtils(driver, 8);
		WebElement emiElement = scrollUtils.scrollUntilVisible(propertyServiceInvestmentHotspot);
		emiElement.click();

		logger.info("Clicked on property Service Investment Hotspot");
	}

	public void ClickisSeeAllCorridorsLinkWorking() throws InterruptedException {

		Thread.sleep(2000);
		// ScrollUtils scrollUtils = new ScrollUtils(driver, 8);
		WebElement emiElement = scrollUtils.scrollUntilVisible(seeAllcorridorLink);
		emiElement.click();

		logger.info("Clicked on See All corridor Link");
	}

	public boolean areSEOLinksVisible() {
		logger.info("Verifying SEO Links Section...");
		return isElementPresent(seoLinks);
	}

	public boolean isViewOnMapFunctional() throws InterruptedException {
		logger.info("Verifying View on Map functionality");

		// ScrollUtils scrollUtils = new ScrollUtils(driver, 8);
		WebElement element = scrollUtils.scrollUntilVisible(viewOnMapCTA);

		// Click "See all Agents"
		WaitUtils.waitForElementClickable(driver, viewOnMapCTA, 10);
		// driver.findElement(seeAllAgentsLink)
		element.click();
		Thread.sleep(3000);
		WebElement canvas = driver.findElement(zoom_btn);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", canvas);

		logger.info("View on Map widget loaded successfully");
		return true;
	}

	public String verifyLandmarksNearProjectVisible() {

		ScrollUtils scrollUtils = new ScrollUtils(driver, 8);
		
		WebElement landmarkCheck = scrollUtils.scrollUntilVisible(LandmarkVerify);

		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    wait.until(ExpectedConditions.visibilityOf(landmarkCheck));
		    
		// String expectedText = "Landmarks Near";
		String actualText = landmarkCheck.getText().trim();

		// logger.info("Expected Landmark text: " + expectedText);
		logger.info("Actual Landmark text found: " + actualText);

		return actualText;
		// softAssert.assertTrue(actualText.contains(expectedText),
		// "Expected text '" + expectedText + "' not found. Actual text: " +
		// actualText);

	}

	public String clickonPreferredAgentAndVerifyName() throws InterruptedException {

		// ScrollUtils scrollUtils = new ScrollUtils(driver, 8);

		// 1️ Get agent name from LDP page
		WebElement ldpNameEle = scrollUtils.scrollUntilVisible(agentNameLdp);
		// String agentNameLdp = ldpNameEle.getText().trim();
		// logger.info("Agent name on LDP page: " + agentNameLdp);

		// 2️ Hover and click "View Details"
		WebElement element = driver.findElement(howerOnAgentCard);
		Actions actions = new Actions(driver);
		actions.moveToElement(element).perform();

		WaitUtils.waitForElementClickable(driver, clickOnAgent, 10);
		driver.findElement(clickOnAgent).click();
		logger.info("Preferred Agent clicked");

		// 3️ Switch to new tab
		TabSwitch.tabswitchchild();
		// Thread.sleep(5000);

		// 4️ Get agent name from Agent Detail page (new locator) WebElement
		/*
		 * WebElement detailNameEle = driver.findElement(agentNameDetail); String
		 * agentNameDetail =detailNameEle.getText().trim();
		 * logger.info("Agent name on Detail page: " + agentNameDetail);
		 * 
		 * // 5️ Normalize text (safety) agentNameLdp = agentNameLdp.replaceAll("\\s+",
		 * " "); System.out.println("Agent Name in LDP Page "+ agentNameLdp);
		 * 
		 * agentNameDetail = agentNameDetail.replaceAll("\\s+", " ");
		 * System.out.println("Agent Name in Agent Detail Page "+ agentNameDetail);
		 */

		WaitUtils.waitForElementClickable(driver, agentDetailPageReraText, 10);
		//return driver.findElement(agentDetailPageReraText).getText();
		String reraText = driver.findElement(agentDetailPageReraText).getText();
		System.out.println(reraText);
		return reraText;
	}

	public void verifySponsoredContactBuilderCTA() throws InterruptedException {
		scrollUtils.scrollUntilVisible(By.xpath("//*[contains(text(),'Sponsored')]"));
		Thread.sleep(3000);
		WebElement element = scrollUtils.scrollUntilVisible(SponsoredBuilderCTA);
		Actions actions = new Actions(driver);
		actions.moveToElement(element).perform();

		logger.info("Hovered on Sponsored Builder card");

		Thread.sleep(3000);

		WebElement callBtn = wait.until(ExpectedConditions.elementToBeClickable(clickOnBuilderCTA));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", callBtn);

		logger.info("Clicked on Contact Builder CTA");

		// 5️⃣ Verify contact form heading AFTER click
		WebElement contactFormHeading = scrollUtils.scrollUntilVisible(verifyContactForm);

		String expectedText = "Fill out this one-time form";
		String actualText = contactFormHeading.getText().trim();

		logger.info("Expected Contact Form text: " + expectedText);
		logger.info("Actual Contact Form text: " + actualText);

		softAssert.assertTrue(actualText.contains(expectedText),
				"Contact form did not open. Actual text: " + actualText);
	}

	public void clickHomeInteriorsExpoCTAAndValidate() throws InterruptedException {

		// ScrollUtils scrollUtils = new ScrollUtils(driver, 8);

		WebElement homeInteriorCTA = scrollUtils.scrollUntilVisible(homeInteriorCTACheck);

		logger.info("CTA displayed: " + homeInteriorCTA.isDisplayed());
		logger.info("CTA enabled: " + homeInteriorCTA.isEnabled());

		homeInteriorCTA.click();
	}

	// --------------------------------------------MObile LDP Exclusive
	// Methods----------------------------------------------

	public String mobileisShareFormOpened() {

		logger.info("Verifying Share Property Form...");
		WaitUtils.waitForElementVisible(driver, sharelink, 10);
		safeClick(sharelink);
		// driver.findElement(sharelink).click();
		// Wait for iframe and switch safely
		WebElement iframe = WaitUtils.explicit_wait(driver, By.cssSelector("iframe"));
		driver.switchTo().frame(iframe);

		// Wait for Share form title

		// WaitUtils.waitForElementVisible(driver, shareFormTitle, 10);

		String text = driver.findElement(shareFormTitle).getText();

		// Switch back safely
		driver.switchTo().defaultContent();
		return text;

		// return openShareFormWithRetry(2);
	}

	public boolean isGalleryLockedMObile() throws InterruptedException {

		logger.info("Verifying Locked Image Gallery...");
		Thread.sleep(2000);
		WaitUtils.waitForElementClickable(driver, LdpImageMobile, 10);
		driver.findElement(LdpImageMobile).click();
		// clickElement(LdpImageMobile);
		// switchToChildTab();
		WaitUtils.waitForElementClickable(driver, getAppText, 10);
		String popuptext = driver.findElement(getAppText).getText();

		// return actualText.contains(expectedText);

		return popuptext.equals("Get the App");

	}

	public Boolean verifyStickyOpenApp() throws InterruptedException {

		logger.info("Verifying Sticky Link...");

		// ScrollUtils scrollUtils = new ScrollUtils(driver, 8);
		scrollUtils.scrollUntilVisible(mobileSticky);
		WaitUtils.waitForElementClickable(driver, mobileSticky, 10);
		clickElement(mobileSticky);
		switchToChildTab();
		System.out.println(driver.getCurrentUrl());
		return driver.getCurrentUrl().contains("deferredDeepLinkApp.html");
	}

	public boolean clickGetAppCTA() {

		// By getAppCTA = By.xpath("//div[contains(@class,'mb-getapp--action')]");

		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		JavascriptExecutor js = (JavascriptExecutor) driver;

		for (int attempt = 0; attempt < 3; attempt++) {
			try {

				// ✅ Always locate fresh element
				WebElement cta = wait.until(ExpectedConditions.presenceOfElementLocated(getAppCTA()));

				wait.until(ExpectedConditions.elementToBeClickable(cta)).click();

				// ✅ Validate URL (deep link)
				String url = driver.getCurrentUrl();
				System.out.println("URL after click: " + url);

				return url.contains("deferredDeepLinkApp") || url.contains("mbtrk") || url.contains("intent");
			} catch (StaleElementReferenceException e) {
				System.out.println("🔁 Stale element, retrying... " + attempt);

			} catch (Exception e) {
				System.out.println("Retry due to: " + e.getMessage());
			}
		}

		throw new RuntimeException("❌ Failed to click Get App CTA after retries");
	}

	public boolean clickSearchIcon() throws Exception {

		safeClick(getSearchIcon());
		return true;
	}

	public boolean verifyDisclaimerExpand() throws Exception {

		scrollUtils.scrollUntilVisible(getDisclaimerReadMore());
		WaitUtils.waitForElementVisible(driver, getDisclaimerReadMore(), 10);
		WebElement element = driver.findElement(getDisclaimerReadMore());
		return element.isDisplayed();
	}

	public boolean verifyAppStoreNavigation() throws Exception {

		safeClick(getPlayStoreLink());
		return driver.getCurrentUrl().contains("play.google");
	}

	public boolean verifySocialMediaNavigation() throws Exception {

		return driver.findElements(getSocialIcons()).size() > 0;
	}

	public boolean clickBackButton() throws Exception {

		safeClick(getBackButton());

		return true;
	}

	public String extractSrpCards(int cardIndex) throws InterruptedException {
		Thread.sleep(2000);
		List<WebElement> cards = driver.findElements(By.cssSelector("div.mb-srp-m__card"));
		String selectedCardId = null;

		for (int i = 0; i < cards.size(); i++) {
			WebElement card = cards.get(i);
			String cardId = card.getAttribute("id");

			String title = "";
			String price = "";

			try {
				title = card.findElement(By.cssSelector("h2.mb-srp-m__card--title")).getText();
			} catch (Exception e) {
				title = "N/A";
			}

			try {
				price = card.findElement(By.cssSelector(".mb-srp-m__card__head")).getText().replaceAll("\\s+", " ")
						.trim();
			} catch (Exception e) {
				price = "N/A";
			}

			// If this is the cardIndex, store its ID
			if (i == cardIndex) {
				selectedCardId = cardId;
			}
		}

		if (cardIndex >= cards.size()) {
			System.out.println("Card index " + cardIndex + " is out of bounds!");
		}

		return selectedCardId;
	}

	public void openSrpCard(String cardId) throws InterruptedException {

		Thread.sleep(1000);
		TestUtil.scrollToElementIntoViewJs(driver, getSrpCardById(cardId));
		TestUtil.scrollToElementJs(driver, getSrpCardById(cardId));
		driver.findElement(getSrpCardById(cardId)).click();
		Thread.sleep(4000);

	}

	public abstract String preferedAgentViewDetails() throws Exception;

	public abstract void preferedAgentViewProperties() throws Exception;

}
