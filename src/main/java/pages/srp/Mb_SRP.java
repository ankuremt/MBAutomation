package pages.srp;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
//import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import base.TestBase;
import oldutils.JavaScriptExecutorUtils;
import utils.ScrollUtils;
import utils.TabSwitch;
import utils.TestUtil;
import utils.WaitUtils;

public abstract class Mb_SRP extends TestBase {

	protected WebDriver driver;
	protected WebDriverWait wait;
	public ScrollUtils scrollUtils;
	public static int num1;
	public static int num2;
	public static String str;
	public static String owner = "Contact Owner";
	public static String agent = "Contact Agent";
	public static String builder = "Contact Builder";

	// ------------------------Abstract
	// Methods--------------------------------------

	protected abstract By getContactRedCTA();

	protected abstract By getContactWhiteCTA();

	protected abstract By getSortDropdown();

	protected abstract By getSortLowToHigh();

	protected abstract By getSortHighToLow();

	protected abstract By getPropertyCard();

	protected abstract By getShareIcon();

	protected abstract By getShortlistIcon();

	protected abstract By getMoreFiltersTab();

	protected abstract By getViewPropertiesCTA();

	protected abstract By getProjectNameLink();

	protected abstract By getLoanEligibilityCTA();

	protected abstract By getViewMoreDropdown();

	protected abstract By getPropertyTitle();

	protected abstract By getBreadcrumb();

	public abstract By getpropertypelocatorflat();

	public abstract By getpropertypelocatorVilla();

	public abstract By getpropertypelocatorPlot();

	public abstract void mobilebhkFilter(String string) throws InterruptedException;

	public abstract void srpSearchOnMsite(String string) throws InterruptedException;

	public abstract void mobileLocalityFilter(String locality) throws InterruptedException;

	public abstract void mobileBudgetFilter(String string, String string2) throws InterruptedException;

	public abstract void applyBHKBottomFilter() throws InterruptedException;

	public abstract void mobilepropertytypeFlat() throws InterruptedException, Exception;

	public abstract void mobilepropertytypeVilla() throws InterruptedException, Exception;

	public abstract void mobilepropertytypePlot() throws InterruptedException, Exception;

	public abstract void mobilepropertytypeAll() throws InterruptedException, Exception;

	protected abstract By contactCTA();

	public abstract List<String> mobileGetContactCTATexts() throws Exception;

	public abstract void mobilefilterPostedBy(String string) throws Exception;

	public abstract void isMostRecentSortIconVisible() throws Exception;

	public abstract void isLowToHighSortIconVisible() throws Exception;

	public abstract void isHighToLowSortIconVisible() throws Exception;

	public abstract void topFilter(String string) throws Exception;

	public abstract boolean magicHomesAssertion() throws Exception;

	public abstract String topFilterSRPAssertion() throws Exception;

	public abstract boolean mostRecent() throws Exception;

	public abstract void clickViewResultButton() throws Exception;

	public abstract void mobileCoveredAreaTopFilter(String string, String string2);

	public abstract boolean isWhiteCTAVisible() throws Exception;

	public abstract boolean isRedCTAVisible() throws Exception;

	public abstract void clickBottomTrayNewProject() throws Exception;

	public abstract boolean isOpenAppCTAVisible() throws Exception;

	public abstract boolean isGetAppCTAVisible() throws Exception;

	public abstract boolean isInteriorBannerDisplayed() throws Exception;

	public abstract boolean verifyPropertyDropdown() throws Exception;

	public abstract boolean isJustOutandViewdTagVisible() throws Exception;

	public abstract void verifyProjectLDPfromSRP() throws Exception;

	public abstract void clickViewAllProjectsLink() throws Exception;

	public abstract By propertyCard() throws Exception;

	public abstract By sponseredCard() throws Exception;

	public abstract boolean srpLDPpricecomparison(By locator) throws Exception;

	public abstract String switchToRentTab() throws Exception;

	public abstract String switchToBuyTab() throws Exception;

	public abstract boolean clickShareIcon() throws Exception;

	public abstract boolean isHomeLoanCTAVisible() throws Exception;

	public abstract void isFloatingFilterVisible() throws Exception;

	public abstract String srpHeadingText() throws Exception;

	public abstract boolean isTopPostPropertyCardVisible() throws Exception;

	public abstract boolean isSimilarSectionVisible() throws Exception;

	public abstract boolean isMagicHomicCardClick() throws Exception;

	public abstract void mobileBottomBudgetFilter(String string, String string2) throws Exception;
	public abstract String pdptext();

	// ✅ Locators main Heading of SRP Page
	private By srpSearchCount = By.xpath("//div[contains(text(),' results |')]");
	private By srpSearchH1 = By.xpath("//h1[@class='mb-srp__title--text1']");
	private By breadcrumb = By.xpath("//ul[@class='mb-srp__breadcrumb__list']/li[1]");

	// By.xpath("//h1[contains(text(),'BHK Flats')]");

	// locators for posted by fields
	private By postedByFilter = By.xpath(
			"//div[@class='title-ellipsis'][normalize-space()='Posted By']");
	private By ownerTag = By.xpath("//label[@for='inputListings_inputListings_I']");
	private By agentTag = By.xpath("//label[normalize-space()='Brokers']");
	private By builderTag = By.xpath("//label[@for='inputListings_inputListings_B']");

	private By doneCTA = By.xpath(
			"//div[contains(@class,'activeFilter')]//div[normalize-space()='Done'] | (//div[@class='filter__component__cta-done'])[6]");
	private By overlayClick = By.xpath("//div[@class='filter-overlay show']");
	private By ContactCTAWhite = By.xpath("(//span[@class='mb-srp__action--btn medium btn-white'])[2]");
	private By ContactCTAWhitesecond = By.xpath(
			"//span[@class='mb-srp__action--btn medium btn-white btn-black wi-whatsapp'][normalize-space()='Get Phone No.']");
	private By contactCTARed = By.xpath("(//span[@class='mb-srp__action--btn medium btn-red'])[2]");
	private By srpCard = By.xpath("//div[contains(@class,'mb-srp__card__info mb-srp__card__info-withoutburger')]");
	private By topLocalities = By.xpath("//div[contains(@class,'title-ellipsis')][normalize-space()='Top Localities']");
	private By propertyRate = By.xpath("(//div[@class='mb-srp__card__price--amount'])[1]");
	private By updatedTodayText = By.xpath("//div[contains(text(),'Updated today')]");

	// private By contactCTA =By.xpath("//*[@class='mb-srp__action--btn medium
	// btn-red']");

	// sort by dropdown
	private By sortByDropdown = By.xpath("//div[@class='mb-srp__tabs__sortby--title']");
	private By sortLowToHigh = By.xpath("//li[normalize-space()='Price - Low to High']");
	private By sortHighToLow = By.xpath("//li[normalize-space()='Price - High to Low']");
	private By magicHomeTab = By.xpath("//a[normalize-space()='New Projects']");
	private By topAgentTab = By.xpath("//a[normalize-space()='Top Agents']");
	private By topagenth1text = By.xpath("//h1[@id='agentTitle']");
	private By mostRecent = By.xpath("//li[normalize-space()='Most Recent']");
	private By addMore = By.xpath("//input[@placeholder='Add More']");
	private By cancelKeyword = By.xpath("//div[@class='auto-suggest__tag-close']");
	private By enterKeyword = By.xpath("//input[@placeholder='Enter City, Locality, Project']");
	private By firstSuggestion = By.xpath(
			"//body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/div[2]/span[1]");
	// By.xpath("(//span[contains(@class,'auto-suggest__')])[1]");
	private By clickOutside = By.xpath("//div[@class='autosuggest-overlay show']");
	private By srpHeading = By.xpath("//h1[@class='mb-srp__title--text1']");

	//
	private By commercialComplextTab = By.xpath("//a[normalize-space()='Commercial Complex']");

	// Property Type Buy Rent
	By propertytype = By
			.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[3]/div[1]/div[1]/div[1]");
	// By propFlat =
	// By.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[3]/div[1]/div[2]/div[1]/div[2]/div[1]/label[1]");
	// By propHouseVilla =
	// By.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[3]/div[1]/div[2]/div[1]/div[2]/div[2]/label[1]");
	// By propPlotLand =
	// By.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[3]/div[1]/div[2]/div[1]/div[2]/div[3]/label[1]");

	// BHK locators
	private By BHK_filter = By.xpath("//div[@class='title-ellipsis'][normalize-space()='BHK']");
	private By oneBHk = By.xpath("//label[@for='bhk_11700']");
	private By twoBHk = By.xpath("//label[@for='bhk_11701']");
	private By threeBHk = By.xpath("//label[@for='bhk_11702']");
	private By fourBHk = By.xpath("//label[@for='bhk_11703']");
	private By fiveBHk = By.xpath("//label[@for='bhk_11704']");

	private By srpPriceTag = By.xpath("//div[contains(@class,'mb-srp__card__price--amount')]");

	// === Image Gallery & Social Share Locators ===

	private By shareicon = By.xpath("(//span[@class='mb-srp__card__share--icon'])[1]");
	private By whatsappShareIcon = By.xpath("//*[name()='path' and contains(@d,'m42.32286,')]");
	// By.xpath("//a[contains(@class,'share-whatsapp')]");
	private By facebookShareIcon = By.xpath("//*[name()='path' and contains(@d,'M34.1,47V3')]");
	// By.xpath("//a[contains(@class,'share-facebook')]");
	private By twitterShareIcon = By.xpath("//*[name()='path' and contains(@d,'M 41.116 1')]");
	// By.xpath("//a[contains(@class,'share-twitter')]");
	private By emailShareIcon = By.xpath("//*[name()='path' and contains(@d,'M17,22v20h')]");
	// By.xpath("//a[contains(@class,'share-email')]");

	private By propertyPhoto = By.xpath("(//div[contains(@class,'mb-srp__card__photo')])[2]");
	private By galleryOverlay = By.xpath("//img");
	private By clickImage = By.xpath("(//img)[1]");
	private By nextButton = By.xpath("//div[@class='arrow rightArrow']");
	private By prevButton = By.xpath("//div[@class='arrow leftArrow']");
	private By contactCTAInGallery = By.xpath(
			"//div[contains(@class, 'slider-container')]//button[contains(@class, 'btn') and contains(@class, 'btn-red')][contains(normalize-space(), 'Contact')]");
	private By contactform = By.xpath("//div[@class='contact-form__heading']");
	private By newHomesTabSearchProject = By.cssSelector("input[placeholder='Search Project']");

	///////////////////////////////// Plot Locators////////////////////////////////

	private By propertyTypePlot = By
			.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[4]/div[1]/div[1]/div[1]");
	private By propertyTypePlotLand = By.xpath(
			"/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[4]/div[1]/div[2]/div[1]/div[2]/div[1]/label[1]");
	// By.xpath("//label[normalize-space()='Plot/Land']");
	private By propertyTypeCommercialLand = By.xpath(
			"/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[4]/div[1]/div[2]/div[1]/div[2]/div[2]/label[1]");
	// By.xpath("//label[normalize-space()='Commercial Land']");
	private By propertyTypeAgriculturalLand = By.xpath("//label[normalize-space()='Agricultural Land']");
	private By purposefilter = By
			.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[1]");
	private By purposefilterYes = By.xpath(
			"/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[2]/div[1]/div[2]/div[1]/div[2]/div[1]/label[1]");
	private By purposefilterNo = By.xpath(
			"/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[2]/div[1]/div[2]/div[1]/div[2]/div[2]/label[1]");

	///////////// commercial filters//////////////////////////////
	///
	private By propertyTypeCommmercial = By
			.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[1]");
	private By officeSpace = By.xpath("//label[normalize-space()='Office Space']");
	private By shopShowroom = By.xpath("//label[normalize-space()='Shop/Showroom']");
	private By commercialLand = By.xpath("//label[normalize-space()='Commercial Land']");
	private By warehouseGodown = By.xpath("//label[normalize-space()='Warehouse/ Godown']");
	private By industrialBuilding = By.xpath("//label[normalize-space()='Industrial Building']");
	private By industrialShed = By.xpath("//label[normalize-space()='Industrial Shed']");
	private By coworkingSpace = By.xpath("//label[normalize-space()='Coworking Space']");

	private By businessType = By.xpath("//div[contains(@class,'title-ellipsis')][normalize-space()='Business Type']");
	private By bussinessOptionJwelleryBuy = By.xpath("//div[@class='filter-business__item Jewellery-Shop']");
	private By seatsFilter = By.xpath("//div[@class='title-ellipsis'][normalize-space()='Seat(s)']");
	private By seatsFilterinput = By.id("comSeat");

	// =================== Newly added locators for buy /Rent
	// More Filters

	private By moreFiltersTab = By.xpath("//div[@class='filter__component__title more-title']");
	private By postedByMoreFilter = By.xpath(
			"//div[@id='moreFilter_7']//div[@class='filter__common__component__title'][normalize-space()='Posted By']");
	private By OwnerMoreFilter = By.xpath("//label[@for='inputListings_I']");
	private By agentMoreFilter = By.xpath("//label[normalize-space()='Agents']");
	private By builderMoreFilter = By.xpath("//label[normalize-space()='Builders']");
	private By viewPropertiesCTA = By.xpath("//div[@class='filter__component__btn']");
	private By clearAllMoreFilters = By.xpath("//div[@class='filter__component__more-fixed__clear-filter']");
	private By applyMoreFiltersBtn = By
			.xpath("//span[normalize-space()='Apply'] | //div[contains(text(),'More Filters')]");

	// Shortlist

	// private By shortlistIcon =
	// By.xpath("(//span[@class='mb-srp__card__sort--icon'])[1]");
	private By shortlistPopupMsg = By.xpath("//div[@class='mbform-otf__heading']");

	// Property Card dropdowns
	// Dropdown icon on property card (circled one)
	private By propertyCardDropdown = By.xpath(
			"(//div[starts-with(@id,'propertiesAction')]//div[contains(@class,'mb-srp__card__summary__action')])[5]");

	// After dropdown opens - details list items (you may adjust locator slightly
	// based on DOM)
	private By expandedDetailItems = By.xpath(
			"(//div[starts-with(@id,'propertiesAction')])[5] //div[contains(@class,'mb-srp__card__summary__list--item')]");

	private By viewMoreDropdown = By
			.xpath("(//span[contains(@class,'readmore') and normalize-space()='Read more'])[1]");
	// By.xpath("(//div[starts-with(@id,'cardid')]//p[contains(text(),'is available
	// for Sale')])[5]");

	// Project Name
	private By projectNameLink = By.xpath("(//div[contains(@class,'mb-srp__card')]//h2/following::a)[1]");
	// Loan Eligibility CTA on SRP card
	private By loanEligibilityCTA = By.xpath("(//a[contains(text(),'Check Loan Eligibility')])[1]");

	// Property Title
	private By propertyTitleLink = By
			.xpath("//div[contains(@class,'mb-srp__card') and contains(@class,'preferred-agent')]//h2[@title] | "
					+ "//div[contains(@class,'mb-srp__card') and contains(@class,'card-luxury')]//h2[@title]");

	private By firstSrpCardPrice = By
			.xpath("(//div[starts-with(@id,'cardid')]//div[contains(@class,'mb-srp__card__price--amount')])[1]");

	// New Projects section
	private By newProjectsSectionCard = By.xpath("(//section[contains(.,'New Projects')]//a)[1]");
	private By viewAllNewProjects = By.xpath("//div[contains(@class,'mb-srp__newproj__viewall')]");
	private By newprojSwiperNext = By.xpath("//div[@id='newprojs-swiper-next']");
	private By ProjectlinkinPRKSection = By.xpath("(//img)[12]");

	// Home loan eligibility section (Need Home Loan)
	private By monthlyIncomeDrop = By.xpath("//a[normalize-space()='Check Home Loan Eligibility']");
	private By eligibilityCTA = By.xpath("//a[contains(text(),'Check Eligibility')]");

	// RHS Cards
	private By rhsPropertyCard = By.xpath(
			"(//img[contains(@alt,' BHK') and not(contains(@alt,'Flat')) and not(contains(@alt,'Apartment'))])[1]");
	private By rhsPreferredAgentViewDetail = By.xpath("(//a[normalize-space()='View Profile'])[1]");
	private By rhsPpostpropertycard = By.xpath("//span[@class='mb-srp-pProp__cta']");
	private By rhsBuyFirstcard = By.xpath("//img[@class='customLazy mb-srp__bankbanner__img']");
	private By rhsPropertyViewDetail = By.xpath("//div[contains(@class,'rhs')]//a[contains(text(),'View detail')]");
	private By rhsSectionContainer = By.xpath("//div[contains(@class,'mb-srp__right')]");

	// Share link extraction
	private By shareIcon = By.xpath("(//span[contains(@class,'mb-srp__card__share--icon')])[1]");
	private By sharePopupLink = By.xpath("//div[contains(text(),'Share Property')]");

	// =================Newly added locators RENT SRP SPECIFIC LOCATORS
	// =================

	// SRPRent_TC_74 - Security Deposit below price
	private By securityDepositLink = By.xpath("(//div[contains(text(),'Security Deposit')])[1]");
	// private By securityDepositPopup = By.xpath("//div[contains(@class,'popup')
	// and contains(.,'Security')]");
	private By securityDepositPopup = By.xpath("//div[contains(text(),'Monthly Charges')]");
	private By firstMonthRentText = By
			.xpath("//*[contains(text(),'First month') or contains(text(),'first month') or contains(text(),'Total')]");
	private By popupCloseBtn = By.xpath("//a[@class='mb-srp__card__tooltip--close']");

	// SRPRent_TC_76 - Shortlist icon at top (converted case)
	private By shortlistTopIcon = By.xpath("//a[contains(@href,'shortlist') or contains(@class,'shortlist')]");
	private By buyerDashboardHeading = By.xpath(
			"//*[contains(text(),'Dashboard') or contains(text(),'Shortlisted') or contains(text(),'Contacted')]");

	// SRPRent_TC_77 - Know more link on property image
	private By knowMoreLink = By.xpath("(//div[contains(text(),'Know More ')])[1]");
	private By agentPopup = By.xpath("(//div[contains(text(),'View Details')])");
	private By agentPopupClose = By
			.xpath("//span[contains(@class,'close') or contains(@class,'cross') or contains(@class,'popup__close')]");

	// SRPRent_TC_82 - Info icon next to price
	private By priceInfoIcon = By.xpath("(//span[@class='mb-srp__card__price--ico-info'])[1]");
	private By priceBreakupPopup = By
			.xpath("//*[contains(text(),'Breakup') or contains(text(),'breakup') or contains(text(),'Rent')]");
	private By priceBreakupClose = By
			.xpath("//span[contains(@class,'close') or contains(@class,'cross') or contains(@class,'popup__close')]");

	// SRPRent_TC_87 - Buy / Rent tab switch
	private By buyTab = By.xpath("//label[contains(text(),'Buy')]");
	private By rentTab = By.xpath("//a[normalize-space()='Rent']");

	// =====================================================================================================================//

	private By mobileBHK_filter = By.xpath("//div[@class='title-ellipsis'][normalize-space()='BHK']");
	private By mobileoneBHk = By.xpath("//label[normalize-space()='1 BHK']");
	private By mobiletwoBHk = By.xpath("//label[normalize-space()='2 BHK']");
	private By mobilethreeBHk = By.xpath("//label[normalize-space()='3 BHK']");
	private By mobilefourBHk = By.xpath("//label[normalize-space()='4 BHK']");
	//
	By budgetFilter = By.xpath("(//div[contains(text(),'Budget')])[3]");

	// ✅ Constructor
	public Mb_SRP(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		this.scrollUtils = new ScrollUtils(driver, 8);
	}

	// ✅ Search Result Verification
	public void verifySearchResult() throws Exception {
		WaitUtils.waitForElementVisible(driver, srpSearchH1, 15);

		String input = driver.findElement(srpSearchCount).getText();
		Matcher matcher = Pattern.compile("(\\d+)").matcher(input);

		while (matcher.find()) {
			num1 = Integer.parseInt(matcher.group());
		}

		if (num1 < 2000) {
			logger.warn("Search results are less than 2000");
			Assert.fail("Search results too low");
		}

	}

	// ✅ Generic method to get Search Result Heading Text
	public String getSearchResultHeadingText() {
		WaitUtils.waitForElementVisible(driver, srpSearchH1, 10);
		return driver.findElement(srpSearchH1).getText();
	}

	public void filterPostedBy(String type) throws Exception {

	    TestUtil.waitForPageToLoad(driver);

	    int maxAttempts = 6;
	    int attempt = 0;

	    while (attempt < maxAttempts) {

	        try {

	            attempt++;

	            WebDriverWait wait =
	                    new WebDriverWait(driver,
	                            Duration.ofSeconds(15));

	            WebElement postedByElement =
	                    wait.until(
	                            ExpectedConditions
	                                    .visibilityOfElementLocated(
	                                            postedByFilter));

	            // scroll to element
	            ((JavascriptExecutor) driver)
	                    .executeScript(
	                            "arguments[0].scrollIntoView({block:'center'});",
	                            postedByElement);

	            Thread.sleep(1000);

	            // JS click (avoids intercepted click)
	            ((JavascriptExecutor) driver)
	                    .executeScript(
	                            "arguments[0].click();",
	                            postedByElement);

	            By filterLocator = null;

	            switch (type.toLowerCase()) {

	            case "owner":
	                filterLocator = ownerTag;
	                break;

	            case "agent":
	                filterLocator = agentTag;
	                break;

	            case "builder":
	                filterLocator = builderTag;
	                break;

	            default:
	                throw new IllegalArgumentException(
	                        "Invalid filter type: " + type);
	            }

	            wait.until(
	                    ExpectedConditions
	                            .elementToBeClickable(
	                                    filterLocator));

	            driver.findElement(filterLocator).click();

	            wait.until(
	                    ExpectedConditions
	                            .elementToBeClickable(
	                                    doneCTA));

	            try {

	                driver.findElement(doneCTA).click();

	            } catch (Exception e) {

	                driver.findElement(overlayClick).click();
	            }

	            return;

	        } catch (Exception e) {

	            System.out.println(
	                    "Retrying filterPostedBy attempt :: "
	                    + attempt);

	            if (attempt == maxAttempts) {

	                throw e;
	            }

	            Thread.sleep(2000);
	        }
	    }
	}

	/*
	 * // ✅ Posted by: Generic Filter (Owner / Agent / Builder) public void
	 * filterPostedBy(String type) throws Exception {
	 * TestUtil.waitForPageToLoad(driver); Thread.sleep(2000);
	 * driver.findElement(postedByFilter).click();
	 * 
	 * By filterLocator = null; switch (type.toLowerCase()) { case "owner":
	 * filterLocator = ownerTag; break; case "agent": filterLocator = agentTag;
	 * break; case "builder": filterLocator = builderTag; break; default: throw new
	 * IllegalArgumentException("Invalid filter type: " + type); }
	 * 
	 * // WaitUtils.waitForElementClickable(driver, filterLocator, 10);
	 * driver.findElement(filterLocator).click(); Thread.sleep(2000);
	 * WaitUtils.waitForElementClickable(driver, doneCTA, 10); try {
	 * driver.findElement(doneCTA).click(); } catch(Exception e ) {
	 * driver.findElement(overlayClick).click(); } }
	 */
	// div[@id='moreFilter_7']//div[@class='filter__common__component__title'][normalize-space()='Posted
	// By']
	// label[@for='inputListings_I']
	// label[normalize-space()='Agents']
	// label[normalize-space()='Builders']

	public void filterPostedByInMoreFilters(String type) throws Exception {

		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(2000);

		driver.findElement(moreFiltersTab).click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// 🔥 STEP 1: CLICK LEFT PANEL "Posted By"
		By postedByLeft = By.xpath("//div[@id='moreFilterTitle_7' and normalize-space()='Posted By']");
		wait.until(ExpectedConditions.elementToBeClickable(postedByLeft)).click();

		// 🔥 STEP 2: Identify option
		By filterLocator;
		switch (type.toLowerCase()) {
		case "owner":
			filterLocator = By.xpath("//div[@id='moreFilter_7']//label[normalize-space()='Owners']");
			break;
		case "agent":
			filterLocator = By.xpath("//div[@id='moreFilter_7']//label[normalize-space()='Agents']");
			break;
		case "builder":
			filterLocator = By.xpath("//div[@id='moreFilter_7']//label[normalize-space()='Builders']");
			break;
		default:
			throw new IllegalArgumentException("Invalid filter type: " + type);
		}

		// 🔥 STEP 3: Wait for right panel to update
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(filterLocator));

		// 🔥 STEP 4: Scroll inside container (extra safety)
		WebElement container = driver.findElement(By.id("more-filter-dropdown"));

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollTop = arguments[1].offsetTop", container, element);

		// 🔥 STEP 5: Click with fallback
		try {
			wait.until(ExpectedConditions.elementToBeClickable(element)).click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", element);
		}

		// 🔥 STEP 6: Click View Properties
		By viewCTA = viewPropertiesCTA;

		WebElement viewBtn = wait.until(ExpectedConditions.elementToBeClickable(viewCTA));

		try {
			viewBtn.click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", viewBtn);
		}
	}

	/*
	 * // ✅ Posted by: Generic Filter (Owner / Agent / Builder) public void
	 * filterPostedByInMoreFilters(String type) throws Exception {
	 * 
	 * TestUtil.waitForPageToLoad(driver); Thread.sleep(2000);
	 * 
	 * driver.findElement(moreFiltersTab).click();
	 * 
	 * // Wait for filter panel to open // WebDriverWait wait = new
	 * WebDriverWait(driver, Duration.ofSeconds(10));
	 * //wait.until(ExpectedConditions.visibilityOfElementLocated(postedByMoreFilter
	 * ));
	 * 
	 * By filterLocator;
	 * 
	 * switch (type.toLowerCase()) { case "owner": filterLocator = OwnerMoreFilter;
	 * break; case "agent": filterLocator = agentMoreFilter; break; case "builder":
	 * filterLocator = builderMoreFilter; break; default: throw new
	 * IllegalArgumentException("Invalid filter type: " + type); }
	 * 
	 * 
	 * // 🔥 Step 1: Wait for element presence WebElement element =
	 * wait.until(ExpectedConditions.presenceOfElementLocated(filterLocator));
	 * 
	 * // 🔥 Step 2: Scroll INSIDE container (important fix) WebElement container =
	 * driver.findElement(By.id("more-filter-dropdown"));
	 * 
	 * JavascriptExecutor js = (JavascriptExecutor) driver;
	 * js.executeScript("arguments[0].scrollTop = arguments[1].offsetTop",
	 * container, element);
	 * 
	 * // 🔥 Step 3: Ensure clickable
	 * wait.until(ExpectedConditions.elementToBejsable(filterLocator));
	 * 
	 * // 🔥 Step 4: Click (with fallback) try { element.click(); } catch (Exception
	 * e) { js.executeScript("arguments[0].click();", element); // fallback JS click
	 * }
	 * 
	 * // 🔥 Step 5: Click View Properties CTA WebElement viewBtn =
	 * wait.until(ExpectedConditions.elementToBeClickable(viewPropertiesCTA));
	 * 
	 * try { viewBtn.click(); } catch (Exception e) {
	 * js.executeScript("arguments[0].click();", viewBtn); } }
	 */

	// lazy loading
	// ✅ Contact CTA Validation (returns list of CTA texts), Used in postedby
	// -checking all SRP cards for Owner, Agent and Builder CTA's
	public List<String> getContactCTATexts() throws Exception {
		JavaScriptExecutorUtils.scrollbottom(driver);
		WaitUtils.waitForElementVisible(driver, contactCTARed, 10);

		List<WebElement> ctas = driver.findElements(contactCTARed);
		List<String> ctaTexts = new ArrayList<>();

		for (WebElement btn : ctas) {
			String text = btn.getText().trim();
			System.out.println("CTA Button: " + text);
			ctaTexts.add(text);
		}

		return ctaTexts;
	}

	// ✅ Apply Filters (Locality)
	public void localityFilter() throws Exception {
		Thread.sleep(3000);
		WaitUtils.waitForElementClickable(driver, topLocalities, 10);
		driver.findElement(topLocalities).click();

		By firstLocality = By.xpath("//*[2]/div[1]/div[2]/div[1]/label[1]");
		// By.xpath("(//div[@class='filter__component__checkbox'])[1]");
		WaitUtils.waitForElementClickable(driver, firstLocality, 10);
		driver.findElement(firstLocality).click();
		// WaitUtils.waitForElementClickable(driver, doneCTA, 10);
		// driver.findElement(doneCTA).click();

	}

	// Generic Budget Filter
	public void budgetFilter(String minValue, String maxValue) throws Exception {

		// Thread.sleep(3000);

		// Click Budget filter
		/*
		 * By budgetFilter = By.xpath(
		 * "//div[contains(@class,'title-ellipsis')][normalize-space()='Budget']");
		 * WaitUtils.waitForElementClickable(driver, budgetFilter, 10);
		 * driver.findElement(budgetFilter).click();
		 */
		scrollUtils.scrollToElement(budgetFilter);
		WebElement callBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(budgetFilter));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", callBtn);

		// Dropdowns
		WebElement minDropdown = WaitUtils.explicit_wait(driver,
				By.xpath("(//select[contains(@class,'filter-budget__select')])[1]"));

		WebElement maxDropdown = WaitUtils.explicit_wait(driver,
				By.xpath("(//select[contains(@class,'filter-budget__select')])[2]"));

		// Select values
		new Select(minDropdown).selectByVisibleText(minValue);
		new Select(maxDropdown).selectByVisibleText(maxValue);

		// Click Done CTA
		WaitUtils.waitForElementClickable(driver, doneCTA, 10);
		driver.findElement(doneCTA).click();
		Thread.sleep(2000);
	}

	// ✅ Apply Filters (Property type)//for flat ,villa
	public void propertyType(By locator) throws Exception {

		Thread.sleep(3000);
		WaitUtils.waitForElementClickable(driver, locator, 10);
		driver.findElement(locator).click();

	}

	// ✅ Apply Filters (Property type)//for Plot in buy srp pzge
	public void propertyTypePlot(By locator) throws Exception {

		// Thread.sleep(3000);
		WaitUtils.waitForElementClickable(driver, propertytype, 10);
		driver.findElement(propertytype).click();

		WaitUtils.waitForElementClickable(driver, locator, 10);
		driver.findElement(locator).click();

	}

	/*
	 * driver.findElement(propertyType).click();
	 * driver.findElement(officeSpace).click();
	 * driver.findElement(shopShowroom).click();
	 */
	// propertytype dropdown clickon Buy/Rent
	public By getpropertype() {
		return propertytype;
	}

	// public By getpropertypelocatorflat()
	// { return propFlat; }

	// public By getpropertypelocatorVilla()
	// { return propHouseVilla; }

	// public By getpropertypelocatorPlot()
	// { return propPlotLand; }

	// propertytype dropdown clickon Plot and the its options
	public By getpropertypePlot() {
		return propertyTypePlot;
	}

	public By getpropertypePlotLand() {
		return propertyTypePlotLand;
	}

	public By getpropertypeCommercialLand() {
		return propertyTypeCommercialLand;
	}

	public By getpropertypeAgriculturalLand() {
		return propertyTypeAgriculturalLand;
	}

	// ✅ Apply Filter Posted By
	public void bhkFilter(String type) throws Exception {
		Thread.sleep(3000);
		driver.findElement(BHK_filter).click();

		By filterBhk;

		String normalizedType = type.toLowerCase().trim();

		if (normalizedType.contains("1")) {
			filterBhk = oneBHk;
		} else if (normalizedType.contains("2")) {
			filterBhk = twoBHk;
		} else if (normalizedType.contains("3")) {
			filterBhk = threeBHk;
		} else if (normalizedType.contains("4")) {
			filterBhk = fourBHk;
		} else if (normalizedType.contains("5")) {
			filterBhk = fiveBHk;
		} else {
			throw new IllegalArgumentException("Invalid filter type: " + type);
		}

		WaitUtils.waitForElementClickable(driver, filterBhk, 10);
		driver.findElement(filterBhk).click();

		WaitUtils.waitForElementClickable(driver, doneCTA, 10);
		driver.findElement(doneCTA).click();

	}

	// Verify Social Share Options
	public String verifySocialShareOptions() {

		WaitUtils.waitForElementClickable(driver, shareicon, 10);
		driver.findElement(shareicon).click();

		// to be optimize

		String str = driver.findElement(By.xpath("//div[@class='mb-srp__share-prop__title--text1']")).getText();
		return str;

		/*
		 * 
		 * WaitUtils.waitForElementClickable(driver, whatsappShareIcon, 10);
		 * driver.findElement(whatsappShareIcon).click();
		 * logger.info("WhatsApp share clicked");
		 * 
		 * WaitUtils.waitForElementClickable(driver, facebookShareIcon, 10);
		 * driver.findElement(facebookShareIcon).click();
		 * logger.info("Facebook share clicked");
		 * 
		 * WaitUtils.waitForElementClickable(driver, twitterShareIcon, 10);
		 * driver.findElement(twitterShareIcon).click();
		 * logger.info("Twitter share clicked");
		 * 
		 * WaitUtils.waitForElementClickable(driver, emailShareIcon, 10);
		 * driver.findElement(emailShareIcon).click();
		 * logger.info("Email share clicked");
		 * 
		 */
	}

	// Verify Property Photo Gallery Opening
	public void openPhotoGallery() throws Exception {
		Thread.sleep(3000);
		WaitUtils.waitForElementClickable(driver, propertyPhoto, 10);

		driver.findElement(propertyPhoto).click();
		List<WebElement> gallery = driver.findElements(galleryOverlay);

		int imgcount = gallery.size();
		System.out.println("image gallery size is " + imgcount);
		softAssert.assertTrue(imgcount > 0);

		WaitUtils.waitForElementVisible(driver, galleryOverlay, 10);
		Assert.assertTrue(driver.findElement(galleryOverlay).isDisplayed(), "Gallery did not open");
		clickImage();
		// softAssert.assertAll();
	}

	// Verify Property Photo Gallery Opening
	public void clickImage() throws Exception {
		Thread.sleep(3000);
		System.out.println("clicked on image pre ");
		// driver.findElement(clickImage).click();
		// WaitUtils.waitForElementClickable(driver, propertyPhoto, 10);
		// driver.findElement(propertyPhoto).click();
		// Thread.sleep(3000);
		// WaitUtils.waitForElementClickable(driver, clickImage, 10);
		driver.findElement(
				By.xpath("//body[1]/div[1]/div[1]/div[1]/div[2]/div[4]/div[1]/div[1]/div[3]/div[1]/ul[1]/li[1]/img[1]"))
				.click();
		// driver.findElement(clickImage).click();
		System.out.println("clicked on image post ");

	}

	// Verify Next and Previous Navigation inside Gallery
	public void verifyNextPrevNavigation() throws Exception {
		WaitUtils.waitForElementClickable(driver, nextButton, 10);
		driver.findElement(nextButton).click();
		Thread.sleep(2000);
		driver.findElement(prevButton).click();
		logger.info("Next and previous navigation verified");
	}

	// not Used
	// ==========================
	// Verify Back Navigation from Gallery
	public void verifyBackNavigationFromGallery() throws InterruptedException {
		driver.navigate().back();
		// Assert.assertTrue(driver.getCurrentUrl().contains("buy") ||
		// driver.getTitle().contains("Buy"), "Back navigation failed");
		Thread.sleep(3000);
	}

	// Verify Contact Popup inside Gallery
	public void verifyContactPopupFromGallery() throws Exception {
		WaitUtils.waitForElementClickable(driver, contactCTAInGallery, 10);
		driver.findElement(contactCTAInGallery).click();
		Thread.sleep(2000);
		contactpopupverify();

	}

	public String contactpopupverify() {
		WaitUtils.waitForElementVisible(driver, contactform, 10);
		String formmessage = driver.findElement(contactform).getText();
		return formmessage;

	}

	// Obselete
	// ✅ Apply Filter Posted By
	public void ContactWhiteCTAclick() throws Exception {

		try {
			WaitUtils.waitForElementClickable(driver, ContactCTAWhite, 10);
			TestUtil.scrollToElement(driver, ContactCTAWhite);
			driver.findElement(ContactCTAWhite).click();
			// Thread.sleep(3000);
		} catch (Exception e) {
			WaitUtils.waitForElementClickable(driver, ContactCTAWhitesecond, 10);
			TestUtil.scrollToElement(driver, ContactCTAWhitesecond);
			driver.findElement(ContactCTAWhitesecond).click();
			// Thread.sleep(3000);

		}

		// contactpopupverify();

		// String ctaText = driver.findElements(contactCTARed).get(0).getText();
		// Assert.assertTrue(ctaText.contains("Contact"), "CTA mismatch after filters");
	}

	// ✅ Apply Filter Posted By
	public void ContactRedCTAclick() throws Exception {

		Thread.sleep(2000);
		TestUtil.scrollToElement(driver, contactCTARed);
		driver.findElement(contactCTARed).click();
		Thread.sleep(2000);
		// contactpopupverify();

		// String ctaText = driver.findElements(contactCTARed).get(0).getText();
		// Assert.assertTrue(ctaText.contains("Contact"), "CTA mismatch after filters");
	}

	// lazy loading
	// ✅ Scroll and interact with SRP cards
	public void interactWithSRPCards() throws Exception {
		JavaScriptExecutorUtils.scrollbottom(driver);
		WaitUtils.waitForElementVisible(driver, srpCard, 10);

		List<WebElement> cards = driver.findElements(srpCard);
		System.out.println("Total SRP cards: " + cards.size());

		for (int i = 0; i < Math.min(cards.size(), 5); i++) {
			cards.get(i).click();
			Thread.sleep(1000);
		}
	}

	// ✅ Sorting Methods
	public void sortLowToHigh() throws InterruptedException {

		Thread.sleep(3000);
		// WaitUtils.waitForElementClickable(driver, sortByDropdown, 10);
		driver.findElement(sortByDropdown).click();
		WaitUtils.waitForElementClickable(driver, sortLowToHigh, 10);
		driver.findElement(sortLowToHigh).click();
	}

	public void sortHighToLow() throws InterruptedException {
		Thread.sleep(3000);
		// WaitUtils.waitForElementClickable(driver, sortByDropdown, 10);
		driver.findElement(sortByDropdown).click();
		WaitUtils.waitForElementClickable(driver, sortHighToLow, 10);
		driver.findElement(sortHighToLow).click();
	}

	public void isMagicHomesTabvisible() throws InterruptedException {
		Thread.sleep(2000);
		WaitUtils.waitForElementClickable(driver, magicHomeTab, 10);
		driver.findElement(magicHomeTab).click();
	}


	public void openMagicHomesTab() throws InterruptedException {
		Thread.sleep(2000);
		scrollUtils.scrollUntilVisible(magicHomeTab);
		TestUtil.waitForPageToLoad(driver);
		driver.findElement(magicHomeTab).click();
		TestUtil.waitForPageToLoad(driver);
		TestUtil.scrollToElement(driver, newHomesTabSearchProject);
	}

	// Plot Search Filters
	// -- Purpose filter

	public void purpose(By locator) throws Exception {

		Thread.sleep(3000);
		WaitUtils.waitForElementClickable(driver, locator, 10);
		driver.findElement(locator).click();

	}

	public By getpurpose() {
		return purposefilter;
	}

	public By getpurposefilterYes() {
		return purposefilterYes;
	}

	public By getpurposefilterNo() {
		return purposefilterNo;
	}

	public void searchMainFilter(By locator) throws Exception {

		Thread.sleep(3000);
		WaitUtils.waitForElementClickable(driver, locator, 10);
		driver.findElement(locator).click();

	}
	// Commercial Search Filters

	public By getpropertyTypeCommmercial() {
		return propertyTypeCommmercial;
	}

	public By getofficeSpace() {
		return officeSpace;
	}

	public By getshopShowroom() {
		return shopShowroom;
	}

	public By getcommercialLand() {
		return commercialLand;
	}

	public By getwarehouseGodown() {
		return warehouseGodown;
	}

	public By getindustrialBuilding() {
		return industrialBuilding;
	}

	public By getindustrialShed() {
		return industrialShed;
	}

	public By getcoworkingSpace() {
		return coworkingSpace;
	}

	public By getbusinessType() {
		return businessType;
	}

	public By getbussinessOptionJwellery() {
		return bussinessOptionJwelleryBuy;
	}

	public By getseatsFilter() {
		return seatsFilter;
	}

	// ✅ Safe click method (skips if not present / not clickable)
	public void clickIfAvailable(By locator, String optionName) {
		try {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

			WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));

			if (element.isDisplayed() && element.isEnabled()) {
				element.click();
				System.out.println("✔ Clicked: " + optionName);
			}

		} catch (TimeoutException | NoSuchElementException e) {
			System.out.println("⚠ Skipped (not available): " + optionName);

		} catch (ElementClickInterceptedException e) {
			System.out.println("⚠ Skipped (not clickable): " + optionName);
		}
	}

	// seats number input
	public void selectSeatsFilter() throws InterruptedException {

		By seatsLabel = By.xpath("//label[normalize-space()='No. of Seat']");
		By seatsInput = By.id("comSeat");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Click label
		wait.until(ExpectedConditions.elementToBeClickable(seatsLabel)).click();

		// Now type into input WITHOUT clicking it
		WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(seatsInput));

		input.sendKeys(Keys.CONTROL, "a");
		input.sendKeys(Keys.DELETE);
		input.sendKeys("20");

		By doneButton = By.xpath(
				"//div[@class='filter__component topSeats activeFilter']//div[@class='filter__component__cta-done'][normalize-space()='Done']");

		WebElement done = wait.until(ExpectedConditions.elementToBeClickable(doneButton));
		done.click();
		// return seatsFilterinput;
	}

	// this commercial complex tab appears in commercial rent SRP page in place og
	// Magic homes
	public int openCommercialcomplexTab() throws InterruptedException {
		Thread.sleep(3000);
		WaitUtils.waitForElementClickable(driver, commercialComplextTab, 10);
		TestUtil.waitForPageToLoad(driver);
		driver.findElement(commercialComplextTab).click();
		TabSwitch.tabswitchchild();
		Thread.sleep(3000);
		List<WebElement> ls = driver
				.findElements(By.xpath("//a[@class='contactBtnRed'][normalize-space()='Contact Now']"));
		int count = ls.size();
		return count;

	}

	public Boolean isTopAgentTabvisible() throws InterruptedException {
		Thread.sleep(2000);
		WaitUtils.waitForElementClickable(driver, topAgentTab, 10);
		driver.findElement(topAgentTab).click();
		Thread.sleep(2000);
		// WaitUtils.waitFor
		String topagentpagetext = driver.findElement(topagenth1text).getText();
		return topagentpagetext.contains("Agents in");
		// Assert.assertTrue(
	}

	public void sortMostRecent() {
		WaitUtils.waitForElementClickable(driver, sortByDropdown, 10);
		driver.findElement(sortByDropdown).click();
		WaitUtils.waitForElementClickable(driver, mostRecent, 10);
		driver.findElement(mostRecent).click();
	}

	public int getFirstPropertyPrice() {
		WaitUtils.waitForElementVisible(driver, propertyRate, 10);
		String priceText = driver.findElement(propertyRate).getText();
		Matcher matcher = Pattern.compile("\\d+").matcher(priceText);
		if (matcher.find()) {
			num2 = Integer.parseInt(matcher.group());
		}
		return num2;
	}

	// not used
	// ✅ Updated Today Text Verification
	public void verifyUpdatedTodayText() {
		WaitUtils.waitForElementVisible(driver, updatedTodayText, 10);
		String text = driver.findElement(updatedTodayText).getText();
		Assert.assertTrue(text.contains("Updated today"), "Property not updated today");
	}

	/*
	 * // ✅ Search a new keyword public void searchNewKeyword(String search_keyword)
	 * throws InterruptedException { Thread.sleep(3000);
	 * WaitUtils.waitForElementClickable(driver, addMore, 10);
	 * driver.findElement(addMore).click();
	 * 
	 * WaitUtils.waitForElementClickable(driver, cancelKeyword, 10);
	 * driver.findElement(cancelKeyword).click();
	 * 
	 * WaitUtils.waitForElementVisible(driver, enterKeyword, 10);
	 * driver.findElement(enterKeyword).sendKeys(search_keyword);
	 * 
	 * WaitUtils.waitForElementVisible(driver, firstSuggestion, 10);
	 * driver.findElement(firstSuggestion).click();
	 * 
	 * WaitUtils.waitForElementVisible(driver, clickOutside, 10);
	 * driver.findElement(clickOutside).click();
	 * 
	 * 
	 * }
	 */

	public void searchNewKeyword(String search_keyword) {

		JavascriptExecutor js = (JavascriptExecutor) driver;

		// 1️ Click Add More
		WaitUtils.waitForElementClickable(driver, addMore, 10);
		driver.findElement(addMore).click();

		// 2️ Cancel existing keyword
		WaitUtils.waitForElementClickable(driver, cancelKeyword, 10);
		driver.findElement(cancelKeyword).click();

		// 3️ Enter new keyword
		WaitUtils.waitForElementVisible(driver, enterKeyword, 10);
		WebElement keywordInput = driver.findElement(enterKeyword);
		keywordInput.clear();
		keywordInput.sendKeys(search_keyword);

		// 4️ Wait for first suggestion to be present & visible
		WaitUtils.waitForElementVisible(driver, firstSuggestion, 10);
		WebElement suggestion = driver.findElement(firstSuggestion);

		// 5️ Click suggestion using JS (critical for server)
		js.executeScript("arguments[0].click();", suggestion);

		// 6️ Click outside safely using JS
		WaitUtils.waitForElementVisible(driver, clickOutside, 10);
		WebElement outside = driver.findElement(clickOutside);
		js.executeScript("arguments[0].click();", outside);

		// 7️ Wait for SRP page to load
		WaitUtils.waitForElementVisible(driver, srpHeading, 15);
	}

	/*
	 * public void searchNewKeyword(String search_keyword) {
	 * 
	 * WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	 * JavascriptExecutor js = (JavascriptExecutor) driver;
	 * 
	 * // 1️⃣ Add more WebElement addMoreBtn = wait.until(
	 * ExpectedConditions.elementToBeClickable(addMore) ); addMoreBtn.click();
	 * 
	 * // 2️⃣ Cancel old keyword WebElement cancelBtn = wait.until(
	 * ExpectedConditions.elementToBeClickable(cancelKeyword) ); cancelBtn.click();
	 * 
	 * // 3️⃣ Enter keyword WebElement keywordInput = wait.until(
	 * ExpectedConditions.visibilityOfElementLocated(enterKeyword) );
	 * keywordInput.clear(); keywordInput.sendKeys(search_keyword);
	 * 
	 * // 4️⃣ Wait for suggestions list to be populated
	 * wait.until(ExpectedConditions.numberOfElementsToBeMoreThan( firstSuggestion,
	 * 0 ));
	 * 
	 * // 5️⃣ Click first suggestion using JS (critical) WebElement suggestion =
	 * driver.findElement(firstSuggestion);
	 * js.executeScript("arguments[0].click();", suggestion);
	 * 
	 * // 6️⃣ Click outside using JS (overlay-safe) WebElement outside = wait.until(
	 * ExpectedConditions.visibilityOfElementLocated(clickOutside) );
	 * js.executeScript("arguments[0].click();", outside);
	 * 
	 * // 7️⃣ Wait for SRP heading / page load
	 * wait.until(ExpectedConditions.visibilityOfElementLocated(srpHeading)); }
	 */

	public void validateSrpCardRange(String minRange, String maxRange) throws InterruptedException {

		List<WebElement> priceList = driver.findElements(srpPriceTag);
		double min = TestUtil.priceInNumeric(minRange);
		double max = TestUtil.priceInNumeric(maxRange);

		for (WebElement priceElement : priceList) {
			String priceText = priceElement.getText().trim().replaceAll(",", "").replaceAll("₹", "");
			double price = TestUtil.priceInNumeric(priceText);

			softAssert.assertTrue(price >= min && price <= max,
					"Price " + priceText + "numeric " + price + " is not within range " + min + " - " + max);
		}

		softAssert.assertAll();
	}

	public int islazyLoadingWorking() throws InterruptedException {
		JavaScriptExecutorUtils.scrollbottom(driver);
		Thread.sleep(4000);
		JavaScriptExecutorUtils.scrollbottom(driver);
		List<WebElement> buttons = driver.findElements(contactCTA());
		int totalCTA = buttons.size();
		return totalCTA;
	}

	// methods for testcases 29 to 44
	public int getMoreFiltersViewPropertiesCountOnly() throws Exception {

		logger.info("Fetching property count from More Filters popup (View Properties button)...");

		// open more filters
		WaitUtils.waitForElementClickable(driver, moreFiltersTab, 10);
		driver.findElement(moreFiltersTab).click();

		// wait for CTA to appear
		WaitUtils.waitForElementVisible(driver, viewPropertiesCTA, 10);

		String btnText = driver.findElement(viewPropertiesCTA).getText().trim();
		logger.info("View Properties CTA text: " + btnText);

		// extract number
		Matcher matcher = Pattern.compile("(\\d+)").matcher(btnText);

		if (matcher.find()) {
			return Integer.parseInt(matcher.group(1));
		}

		Assert.fail("Could not extract count from More Filters CTA: " + btnText);
		return 0;
	}

	///// below mthod is not used

	public void applyMoreFilters() throws Exception {
		WaitUtils.waitForElementClickable(driver, moreFiltersTab, 10);
		driver.findElement(moreFiltersTab).click();

		// Select any filter inside more filters (example placeholder)

		By anyFilter = By.xpath("(//label[contains(text(),'Owners')])[2]");
		WaitUtils.waitForElementClickable(driver, anyFilter, 10);
		driver.findElement(anyFilter).click();
		driver.findElement(By.xpath("(//div[contains(text(),'View ')])[2]")).click();
		/*
		 * WaitUtils.waitForElementClickable(driver, applyMoreFiltersBtn, 10);
		 * driver.findElement(applyMoreFiltersBtn).click();
		 * driver.findElement(By.xpath("(//div[contains(text(),'View ')])[2]")).click();
		 */

		TestUtil.waitForPageToLoad(driver);
	}

	public int clearAllMoreFiltersAndGetViewCount() throws Exception {

		Thread.sleep(2000);
		logger.info("Opening More Filters -> Clear All -> fetching View Properties count");

		// Open More Filters
		WaitUtils.waitForElementClickable(driver, moreFiltersTab, 10);
		driver.findElement(moreFiltersTab).click();

		// Click Clear All
		WaitUtils.waitForElementClickable(driver, clearAllMoreFilters, 10);
		driver.findElement(clearAllMoreFilters).click();

		Thread.sleep(2000);
		// Wait for View button count to update
		WaitUtils.waitForElementVisible(driver, viewPropertiesCTA, 10);

		String btnText = driver.findElement(viewPropertiesCTA).getText().trim();
		logger.info("View Properties CTA text after Clear All: " + btnText);

		// Extract number like: View 7174 Properties
		Matcher matcher = Pattern.compile("(\\d+)").matcher(btnText);

		if (matcher.find()) {
			// driver.findElement(clearAllMoreFilters).click();
			return Integer.parseInt(matcher.group(1));
		}

		Assert.fail("Could not extract count from CTA after Clear All: " + btnText);
		return 0;
	}

	///// below mthod is not used

	public void clearAllMoreFilters() throws Exception {
		WaitUtils.waitForElementClickable(driver, moreFiltersTab, 10);
		driver.findElement(moreFiltersTab).click();

		WaitUtils.waitForElementClickable(driver, clearAllMoreFilters, 10);
		driver.findElement(clearAllMoreFilters).click();

		WaitUtils.waitForElementClickable(driver, applyMoreFiltersBtn, 10);
		driver.findElement(applyMoreFiltersBtn).click();

		TestUtil.waitForPageToLoad(driver);
	}

	public String shortlistPropertyAndValidate() throws Exception {
		Thread.sleep(2000);
		WaitUtils.waitForElementClickable(driver, getShortlistIcon(), 10);
		driver.findElement(getShortlistIcon()).click();

		// Example: once shortlisted show popup or toast
		WaitUtils.waitForElementVisible(driver, shortlistPopupMsg, 10);
		return driver.findElement(shortlistPopupMsg).getText();
	}

	public int expandPropertyCardDetailsAndGetCount() throws Exception {

		logger.info("Expanding property card dropdown and counting detail items...");

		// ScrollUtils scrollUtils = new ScrollUtils(driver, 8);
		WebElement element = scrollUtils.scrollUntilVisible(propertyCardDropdown);
		// emiElement.click();
		// scroll & click dropdown
		WebElement dropdown = WaitUtils.explicit_wait(driver, propertyCardDropdown);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", dropdown);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", dropdown);

		Thread.sleep(3000);
		// wait for expanded details to appear
		WaitUtils.waitForElementVisible(driver, expandedDetailItems, 10);

		List<WebElement> details = driver.findElements(expandedDetailItems);
		int size = details.size();

		logger.info("Expanded property detail items found: " + size);

		return size;
	}

	public boolean expandViewMoreDescription() throws Exception {
		// ScrollUtils scrollUtils = new ScrollUtils(driver, 8);
		WebElement element = scrollUtils.scrollUntilVisible(viewMoreDropdown);
		WaitUtils.waitForElementClickable(driver, viewMoreDropdown, 10);
		element.click();
		// driver.findElement(viewMoreDropdown).click();

		return driver.findElement(viewMoreDropdown).isDisplayed();

	}

	/*
	 * public boolean openProjectNameAndValidatePDP() throws Exception {
	 * WaitUtils.waitForElementClickable(driver, projectNameLink, 10);
	 * driver.findElement(projectNameLink).click();
	 * 
	 * TabSwitch.tabswitchchild(); new WebDriverWait(driver, Duration.ofSeconds(15))
	 * .until(ExpectedConditions.urlContains("pdpid")); return
	 * driver.getCurrentUrl().contains("pdpid"); }
	 */

	public boolean openProjectNameAndValidatePDP() throws Exception {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		for (int i = 0; i < 3; i++) {
			js.executeScript("window.scrollBy(0,800)");
			Thread.sleep(1500);
		}
		List<WebElement> projects = driver.findElements(projectNameLink);
		System.out.println("Projects found: " + projects.size());
		if (projects.size() == 0) {
			throw new NoSuchElementException("No project links found after scrolling");
		}
		WebElement project = projects.get(0);
		String name = project.getText();
		System.out.println("Clicking project: " + name);
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", project);
		Thread.sleep(1000);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(project)).click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", project);
		}
		TabSwitch.tabswitchchild();
		new WebDriverWait(driver, Duration.ofSeconds(15)).until(ExpectedConditions.urlContains("pdpid"));
		return driver.getCurrentUrl().contains("pdpid");
	}

	public boolean clickLoanEligibilityCTA() {
		if (driver.findElements(loanEligibilityCTA).isEmpty()) {
			System.out.println("Loan Eligibility CTA not available. Skipping...");
			return false;
		}
		WaitUtils.waitForElementClickable(driver, loanEligibilityCTA, 10);
		driver.findElement(loanEligibilityCTA).click();

		return true;
	}

	public void clickPropertyTitle() throws Exception {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		for (int i = 0; i < 3; i++) {
			js.executeScript("window.scrollBy(0,800)");
			Thread.sleep(1500);
		}
		List<WebElement> projects = driver.findElements(propertyTitleLink);
		System.out.println("Projects found: " + projects.size());
		if (projects.size() == 0) {
			throw new NoSuchElementException("No project links found after scrolling");
		}
		WebElement project = projects.get(0);
		String name = project.getText();
		System.out.println("Clicking project: " + name);
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", project);
		Thread.sleep(1000);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(project)).click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", project);
		}
	}

	// getting the property price of the first card
	public int getFirstCardPrice() throws Exception {

		logger.info("Fetching SRP first card property price...");

		WaitUtils.waitForElementVisible(driver, firstSrpCardPrice, 10);

		String priceText = driver.findElement(firstSrpCardPrice).getText().trim().toLowerCase();
		logger.info("SRP Price text: " + priceText);

		Matcher matcher = Pattern.compile("(\\d+(?:\\.\\d+)?)").matcher(priceText);

		double value = 0;
		if (matcher.find()) {
			value = Double.parseDouble(matcher.group(1));
		}

		if (priceText.contains("cr")) {
			value = value * 10000000;
		} else if (priceText.contains("lac") || priceText.contains("lakh")) {
			value = value * 100000;
		} else if (priceText.contains("k")) {
			value = value * 1000;
		}

		return (int) value;
	}

	public boolean clickViewAllNewProjects() throws Exception {

		// ScrollUtils scrollUtils = new ScrollUtils(driver, 8);
		WebElement viewAllElement = scrollUtils.scrollUntilVisible(viewAllNewProjects);
		WaitUtils.waitForElementClickable(driver, viewAllNewProjects, 10);
		viewAllElement.click();
		TabSwitch.tabswitchchild();
		return driver.getCurrentUrl().contains("projects");
	}

	public boolean openNewProjectFromSection() throws Exception {
		scrollUtils.scrollToElement(newprojSwiperNext);
		WebElement callBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(newprojSwiperNext));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", callBtn);

		WaitUtils.waitForElementClickable(driver, ProjectlinkinPRKSection, 10);
		driver.findElement(ProjectlinkinPRKSection).click();

		TabSwitch.tabswitchchild();
		new WebDriverWait(driver, Duration.ofSeconds(15)).until(ExpectedConditions.urlContains("pdpid"));
		return driver.getCurrentUrl().contains("pdpid");

	}

	public void selectIncomeAndClickEligibilityCTA() throws Exception {

		// ScrollUtils scrollUtils = new ScrollUtils(driver, 8);
		WebElement homeloanbutton = scrollUtils.scrollUntilVisible(monthlyIncomeDrop);
		WaitUtils.waitForElementClickable(driver, monthlyIncomeDrop, 10);
		homeloanbutton.click();
		TabSwitch.tabswitchchild();
		new WebDriverWait(driver, Duration.ofSeconds(15)).until(ExpectedConditions.urlContains("homeloan"));

	}

	public boolean clickRHSPropertyCard() throws Exception {
		return clickRHSCardAndSwitch(rhsPropertyCard);
	}

	public boolean openRHSPreferredAgentCard() throws Exception {
		return clickRHSCardAndSwitch(rhsPreferredAgentViewDetail);
	}

	public boolean clickRHSPostPropertyCard() throws Exception {
		return clickRHSCardAndSwitch(rhsPpostpropertycard);
	}

	public boolean clickRHSfirstbannerCard() throws Exception {
		return clickRHSCardAndSwitch(rhsBuyFirstcard);
	}

	public void clickAnywhere() {
		WebElement body = driver.findElement(By.tagName("body"));

		Actions actions = new Actions(driver);
		actions.moveToElement(body, 10, 10).click().perform();
	}

	public boolean clickRHSCardAndSwitch(By cardLocator) throws Exception {

		try {
			WaitUtils.waitForElementClickable(driver, cardLocator, 30);
			WebElement card = driver.findElement(cardLocator);
			((JavascriptExecutor) driver)
					.executeScript("arguments[0].scrollIntoView({block:'center', inline:'nearest'});", card);

			driver.findElement(cardLocator).click();
			TabSwitch.tabswitchchild();
			return driver.getCurrentUrl().contains("magicbricks");

		} catch (Exception e) {
			JavascriptExecutor js = (JavascriptExecutor) driver;

			// ✅ Scroll down (trigger lazy load)
			js.executeScript("window.scrollBy(0, 700);"); // ✅ Scroll down (trigger lazy load)
			js.executeScript("window.scrollBy(0, -500);"); // ✅ Scroll down (trigger lazy load)
			js.executeScript("window.scrollBy(0, 400);");
			Thread.sleep(800);
			Thread.sleep(800);
			Thread.sleep(800);

			// ✅ Step 4: Ensure clickable and click
			clickAnywhere();
			WaitUtils.waitForElementClickable(driver, cardLocator, 30);

			WebElement card = driver.findElement(cardLocator);
			((JavascriptExecutor) driver)
					.executeScript("arguments[0].scrollIntoView({block:'center', inline:'nearest'});", card);

			Thread.sleep(2000);
			driver.findElement(cardLocator).click();
			TabSwitch.tabswitchchild();
			return driver.getCurrentUrl().contains("magicbricks");
		}

	}

	public String openShareAndGetPropertyLink() throws Exception {
		WaitUtils.waitForElementClickable(driver, shareIcon, 10);
		driver.findElement(shareIcon).click();

		WaitUtils.waitForElementVisible(driver, sharePopupLink, 10);
		return driver.findElement(sharePopupLink).getAttribute("value");
	}

	public boolean switchToRentTabAndValidate() throws Exception {
		Thread.sleep(4000);
		By buyTab = By.xpath("//div[contains(@class,'title-ellipsis')][normalize-space()='Buy']");
		WaitUtils.waitForElementClickable(driver, buyTab, 10);
		driver.findElement(buyTab).click();
		By rentTab = By.xpath("(//label[normalize-space()='Rent'])");
		WaitUtils.waitForElementClickable(driver, rentTab, 10);
		driver.findElement(rentTab).click();

		By popUpYes = By.xpath("//div[@class='mb-srp__action--btn medium btn-red']");
		WaitUtils.waitForElementClickable(driver, popUpYes, 10);
		driver.findElement(popUpYes).click();

		TestUtil.waitForPageToLoad(driver);
		WaitUtils.waitForElementVisible(driver, srpSearchH1, 10);

		String h1 = driver.findElement(srpSearchH1).getText();
		return h1.toLowerCase().contains("rent");
	}

	public boolean switchToBuyTabAndValidate() throws Exception {
		Thread.sleep(4000);
		By rentTab = By.xpath("//div[contains(@class,'title-ellipsis')][normalize-space()='Rent']");
		WebElement callBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(rentTab));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", callBtn);
		WaitUtils.waitForElementClickable(driver, rentTab, 10);
		driver.findElement(buyTab).click();

		By popUpYes = By.xpath("//div[@class='mb-srp__action--btn medium btn-red']");
		WaitUtils.waitForElementClickable(driver, popUpYes, 10);
		driver.findElement(popUpYes).click();

		TestUtil.waitForPageToLoad(driver);
		WaitUtils.waitForElementVisible(driver, srpSearchH1, 10);

		String h1 = driver.findElement(srpSearchH1).getText();
		return h1.toLowerCase().contains("sale");
	}

	public boolean clickBreadcrumbAndValidateResult() throws Exception {
		scrollUtils.scrollToElement(breadcrumb);
		WebElement callBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(breadcrumb));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", callBtn);

		TestUtil.waitForPageToLoad(driver);
		return driver.findElement(srpSearchH1).isDisplayed();
	}

	// rent specific newly added Methods
	private void scrollToElement(By locator) {
		WebElement element = driver.findElement(locator);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
	}

	private void jsClick(By locator) {
		WebElement element = driver.findElement(locator);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
	}

	public String openSecurityDepositPopupAndValidate() throws Exception {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		for (int i = 0; i < 3; i++) {
			js.executeScript("window.scrollBy(0,800)");
			Thread.sleep(1500);
		}
		List<WebElement> projects = driver.findElements(securityDepositLink);
		System.out.println("Projects found: " + projects.size());
		if (projects.size() == 0) {
			throw new NoSuchElementException("No project links found after scrolling");
		}
		WebElement project = projects.get(0);
		String name = project.getText();
		System.out.println("Clicking project: " + name);
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", project);
		Thread.sleep(1000);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(project)).click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", project);
		}

		// Validate popup visible
		WaitUtils.waitForElementVisible(driver, securityDepositPopup, 10);

		String popupText = driver.findElement(securityDepositPopup).getText();
		logger.info("Security Deposit popup text: " + popupText);

		// Optional: verify text like first month rent exists
		try {
			if (driver.findElements(firstMonthRentText).size() > 0) {
				logger.info("First month rent text visible ✅");
			}
		} catch (Exception e) {
			logger.warn("First month rent text not found (non-blocking)");
		}

		// Close popup if close is available
		if (driver.findElements(popupCloseBtn).size() > 0) {
			jsClick(popupCloseBtn);
		}

		return popupText;
	}

	public boolean openShortlistFromTopAndValidateDashboard() throws Exception {

		logger.info("Validating shortlist icon from top header...");

		WaitUtils.waitForElementVisible(driver, shortlistTopIcon, 10);
		jsClick(shortlistTopIcon);

		TabSwitch.tabswitchchild();

		// Validate dashboard
		WaitUtils.waitForElementVisible(driver, buyerDashboardHeading, 15);
		return driver.findElement(buyerDashboardHeading).isDisplayed();
	}

	public boolean openKnowMorePopupAndClose() throws Exception {

		/*
		 * logger.info("Validating Know More popup...");
		 * 
		 * scrollToElement(knowMoreLink); WaitUtils.waitForElementVisible(driver,
		 * knowMoreLink, 10);
		 * 
		 * jsClick(knowMoreLink);
		 */

		JavascriptExecutor js = (JavascriptExecutor) driver;
		for (int i = 0; i < 3; i++) {
			js.executeScript("window.scrollBy(0,800)");
			Thread.sleep(1500);
		}
		List<WebElement> projects = driver.findElements(knowMoreLink);
		System.out.println("Projects found: " + projects.size());
		if (projects.size() == 0) {
			throw new NoSuchElementException("No project links found after scrolling");
		}
		WebElement project = projects.get(0);
		String name = project.getText();
		System.out.println("Clicking project: " + name);
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", project);
		Thread.sleep(1000);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(project)).click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", project);
		}

		// Popup validation
		WaitUtils.waitForElementVisible(driver, agentPopup, 10);
		boolean visible = driver.findElement(agentPopup).isDisplayed();

		// Close popup
		if (driver.findElements(agentPopupClose).size() > 0) {
			jsClick(agentPopupClose);
		}

		return visible;
	}

	public boolean openInfoIconAndValidatePriceBreakup() throws Exception {

		/*
		 * logger.info("Validating info icon next to price (rent breakup)...");
		 * 
		 * scrollToElement(priceInfoIcon); WaitUtils.waitForElementVisible(driver,
		 * priceInfoIcon, 10);
		 * 
		 * jsClick(priceInfoIcon);
		 */

		JavascriptExecutor js = (JavascriptExecutor) driver;
		for (int i = 0; i < 3; i++) {
			js.executeScript("window.scrollBy(0,800)");
			Thread.sleep(1500);
		}
		List<WebElement> projects = driver.findElements(priceInfoIcon);
		System.out.println("Projects found: " + projects.size());
		if (projects.size() == 0) {
			throw new NoSuchElementException("No project links found after scrolling");
		}
		WebElement project = projects.get(0);
		String name = project.getText();
		System.out.println("Clicking project: " + name);
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", project);
		Thread.sleep(1000);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(project)).click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", project);
		}

		WaitUtils.waitForElementVisible(driver, securityDepositPopup, 10);
		boolean visible = driver.findElement(securityDepositPopup).isDisplayed();

		// Close popup
		if (driver.findElements(priceBreakupClose).size() > 0) {
			jsClick(priceBreakupClose);
		}

		return visible;
	}

	public boolean switchToBuyAndBackToRentValidate() throws Exception {

		logger.info("Validating Buy -> Rent tab switch...");

		// Switch to Buy
		WaitUtils.waitForElementClickable(driver, buyTab, 10);
		jsClick(buyTab);
		TestUtil.waitForPageToLoad(driver);

		// Validate Buy SRP loaded
		WaitUtils.waitForElementVisible(driver, srpSearchH1, 10);
		String buyHeading = driver.findElement(srpSearchH1).getText();
		logger.info("Buy heading: " + buyHeading);

		// Switch back to Rent
		WaitUtils.waitForElementClickable(driver, rentTab, 10);
		jsClick(rentTab);
		TestUtil.waitForPageToLoad(driver);

		// Validate Rent SRP loaded
		WaitUtils.waitForElementVisible(driver, srpSearchH1, 10);
		String rentHeading = driver.findElement(srpSearchH1).getText();
		logger.info("Rent heading: " + rentHeading);

		return rentHeading.toLowerCase().contains("rent");
	}

	

	// =========================Mobile
	// Methods============================================

}
