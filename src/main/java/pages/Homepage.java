package pages;

import java.time.Duration;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.aventstack.extentreports.ExtentTest;
import base.TestBase;
import utils.ScrollUtils;
import utils.TabSwitch;
import utils.TestUtil;
import utils.WaitUtils;

public class Homepage extends TestBase {

	private WebDriver driver;
	private ExtentTest reportLogger;
	private ScrollUtils scrollUtils;

	public static int num1;
	public static String str;
	private static FluentWait<WebDriver> wait = null;
	public static String city;

	// HomePage locators

	// header city display

	private By nriHome = By.xpath("//a[normalize-space()='NRI Home']");
	private By nriHomeUS = By.xpath("//a[normalize-space()='US']");
	private By nriHomeUAE = By.xpath("//a[normalize-space()='UAE']");
	private By nriHomeCanada = By.xpath("//a[normalize-space()='Canada']");
	private By nriHomeAustralia = By.xpath("//a[normalize-space()='Australia']");
	private By nriHomeSingapore = By.xpath("//a[normalize-space()='Singapore']");
	private By geoLocation = By.xpath("//div[contains(@class,'mb-header__main__city js-menu-container')]");
	private By prime = By.xpath("//a[normalize-space()='MB Prime']");
	private By joinNow = By.xpath("//a[normalize-space()='Join Now']");

	// Search and filter section
	private By logo = By.xpath("//a[@class='mb-header__main__logo__link ']");
	private By cancelSearchKeyword = By.xpath("//div[@class='mb-search__tag-close']");
	private By enterCreditScore = By.xpath("//*[@id='creditScore']");
	private By searchBar = By.xpath("//input[@id='keyword']");
	private By autosuggest = By.xpath("//div[contains(@class,'mb-search__auto-suggest__item')]");
	private By tabRent = By.xpath("//div[@id='tabRENT']");
	private By magicHomes = By.xpath("//div[@class='mb-search__tab']//a[contains(@href,'new-projects')]");
	private By pgTab = By.xpath("//div[@id='tabPG']");
	private By plotTab = By.xpath("//div[@id='tabPLOT']");
	private By commercialTab = By.xpath("//div[@id='tabCOMM']");
	private By searchButton = By.xpath("//div[@class='mb-search__btn']");
	private By postPropertyTab = By.xpath("//a[normalize-space()='Post Free Property Ad']");
	private By deafultSearchText = By.xpath("//div[@class='mb-search__tag-t']"); // div[@class='mb-search__tag-t']\
	private By rentBudgetLable = By.xpath("//span[@id='rent_budget_lbl']");
	private By propertyTypeDefault = By.xpath("//span[@id='buy_proertyTypeDefault']");

	private By tagLineHomePage = By.xpath("//div[@id='home_page_msg']");
	private By inspirationSection = By.xpath("//img[contains(@alt,'Pata Badlo Life Badlo Contest Banner')]");

	// realEstateGuideSection
	private By realEstateGuideSection = By
			.xpath("//div[@id='realEstateGuideId']/div[contains(@class,'estateGuide__wraper')]");
	private By localityVideoSeeAll = By.xpath("//a[@class='estateGuide__wraper__comnCol__action']");
	private By industryInsightsSeeAll = By.xpath("(//a[contains(@onclick, 'industry insights')])");
	private By industryInsightsLinks = By.xpath("//ul[contains(@class,'estateGuide__wraper__comnCol__insight')]");
	private By legalUpdatesSeeAll = By.xpath("//a[normalize-space()='Explore Services']");
	private By legalUpdatesLinks = By.xpath("//div[@class='estateGuide__wraper__comnCol__lglupdate']");

	// Header / City section
	private By defaultCity = By
			.xpath("//div[contains(@class,'mb-header__main__city')]//a[contains(@class,'js-menu-link')]");

	// Widgets on homepage
	private By firstWidget = By.xpath("//div[@class='mb-home__section__title--text1 strip-red']");
	private By searchCount = By.xpath("//div[contains(text(),' results |')]");
	private By searchCountText = By.xpath("//div[@class='mb-srp__title']//h1[@class='mb-srp__title--text1']");
	private By searchCountmagichome = By.xpath("//div[@class='projdis__newprjs__title__txt']");
	private By ownerPropWidget = By.xpath("//span[@id='postedByOwnersCount']");
	private By newProjectWidget = By.xpath("//span[@id='newProjectsCount']");
	private By readyToMoveFlatsWidget = By.xpath("//span[@id='readyToMoveFlatsCount']");
	private By budgetHomesWidget = By.xpath("//span[@id='budgetHomesCount']");
	private By pgSearchCount = By.xpath("//h1[@class='SRHeading']");

	// Popular Owner Properties
	private By popularOwnerPropTitle = By.xpath("//div[normalize-space()='Popular Owner Properties']");
	private By popularOwnerProp1 = By
			.xpath("//div[@aria-label='1 / 8']//div[@class='mb-home__owner-prop__card--price']");
	private By popularOwnerProp2 = By
			.xpath("//div[@aria-label='2 / 8']//div[@class='mb-home__owner-prop__card--price']");
	private By popularOwnerProp3 = By
			.xpath("//div[@aria-label='3 / 8']//div[@class='mb-home__owner-prop__card--price']");
	private By popularOwnerProp4 = By
			.xpath("//div[@aria-label='4 / 8']//div[@class='mb-home__owner-prop__card--price']");
	private By seeAllProperties = By.xpath("(//a[contains(@onclick, 'ownerProp')])");

	// trending proprties

	private By seeAllTrendProp = By
			.xpath("//div[@id='trending-properties']//a[normalize-space()='See all Properties']");
	private By seeAllTrendTitle = By.xpath("//div[contains(@class,'mb-home__section__title') and contains(text(),'Trending in')]");
	private By seeAllTrendCards = By
			.xpath("//div[contains(@class,'swiper-slide')]//div[contains(@class,'mb-home__trend-prop__card')]");

	// We've got properties for everyone section

	private By sectionTitle = By.xpath("//h2[@class='mb-home__section__title--text1 strip-orange']");
	private By postedByOwnersLink = By.xpath(
			"//a[@id='postedByOwnersLink']//span[@class='mb-home__collection__card--anchor'][normalize-space()='Explore']");
	private By projectsLink = By.xpath(
			"//a[@id='projectsLink']//span[@class='mb-home__collection__card--anchor'][normalize-space()='Explore']");
	private By pataBadloCard = By
			.xpath("//img[@src='https://cdn.staticmb.com/magicservicestatic/images/pata-badlo-prop-web.jpg']");
	//private By budgetHomes = By	.xpath("//div[@aria-label='4 / 4']//div[@class='mb-home__collection__card card-shadow']");
	
	private By budgetHomes= By.id("budgetHomesCount");

	// Because you searched city Name section
	private By continueLastSearch = By.xpath("//span[normalize-space()='Continue last search']");
	private By pataBadloCardRepeat = By
			.xpath("//img[@src='https://cdn.staticmb.com/magicservicestatic/images/pata-badlo-repeat-web.jpg']");
	private By hanpickedProjectCard = By
			.xpath("//div[contains(@class, 'card-handpicked-project')]//span[normalize-space()='See all']");
	private By exlusiveOwnerPropCard = By
			.xpath("//div[contains(@class, 'card-near-localities')]//span[normalize-space()='See all']");
	// nri case
	private By verfiedProperties = By
			.xpath("//a[@id='verifiedSalePropertiesLink']//div[@class='mb-home__collection__card__title']");
	private By upcomingProjects = By
			.xpath("//a[@id='upcomingProjectsLink']//div[@class='mb-home__collection__card__title']");
	private By houseVilla = By
			.xpath("//a[@id='individualHouseVillaUrl']//div[@class='mb-home__collection__card__title']");
	private By luxryProperty = By.xpath("//a[@id='luxuryPropertyUrl']//div[@class='mb-home__collection__card__title']");

	// Preferred Agents Section
	private By preferredAgentName = By
			.xpath("//div[contains(@aria-label,'1 / 8')]//div[contains(@class,'mb-home__agent__card__topbluesec')]");
	private By preferredAgent1 = By.xpath("//div[@aria-label='1 / 8']//div[@class='mb-home__agent--actcard']");
	private By preferredAgentSeeAll = By
			.xpath("//a[@class='mb-home__section__title--anchor-see-all push-right'][normalize-space()='See all']");
	private By preferredAgent = By
			.xpath("//div[@id='swiper_TopRecommendedAgent']//div[contains(@class,'mb-home__agent__card')]");

	// project gallery

	private By projectGalleryLink = By.id("new-project-gallery-content");
	private By projectGallerySeeAll = By
			.xpath("//div[@id='new-project-gallery']//a[normalize-space()='See all Projects']");

	// New Homes / Project Gallery
	private By magicHomesWidget = By.xpath("//a[normalize-space()='View All New projects']");
	private By magicHomesDirectoryCard = By.xpath("//span[normalize-space()='Directory for All New Projects']");
	private By magicHomesReraReportCard = By.xpath("(//span[normalize-space()='All Reports from RERA'])[1]");
	private By magicHomesExpertCard = By.xpath("(//span[normalize-space()='Expert Reviews & Advice'])[1]");

	private By homePageBack = By.xpath("//h2[@class='mb-home__section__title--text1 strip-orange']");

	// PropWorth Section

	private By propworthGetEstimateCTA = By.xpath("//span[@class='pwbann__cta']");
	private By propworthSearchBar = By.xpath("//input[@placeholder='Enter Project/Locality']");

	// Project Gallery
	private By projectGallery = By.xpath(
			"//a[@id='projectsLink']//span[@class='mb-home__collection__card--anchor'][normalize-space()='Explore']");
	private By projectGallery2 = By
			.xpath("//div[@aria-label='5 / 9']//div[@class='mb-home__new-proj-gallery__card--content']");

	// home interior

	private By interiorDesignersCTA = By
			.xpath("//a[contains(@class,'pdp__hibnr__cta') and contains(text(),'Interior Designer')]");
	private By getInstantQuoteCTA = By.xpath("//a[normalize-space()='Get Instant Quote']");

	// explore localities

	//private By exploreLocalityCTA = By.xpath("//div[@aria-label='1 / 5']//span[@class='mb-home__top-locality__card__footer--anchor']");
	private By exploreLocalityCTA = By.xpath("(//span[@class='mb-home__top-locality__card__footer--anchor'])[1]");
	private By exploreLocalityBox = By.xpath("//div[@class='mb-home__top-locality__heading-card']//div[2]");

	// fresh properties

	private By freshPropertiesHeading = By.xpath("//div[contains(text(),'Fresh Properties in')]");
	private By freshPropertiesSeeAll = By
			.xpath("//div[@id='fresh-properties']//a[normalize-space()='See all Properties']");

	// property snapshot

	private By propertySnapshotHeading = By.xpath("//div[contains(text(),'Property Snapshot')]");
	private By propertySnapshotLink = By.xpath("//div[normalize-space()='Properties for Sale']");

	// interior designer in India

	private By popularCities = By.xpath(
			"(//div[@id='topresidential-projects']//div[contains(@class,'mb-home__browse-project__city-tab')])[2]/div[1]");
	private By designIdeas = By
			.xpath("(//div[@id='topresidential-projects']//div[contains(@class,'mb-home__browse-project')])[3]/div[1]");
	private By areaCalculator = By.cssSelector("ul.mb-home__browse-item__areaCalc-list");

	// post property banner

	private By postPropertyBanner = By.xpath("//a[@class='mb-home__post-property']");

	// Exclusive Owner Property
	private By exclusiveOwnerProp = By
			.xpath("//div[@aria-label='2 / 10']//div[@class='mb-home__owner-exclusive-prop__card--graphic']");
	private By exclusivePropSection = By.xpath("//div[@id='exclusive-ownerProperties']");

	// Additional Widgets Advice & Tools
	private By ratesAndTrends = By.xpath("//div[text()='Rates & Trends']/ancestor::a");
	private By emiCalculator = By.xpath("//div[text()='EMI Calculator']/ancestor::a");
	private By investmentHotspot = By.xpath("//div[normalize-space()='Investment Hotspot']");
	private By interiorsBudgetEstimator = By.xpath("//div[normalize-space()='Interiors Budget Estimator']");
	private By bestHomeLoanOffer = By.xpath("//div[normalize-space()='Best Home Loan Offers']");
	private By leftSwiper = By.xpath("//div[@id='swiper_tools-advice']//div[@aria-label='Next slide']//a");
	private By postPropertybanner = By.xpath("//span[@class='mb-home__post-property--btn']");
	private By researchInsight = By.xpath("//div[text()='Research Insights']/ancestor::a");

	// investment corridor
	private By investmentCorridor = By.xpath(
			"//div[@id='swiper_top-investments-corridors']//div[@class='swiper-container swiper-container-initialized swiper-container-horizontal']");
	private By whatsappBanner = By.xpath("//div[@class='hl__wpWeb']");

	// Hyperlink section at bottom of page
	private By propertiesinIndia = By.xpath("//div[@class='mb-footer__main__right']//div[2]");
	private By projectsinIndia = By.xpath("//div[@class='mb-footer__main__right']//div[4]");

	// More from our network

	private By timesNowLink = By.xpath("//a[normalize-space()='Times Now']");
	private By etNowLink = By.xpath("//a[normalize-space()='ET Now']");

	// CTA at bottom of page

	private By playStoreLink = By.xpath("//a[@class='google-play']");
	private By appStoreLink = By.xpath("//a[@class='apple-store']");
	private By fbLink = By.xpath("//a[@title='Facebook']");
	private By twitterLink = By.xpath("//a[@title='Twitter']");
	private By linkedinLink = By.xpath("//a[@title='Linkedin']");
	private By youTubeLink = By.xpath("//a[@title='youtube MBTV']");
	private By instagramLink = By.xpath("//a[@title='Instagram']");

	// recommended for you

	private By recommendeTitle = By
			.xpath("//div[@class='page-recommBlog-tabs']//div[@class='mb-home__section__title']");
	private By activeTabLinks = By.xpath("//div[contains(@class,'blog-tab-content') and contains(@class,'active')]//a");

	// footer links
	private By siteMap = By.xpath("//a[normalize-space()='Sitemap']");
	private By terms = By.xpath("//a[normalize-space()='Terms & Conditions']");
	private By privacyPolicy = By.xpath("//a[normalize-space()='Privacy Policy']");
	private By whistleBlower = By.xpath("//a[normalize-space()='Whistle Blower Policy']");
	private By blog = By.xpath("//a[normalize-space()='Blog']");
	private By carrers = By.xpath("//a[normalize-space()='Careers']");
	private By testimonials = By.xpath("//a[normalize-space()='Testimonials']");
	private By unsubscribe = By.xpath("//a[normalize-space()='Unsubscribe']");
	private By helpCentre = By.xpath("//a[@href='https://www.magicbricks.com/help/']");
	private By salesEnquiry = By.xpath("(//a[text()='Sales Enquiry'])[3]");
	private By buyServices = By.xpath("//a[normalize-space()='Buy Services']");
	private By news = By.xpath("//a[normalize-space()='News']");
	private By filterTitle = By.xpath("//div[@class='srp-fltsmtf__title']");
	private By propertyServiceHomeLoan = By.xpath("//div[normalize-space()='Best Home Loan Deals']");
	private By propertyServiceInterior = By.xpath("//div[normalize-space()='Home Interiors']");

	private By buyHeading = By.xpath("//a[@id='buyheading']");
	private By rentHeading = By.xpath("//a[@id='rentheading']");
	private By sellHeading = By.xpath("//a[normalize-space()='Sell']");

	private By homeInteriorHeading = By.xpath("//a[normalize-space()='Home Interiors']");
	
	
	private By helpHeader = By.xpath("//a[normalize-space()='Help']");
	private By helpCentreHeader = By.xpath("//ul[contains(@class,'drop-links')]//a[text()='Help Center']");
	private By salesEnquiryHeader = By.xpath("(//ul[contains(@class,'drop-links')]//a[text()='Sales Enquiry'])[2]");
	private By chatWithUsHeader = By.xpath("//ul[contains(@class,'drop-links')]//a[text()='Chat with Us']");

	private By headingName(String headName) {
		return By.xpath("//div[@class='drop-call'][.//div[@class='drop-heading' and normalize-space(text())='"
				+ headName + "']]//ul[@class='drop-links']//a");
	}

	// pg tab

	private By pgSectionTitle = By.xpath("//div[@class='mb-home__section__title']");
	private By tabPG = By.xpath("//div[@id='tabPG']");

	// private ReportLogger reportLogger;
	// constructor
	public Homepage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.scrollUtils = new ScrollUtils(driver, 20);
	}

	public boolean openAllActiveTabLinksRecommendedSection() {

		List<WebElement> links = driver.findElements(activeTabLinks);
		//System.out.println("Total links found: " + links.size());

		for (int i = 0; i < links.size(); i++) {

			links = driver.findElements(activeTabLinks); // avoid stale element
			WebElement link = links.get(i);

			String text = link.getText();
			String url = link.getAttribute("href");

			if (url == null || url.isEmpty()) {
				reportLogger.info("Broken URL (empty): " + text);
				return false;
			}

			//System.out.println("Opening: " + text + " -> " + url);

			link.click();
			try {
				TabSwitch.tabswitchchild();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			boolean isValidUrl = driver.getCurrentUrl().contains("/blog");

			if (!isValidUrl) {
				reportLogger.info("Broken URL: " + url);
				TabSwitch.closeCurrentTabAndSwitchBack();
				return false;
			}

			TabSwitch.closeCurrentTabAndSwitchBack();
		}

		return true;
	}

	public void defaultSearchBuy() {
		WaitUtils.waitForElementClickable(driver, searchButton, 10);
		driver.findElement(searchButton).click();
		logger.info("Buy Search result page has opened");

	}

	public void homepageBack() {
		String str = driver.findElement(homePageBack).getText();
		logger.info("The homepage text is " + str);
		softAssert.assertTrue(str.contains("Because you searched"), "Homepage text mismatch");
	}

	public void homepage_SearchRent() {
		WaitUtils.waitForElementClickable(driver, tabRent, 10);
		driver.findElement(tabRent).click();
		WaitUtils.waitForElementClickable(driver, searchButton, 10);
		driver.findElement(searchButton).click();
	}

	public void moveToHomePageRentTab() {
		TestUtil.waitForPageToLoad(driver);
		WaitUtils.waitForElementClickable(driver, searchButton, 5);
		driver.findElement(tabRent).click();
		logger.info("Rent page tab moved");
	}

	public void homepage_MagicHomes() throws InterruptedException {
		Thread.sleep(1000);
		TestUtil.waitForPageToLoad(driver);
		driver.findElement(magicHomes).click();
		logger.info("Magic Homes SRP has opened");
	}

	public void homepage_PG() throws InterruptedException {
		TestUtil.waitForPageToLoad(driver);
		driver.findElement(pgTab).click();
		WaitUtils.waitForElementClickable(driver, searchButton, 6);
		driver.findElement(searchButton).click();
		logger.info("PG SRP has opened");
	}

	public void homepage_Plot() throws InterruptedException {
		TestUtil.waitForPageToLoad(driver);
		driver.findElement(plotTab).click();
		WaitUtils.waitForElementClickable(driver, searchButton, 5);
		driver.findElement(searchButton).click();
		logger.info("Plot SRP has opened");
	}

	public void homepage_Commercial() throws InterruptedException {
		TestUtil.waitForPageToLoad(driver);
		driver.findElement(commercialTab).click();
		WaitUtils.waitForElementClickable(driver, searchButton, 5);
		driver.findElement(searchButton).click();
		logger.info("Commercial Page has opened");
	}

	public void clickSearchButton() {

		clickLink(searchButton);
	}

	public void search(String propName) throws Exception {
		int maxRetries = 3;
		int attempt = 0;
		boolean success = false;

		while (attempt < maxRetries && !success) {
			try {

				driver.findElement(searchBar).click();
				WaitUtils.waitForElementClickable(driver, cancelSearchKeyword, 5);
				driver.findElement(cancelSearchKeyword).click();
				WaitUtils.waitForElementClickable(driver, searchBar, 10);
				driver.findElement(searchBar).click();
				Thread.sleep(1000);

				driver.findElement(searchBar).sendKeys(prop.getProperty(propName));

				By autoSuggest = By.xpath("//div[@id='serachSuggest']//div[2]");
				WaitUtils.explicit_wait(driver, autoSuggest);
				Thread.sleep(1000);
				driver.findElement(autoSuggest).click();

				WaitUtils.waitForElementClickable(driver, searchButton, 5);
				driver.findElement(searchButton).click();

				logger.info("Search from homepage done through keyword **************");
				success = true;

			} catch (Exception e) {
				attempt++;
				logger.warn("Search attempt " + attempt + " failed: " + e.getMessage());

				if (attempt < maxRetries) {
					logger.info("Retrying search (attempt " + (attempt + 1) + ")");
					Thread.sleep(2000); // give DOM time to reset
				} else {
					logger.error("All " + maxRetries + " attempts failed for search()");
					throw e; // rethrow after all retries fail
				}
			}
		}
	}

	// Wrapper
	public void searchOnHomepage(String cityName) throws Exception {
		searchAuto(cityName, null);
	}

	public void search(String cityName, String userType) throws Exception {

		int maxRetries = 3;
		int attempt = 0;
		boolean success = false;

		while (attempt < maxRetries && !success) {
			try {

				driver.findElement(searchBar).click();
				WaitUtils.waitForElementClickable(driver, cancelSearchKeyword, 5);
				driver.findElement(cancelSearchKeyword).click();
				WaitUtils.waitForElementClickable(driver, searchBar, 10);
				driver.findElement(searchBar).click();

				Thread.sleep(1000);

				driver.findElement(searchBar).sendKeys(cityName);

				By autoSuggest = By.xpath("//div[@id='serachSuggest']//div[2]");
				WaitUtils.explicit_wait(driver, autoSuggest);
				Thread.sleep(1000);
				driver.findElement(autoSuggest).click();

				Thread.sleep(1000);
				driver.findElement(searchButton).click();

				logger.info("Search from homepage done through keyword **************");
				success = true;

			} catch (Exception e) {
				attempt++;
				logger.warn("Search attempt " + attempt + " failed: " + e.getMessage());

				if (attempt < maxRetries) {
					logger.info("Retrying search (attempt " + (attempt + 1) + ")");
					Thread.sleep(1000); // give DOM time to reset
				} else {
					logger.error("All " + maxRetries + " attempts failed for search()");
					throw e; // rethrow after all retries fail
				}
			}
		}
	}

	public void searchAuto(String cityName, String userType) throws Exception {

		int maxRetries = 3;
		int attempt = 0;
		boolean success = false;

		while (attempt < maxRetries && !success) {
			try {

				driver.findElement(searchBar).click();
				WaitUtils.waitForElementClickable(driver, cancelSearchKeyword, 5);
				driver.findElement(cancelSearchKeyword).click();
				WaitUtils.waitForElementClickable(driver, searchBar, 10);
				driver.findElement(searchBar).click();

				Thread.sleep(1000);
				driver.findElement(searchBar).sendKeys(cityName);
				Thread.sleep(3000);
				// Wait until suggestions are visible
				List<WebElement> suggestions = driver.findElements(autosuggest);

				for (WebElement suggestion : suggestions) {
					String actualText = suggestion.getText().trim();

					if (actualText.equalsIgnoreCase(cityName)) {
						suggestion.click();
						break;
					}
				}

				Thread.sleep(1000);
				driver.findElement(searchButton).click();

				logger.info("Search from homepage done through keyword **************");
				success = true;

			} catch (Exception e) {
				attempt++;
				logger.warn("Search attempt " + attempt + " failed: " + e.getMessage());

				if (attempt < maxRetries) {
					logger.info("Retrying search (attempt " + (attempt + 1) + ")");
					Thread.sleep(1000); // give DOM time to reset
				} else {
					logger.error("All " + maxRetries + " attempts failed for search()");
					throw e; // rethrow after all retries fail
				}
			}
		}
	}

	public void selectDataFromAutoSuggest(String cityName) throws Exception {

		int maxRetries = 3;
		int attempt = 0;
		boolean success = false;

		while (attempt < maxRetries && !success) {
			try {

				driver.findElement(searchBar).click();
				WaitUtils.waitForElementClickable(driver, cancelSearchKeyword, 5);
				driver.findElement(cancelSearchKeyword).click();
				WaitUtils.waitForElementClickable(driver, searchBar, 10);
				driver.findElement(searchBar).click();
				Thread.sleep(1000);
				driver.findElement(searchBar).sendKeys(cityName);

				By autoSuggest = By.xpath("//div[@id='serachSuggest']//div[3]");
				WaitUtils.explicit_wait(driver, autoSuggest);
				Thread.sleep(1000);
				driver.findElement(autoSuggest).click();
				logger.info("Search from homepage done through keyword **************");
				success = true;

			} catch (Exception e) {
				attempt++;
				logger.warn("Search attempt " + attempt + " failed: " + e.getMessage());

				if (attempt < maxRetries) {
					logger.info("Retrying search (attempt " + (attempt + 1) + ")");
					Thread.sleep(1000); // give DOM time to reset
				} else {
					logger.error("All " + maxRetries + " attempts failed for search()");
					throw e; // rethrow after all retries fail
				}
			}
		}
	}

	public void searchPropworth(String propName) throws Exception {
		Thread.sleep(2000);
		int maxRetries = 3;
		int attempt = 0;
		boolean success = false;

		while (attempt < maxRetries && !success) {
			try {

				TestUtil.scrollToPosition(driver, 0.5);
				TestUtil.scrollToElementIntoViewJs(driver, propworthGetEstimateCTA);
				TestUtil.scrollToElementOffset(driver, propworthGetEstimateCTA);
				TestUtil.scrollToElementOffset(driver, propworthSearchBar);

				driver.findElement(propworthSearchBar).click();
				Thread.sleep(1000);
				driver.findElement(propworthSearchBar).sendKeys(propName);
				Thread.sleep(1000);
				By autoSuggest = By.xpath("//div[@class='auto-suggest__drop-down webkit__scroll-autosuggest']//div[3]");
				WaitUtils.explicit_wait(driver, autoSuggest);
				Thread.sleep(1000);
				driver.findElement(autoSuggest).click();
				driver.findElement(propworthGetEstimateCTA).click();
				logger.info("Search from homepage done through keyword **************");
				success = true;

			} catch (Exception e) {
				attempt++;
				logger.warn("Search attempt " + attempt + " failed: " + e.getMessage());

				if (attempt < maxRetries) {
					logger.info("Retrying search (attempt " + (attempt + 1) + ")");
					Thread.sleep(1000); // give DOM time to reset
				} else {
					logger.error("All " + maxRetries + " attempts failed for search()");
					throw e; // rethrow after all retries fail
				}
			}
		}
	}

	public void propworthGetEstimateCTAScroll() {
		TestUtil.waitForPageToLoad(driver);
		TestUtil.scrollByAmount(driver, 0, 1800);
		TestUtil.scrollToElement(driver, propworthGetEstimateCTA);
	}

	public String rentBudgetLable() {
		return driver.findElement(rentBudgetLable).getText();
	}

	public String propertyTypeDefault() {
		return driver.findElement(propertyTypeDefault).getText();
	}

	public String defaultCity() {
		// String OP=driver.findElement(defaultCity).getText();
		return driver.findElement(defaultCity).getText();
	}

	public boolean isFirstWidgetDisplayed() {
		String text = driver.findElement(firstWidget).getText();
		return text.contains("We've got properties");
	}

	public void clickOwnerProperty() {
		driver.findElement(ownerPropWidget).click();
		logger.info("Clicked on owner property");
	}

	public void clickmagicHomesWidget() {
		TestUtil.waitForPageToLoad(driver);
		TestUtil.scrollToElement(driver, newProjectWidget);
		driver.findElement(newProjectWidget).click();
		logger.info("Clicked on New Project widget");
	}

	public void clickReadyToMoveFlats() {
		driver.findElement(readyToMoveFlatsWidget).click();
		logger.info("Clicked on Ready to Move Flats widget");
	}

	public void clickBudgetHomes() {
		driver.findElement(budgetHomesWidget).click();
		logger.info("Clicked on Budget Homes widget");
	}

	public void clickPopularOwnerProperty1() throws InterruptedException {

		WebElement element = driver.findElement(popularOwnerProp1);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
		element.click();
		logger.info("Clicked on Popular Owner Property 1");

		// popularOwnerProperty1

		TestUtil.scrollToElement(driver, popularOwnerProp1);
		driver.findElement(popularOwnerProp1).click();
		logger.info("Clicked on Popular Owner Property 1");

	}

	public void popularownerproperty2() {
		driver.findElement(popularOwnerProp2).click();
		logger.info("Clicked on 2nd popular property");
	}

	public void popularownerproperty3() {
		driver.findElement(popularOwnerProp3).click();
		logger.info("Clicked on 3rd popular property");
	}

	public void popularownerproperty4() {
		driver.findElement(popularOwnerProp4).click();
		logger.info("Clicked on 4th popular property");
	}

	public void preferredAgentName() {

		TestUtil.scrollToElement(driver, preferredAgentName);
		driver.findElement(preferredAgentName).click();
		logger.info("Clicked on preferredAgentName");
	}

	public void hoverPreferredAgent() throws InterruptedException {
		Actions actions = new Actions(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		actions.moveToElement(driver.findElement(preferredAgentName)).perform();
		WebElement viewBtn = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[normalize-space()='View Properties']")));
		viewBtn.click();
		logger.info("Hovered and clicked on Preferred Agent widget");
	}

	public void magichomes_widget() {
		driver.findElement(magicHomesWidget).click();
		logger.info("Clicked on New Homes link");
	}

	public void clickPropertyServiceHomeLoan() {
		TestUtil.waitForPageToLoad(driver);
		TestUtil.scrollToElement(driver, bestHomeLoanOffer);
		driver.findElement(bestHomeLoanOffer).click();
		logger.info("Clicked on Home Loan Deals");
	}

	public void clickPropertyServiceInterior() {
		TestUtil.scrollByAmount(driver, 0, 2000);
		TestUtil.scrollToElement(driver, interiorsBudgetEstimator);
		driver.findElement(interiorsBudgetEstimator).click();
		logger.info("Clicked on Home Interiors");
	}

	public void clickProjectGallery() {
		driver.findElement(projectGallery).click();
		logger.info("Clicked on Project Gallery");
	}

	public void clickExclusiveOwnerProperty() throws InterruptedException {
		TestUtil.waitForPageToLoad(driver);

		TestUtil.scrollByAmount(driver, 0, 2000);
		Thread.sleep(2000);
		//TestUtil.scrollToElementIntoViewJs(driver, exclusiveOwnerProp);
		
		scrollUtils.scrollUntilVisible(exclusiveOwnerProp);

		WaitUtils.waitForElementClickable(driver, exclusiveOwnerProp, 10);
		driver.findElement(exclusiveOwnerProp).click();
		logger.info("Clicked on Exclusive Owner Property");

	}

	public void clickRateTrends() throws InterruptedException {
		TestUtil.scrollToPosition(driver, 1);
		Thread.sleep(1000);
		TestUtil.scrollToElementOffset(driver, ratesAndTrends);
		TestUtil.waitForPageToLoad(driver);
		WaitUtils.waitForElementClickable(driver, ratesAndTrends, 7);
		driver.findElement(ratesAndTrends).click();
		logger.info("Clicked on Rate Trends");
	}

	public void clickEmiCalculator() throws InterruptedException {
		Thread.sleep(2000);
		TestUtil.scrollToPosition(driver, 0.4);
		Thread.sleep(2000);
		TestUtil.scrollToElementOffset(driver, emiCalculator);
		driver.findElement(emiCalculator).click();
		logger.info("Clicked on EMI Calculator");
	}

	public void clickInvestmentHotspot() {

		driver.findElement(leftSwiper).click();

		driver.findElement(investmentHotspot).click();
		logger.info("Clicked on Investment Hotspot");
	}

	public void clickResearchInsights() throws InterruptedException {
		TestUtil.scrollToPosition(driver, 1);
		//TestUtil.scrollToElement(driver, researchInsight);
		scrollUtils.scrollToElement(researchInsight);
		// driver.findElement(leftSwiper).click();
		driver.findElement(researchInsight).click();

	}

	public int getSearchResultCount(By locator) throws InterruptedException {
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(1000);
		String input = driver.findElement(locator).getText();
		Matcher matcher = Pattern.compile("\\d+").matcher(input);
		int count = 0;
		if (matcher.find()) {
			count = Integer.parseInt(matcher.group());
		}
		return count;
	}

	public By getSearchCountLocator() {
		return searchCount;
	}

	// to get text appearing in first strip on srp 32517 results | Ready to Move
	// Flats in Mumbai
	public String getsTextAppearingWithSeachCount() {
		return driver.findElement(searchCountText).getText();

	}

	public By getPgSearchCountLocator() {
		return pgSearchCount;
	}

	public By getMagicHomeCountLocator() {
		return searchCountmagichome;
	}

	public boolean verifyReferenceNumberDisplayed() {
		String text = driver.findElement(By.xpath("//*[contains(text(),'Your reference no. is')]")).getText();
		return text.contains("Your reference no. is");
	}

	public void clickAllOwnerExclusivePropertyCards() throws InterruptedException {
		for (int i = 1; i <= 4; i++) { // Assuming there are 4 images
			String dynamicXpath = "//div[@aria-label='" + i
					+ " / 10']//div[@class='mb-home__owner-exclusive-prop__card--graphic']";
			WebElement element = driver.findElement(By.xpath(dynamicXpath));
			element.click();
			boolean bln = true;
			String str = driver.getTitle();
			if (str.isEmpty()) {
				//System.out.println(str);
				bln = false;
			}
			softAssert.assertEquals(bln, true);
			Thread.sleep(2000);
			driver.get(prop.getProperty("url"));
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		logger.info("Clicked on Owner Exclusive property  ");
	}

	public void clickAllFreshPropertyCards() throws InterruptedException {
		for (int i = 1; i <= 4; i++) {
			String dynamicXpath = "//div[@aria-label='1 / 8']//div[@class='mb-home__fresh-prop__card card-shadow']//img[@class='swiper-lazy swiper-lazy-loaded']";
			WebElement element = driver.findElement(By.xpath(dynamicXpath));
			element.click();
			boolean bln = true;
			String str = driver.getTitle();
			if (str.isEmpty()) {
				//System.out.println(str);
				bln = false;
			}
			softAssert.assertEquals(bln, true);
			Thread.sleep(2000);
			driver.get(prop.getProperty("url"));
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		logger.info("Clicked on Fresh Property Cards  ");
	}

	public void Exclusive_ownerWidget() throws InterruptedException {
		Thread.sleep(2000);
		// WaitUtils.explicit_wait(driver, element4);
		// int prjno=Exl_owner_prop.size();
		// System.out.println("Total no of exclusive properties " + prjno);
		driver.findElement(exclusiveOwnerProp).click();
		//System.out.println(driver.getTitle());
//		System.out.println(driver.getCurrentUrl());

		logger.info("Clicked on Exclusive Property Cards  ");

	}

	public void siteMap() {

		driver.findElement(siteMap).click();
	}

	public void terms() throws InterruptedException {

		driver.findElement(terms).click();
	}

	public void privacyPolicy() throws InterruptedException {

		driver.findElement(privacyPolicy).click();
	}

	public void whistleBlower() throws InterruptedException {

		driver.findElement(whistleBlower).click();
	}

	public void blog() throws InterruptedException {

		driver.findElement(blog).click();
	}

	public void carrers() throws InterruptedException {

		driver.findElement(carrers).click();
	}

	public void testimonials() throws InterruptedException {

		driver.findElement(testimonials).click();
	}

	public void unsubscribe() throws InterruptedException {

		driver.findElement(unsubscribe).click();
	}

	public void helpCentre() throws InterruptedException {

		driver.findElement(helpCentre).click();
	}

	public void salesEnquiry() throws InterruptedException {

		driver.findElement(salesEnquiry).click();
	}

	public void buyServices() throws InterruptedException {

		driver.findElement(buyServices).click();
	}

	public void news() throws InterruptedException {

		driver.findElement(news).click();
	}

	public String tagLineHomePage() {

		String tagLineText = driver.findElement(tagLineHomePage).getText();
		return tagLineText;
	}

	public Boolean inspirationSection() {

		Boolean status = driver.findElement(inspirationSection).isDisplayed();
		return status;
	}

	public void localityVideoSeeAll() throws InterruptedException {

		driver.findElement(localityVideoSeeAll).click();

	}

	public boolean localityVideoSection() throws InterruptedException {

		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(2000);
		TestUtil.scrollToPosition(driver, 0.80);
		TestUtil.scrollToElement(driver, localityVideoSeeAll);

		driver.findElement(By.xpath("(//a[contains(@onclick,'your real estate guide | locality videos')])[1]")).click();

		WebElement iframe = driver.findElement(By.xpath("(//iframe[@id='loc-video-frame'])[1]"));
		String iframeSrc = iframe.getAttribute("src");

		driver.switchTo().frame("loc-video-frame");
		Thread.sleep(6000);
		boolean youtubeButton = driver.findElement(By.xpath("//button[@title='Play video']")).isEnabled();

		Thread.sleep(3000);

		if (iframeSrc != null && youtubeButton) {
			return true;
		} else {

			driver.switchTo().defaultContent();
			return false;
		}

	}

	public void industryInsightsSeeAll() {

		TestUtil.scrollToElement(driver, industryInsightsSeeAll);
		driver.findElement(industryInsightsSeeAll).click();

	}

	public void legalUpdatesSeeAll() {

		driver.findElement(legalUpdatesSeeAll).click();

	}

	public String filterTitle() {

		String filterTitleText = driver.findElement(filterTitle).getText();
		return filterTitleText;
	}

	public void postedByOwners() {

		driver.findElement(postedByOwnersLink).click();

	}

	public void pataBadloCard() {

		driver.findElement(pataBadloCard).click();

	}

	public void projectsLink() {

		driver.findElement(projectsLink).click();

	}

	public void budgetHomes() {
		WaitUtils.waitForElementClickable(driver, budgetHomes, 5);
		driver.findElement(budgetHomes).click();

	}

	public void continueLastSearch() {
		TestUtil.waitForPageToLoad(driver);
		driver.findElement(continueLastSearch).click();

	}

	public void pataBadloCardRepeat() {
		
		WaitUtils.waitForElementClickable(driver, pataBadloCardRepeat, 10);
		TestUtil.scrollToElement(driver, pataBadloCardRepeat);
		driver.findElement(pataBadloCardRepeat).click();

	}

	public void hanpickedProjectCard() {
		WaitUtils.waitForElementClickable(driver, hanpickedProjectCard, 10);
		TestUtil.scrollToElement(driver, hanpickedProjectCard);
		driver.findElement(hanpickedProjectCard).click();

	}

	public void exlusiveOwnerPropCard() throws InterruptedException {
		Thread.sleep(3000);
		TestUtil.scrollToElement(driver, exlusiveOwnerPropCard);
		driver.findElement(exlusiveOwnerPropCard).click();

	}

	public String sectionTitle() {
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return driver.findElement(sectionTitle).getText();
	}

	public String getdeafultSearchText() {
		TestUtil.waitForPageToLoad(driver);
		WaitUtils.waitForElementVisible(driver, deafultSearchText, 10);
		return driver.findElement(deafultSearchText).getText();
	}

	public void postPropertybanner() {

		driver.findElement(postPropertybanner).click();

	}

	public void postPropertyTab() {

		TestUtil.waitForPageToLoad(driver);
		driver.findElement(postPropertyTab).click();

	}

	public void moveToHomePagePgTab() throws InterruptedException {
		TestUtil.waitForPageToLoad(driver);

		driver.findElement(tabPG).click();

		TestUtil.waitForPageToLoad(driver);
		logger.info("PG tab moved");
	}

	public void seeAllProperties() throws InterruptedException {
		TestUtil.waitForPageToLoad(driver);

		driver.findElement(seeAllProperties).click();
		Thread.sleep(1000);
		// TestUtil.waitForPageToLoad(driver);
		logger.info("popular owner propeties see all propeties link");
	}

	public void bTab() throws InterruptedException {

		TestUtil.waitForPageToLoad(driver);
		TestUtil.mouseHover(driver, buyHeading);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript(
				"openUrlInNewTab('https://www.magicbricks.com/property-for-sale/residential-real-estate?proptype=Multistorey-Apartment,Builder-Floor-Apartment,Penthouse,Studio-Apartment,Residential-House,Villa,Residential-Plot/Land,Commercial-Office-Space,Office-ITPark-SEZ,Commercial-Shop,Commercial-Showroom,Commercial-Land,Industrial-Land,Warehouse/-Godown,Industrial-Building,Industrial-Shed&inputListings=I&cityName=Mumbai');");

		Thread.sleep(1000);

	}

	public void hoverOnBuyHeader() {

		TestUtil.waitForPageToLoad(driver);
		TestUtil.mouseHover(driver, buyHeading);
	}

	public void hoverOnRentHeader() throws InterruptedException {

		TestUtil.waitForPageToLoad(driver);
		TestUtil.mouseHover(driver, rentHeading);
		Thread.sleep(1000);
	}

	public void hoverOnSellHeader() throws InterruptedException {

		TestUtil.waitForPageToLoad(driver);
		TestUtil.mouseHover(driver, sellHeading);
		Thread.sleep(1000);
	}

	public void hoverOnHIHeader() throws InterruptedException {

		TestUtil.waitForPageToLoad(driver);
		TestUtil.mouseHover(driver, homeInteriorHeading);
		Thread.sleep(1000);
	}

	public void exploreLocality() throws InterruptedException {

		TestUtil.scrollToElementOffset(driver, exploreLocalityCTA);
		driver.findElement(exploreLocalityCTA).click();
		TabSwitch.tabswitchchild();

	}

	public String getTextexploreLocalityBox() throws InterruptedException {

		TestUtil.waitForPageToLoad(driver);
		TestUtil.scrollByAmount(driver, 0, 1800);
		Thread.sleep(1000);

		TestUtil.scrollToElement(driver, exploreLocalityBox);
		return driver.findElement(exploreLocalityBox).getText();
	}

	public void freshProperties() throws InterruptedException {
		
		TestUtil.scrollToElementOffset(driver, freshPropertiesHeading);
		WaitUtils.waitForElementClickable(driver, freshPropertiesSeeAll, 10);
		driver.findElement(freshPropertiesSeeAll).click();
		TabSwitch.tabswitchchild();

	}

	public String getTextfreshProperties() throws InterruptedException {

		TestUtil.scrollToElement(driver, freshPropertiesHeading);
		return driver.findElement(freshPropertiesHeading).getText();

	}

	public void propertySnapshot() throws InterruptedException {

		TestUtil.scrollToElement(driver, propertySnapshotLink);

		driver.findElement(propertySnapshotLink).click();
		TabSwitch.tabswitchchild();

	}

	public String getTextpropertySnapshot() throws InterruptedException {

		TestUtil.scrollToElement(driver, propertySnapshotLink);
		return driver.findElement(propertySnapshotHeading).getText();

	}

	public void magicHomesDirectoryCard() throws InterruptedException {

		// TestUtil.waitForPageToLoad(driver);

		TestUtil.scrollToElement(driver, magicHomesWidget);
		TestUtil.scrollToElement(driver, magicHomesDirectoryCard);
		Thread.sleep(2000);
		driver.findElement(magicHomesDirectoryCard).click();

	}

	public void magicHomesReraReportCard() throws InterruptedException {

		TestUtil.waitForPageToLoad(driver);
	
		TestUtil.scrollToElement(driver, magicHomesWidget);
		TestUtil.scrollToElement(driver, magicHomesReraReportCard);
		Thread.sleep(2000);
		driver.findElement(magicHomesReraReportCard).click();

	}

	public void magicHomesExpertCard() throws InterruptedException {

		TestUtil.waitForPageToLoad(driver);
		TestUtil.scrollToPosition(driver, 0.5);
		//TestUtil.scrollToElementOffset(driver, magicHomesWidget);

		TestUtil.scrollToElementOffset(driver, magicHomesExpertCard);
		Thread.sleep(2000);
		driver.findElement(magicHomesExpertCard).click();

	}

	public void hoverAndClick(By HoverLocator, By locator) throws InterruptedException {

		TestUtil.waitForPageToLoad(driver);
		TestUtil.mouseHover(driver, HoverLocator);
		Thread.sleep(2000);
		driver.findElement(locator).click();

	}



	public boolean helpHeader() throws InterruptedException {
		hoverAndClick(helpHeader, helpCentreHeader);
		TabSwitch.tabswitchchild();
		boolean secOne = driver.getCurrentUrl().contains("help");
		TabSwitch.closeCurrentTabAndSwitchBack();

		TestUtil.navigateBrowser("refresh", driver);

		hoverAndClick(helpHeader, salesEnquiryHeader);
		TabSwitch.tabswitchchild();
		boolean secTwo = driver.getCurrentUrl().contains("contactUs");
		TabSwitch.closeCurrentTabAndSwitchBack();

		hoverAndClick(helpHeader, chatWithUsHeader);
		TabSwitch.tabswitchchild();
		boolean secThree = driver.getCurrentUrl().contains("web-bot");

		if (secOne && secTwo && secThree) {
			return true;
		} else {
			reportLogger.info("help link has issue");
			return false;
		}
	}

	public void clickMBPrime() throws InterruptedException {

		hoverAndClick(prime, joinNow);

	}

	public void clickNriHome() throws InterruptedException {

		hoverAndClick(geoLocation, nriHome);

	}

	public void clickNriHomeUS() throws InterruptedException {
		hoverAndClick(geoLocation, nriHomeUS);
	}

	public void clickNriHomeUAE() throws InterruptedException {
		hoverAndClick(geoLocation, nriHomeUAE);
	}

	public void clickNriHomeCanada() throws InterruptedException {
		hoverAndClick(geoLocation, nriHomeCanada);
	}

	public void clickNriHomeAustralia() throws InterruptedException {
		hoverAndClick(geoLocation, nriHomeAustralia);
	}

	public void clickNriHomeSingapore() throws InterruptedException {
		hoverAndClick(geoLocation, nriHomeSingapore);
	}

	public void clickwhatsappBannerNRI() {
		clickLink(whatsappBanner);

	}

	public void seeAllTrendProp() {
		clickLink(seeAllTrendProp);
	}

	public String seeAllTrendTitle() {
		
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return driver.findElement(seeAllTrendTitle).getText();
	}

	public int trendingInCity() {
		TestUtil.scrollToElementJs(driver, seeAllTrendCards);
		List<WebElement> cardList = driver.findElements(seeAllTrendCards);
		int cardlistsize = cardList.size();

		for (WebElement card : cardList) {

			cardList.get(0).click();
			break;
		}
		return cardlistsize;
	}

	public void clickverfiedPropertiesLink() {
		// nri case card
		clickLink(verfiedProperties);
	}

	public void clickupcomingProjectsLink() {
		// nri case card
		clickLink(upcomingProjects);
	}

	public void clickHouseVillaLink() {
		// nri case card
		clickLink(houseVilla);
	}

	public void clickLuxuryPropertyLink() {
		// nri case card
		clickLink(luxryProperty);
	}

	public void clickPostPropertyBanner() {

		clickLink(postPropertyBanner);
	}

	public void clicktimesNowLink() {
		clickLink(timesNowLink);
	}

	public void clicketNowLink() {
		clickLink(etNowLink);
	}

	public void clickPlayStore() {
		clickLink(playStoreLink);
	}

	public void clickAppStore() {
		clickLink(appStoreLink);
	}

	public void clickFacebook() {
		clickLink(fbLink);
	}

	public void clickTwitter() {
		clickLink(twitterLink);
	}

	public void clickLinkedIn() {
		clickLink(linkedinLink);
	}

	public void clickYouTube() {
		clickLink(youTubeLink);
	}

	public void clickInstagram() {
		clickLink(instagramLink);
	}

	public void clickInteriorDesignersCTA() throws InterruptedException {
		Thread.sleep(1000);
		TestUtil.scrollToPosition(driver, 0.20);
		TestUtil.scrollToElementOffset(driver, interiorDesignersCTA);
		clickLink(interiorDesignersCTA);
	}

	public void clickGetInstantQuoteCTA() throws InterruptedException {
		Thread.sleep(1000);
		TestUtil.scrollToPosition(driver, 0.20);
		TestUtil.scrollToElementOffset(driver, getInstantQuoteCTA);
		clickLink(getInstantQuoteCTA);
	}

	public void clickLogo() {
		clickLink(logo);
	}

	public void clickPreferredAgentSeeAll() throws InterruptedException {
		TestUtil.scrollToPosition(driver, 0.30);
		TestUtil.scrollToElement(driver, preferredAgent);
		clickLink(preferredAgentSeeAll);
	}

	public boolean preferredAgent() throws InterruptedException {

		TestUtil.scrollToPosition(driver, 0.30);
		//TestUtil.scrollToElement(driver, preferredAgent);
		scrollUtils.scrollToElement(preferredAgent);

		List<WebElement> webElements = driver.findElements(preferredAgent);
		

		return webElements.size() > 0;
	}

	private void clickLink(By locator) {
		TestUtil.waitForPageToLoad(driver);
		WaitUtils.waitForElementClickable(driver, locator, 10);
		TestUtil.scrollToElement(driver, locator);
		driver.findElement(locator).click();
	}

	public Map<String, String> getPopularCitiesLinks() {
		return getLinksAsMap(popularCities);
	}

	public Map<String, String> getDesignIdeasLinks() {
		return getLinksAsMap(designIdeas);
	}

	public Map<String, String> getAreaCalculatorLinks() {
		return getLinksAsMap(areaCalculator);
	}

	public Map<String, String> getindustryInsightsLinks() {
		return getLinksAsMap(industryInsightsLinks);
	}

	public Map<String, String> getlegalUpdatesLinks() {
		return getLinksAsMap(legalUpdatesLinks);
	}

	public Map<String, String> getprojectGalleryLink() throws InterruptedException {
		TestUtil.scrollToPosition(driver, 0.40);
		return getLinksAsMap(projectGalleryLink);
	}

	public void clickProjectGallerySeeAllLink() throws InterruptedException {
		TestUtil.scrollToPosition(driver, 0.40);

		clickLink(projectGallerySeeAll);
	}

	public Map<String, String> getLinksAsMap(By Locator) {

		TestUtil.waitForPageToLoad(driver);
		TestUtil.scrollToElementJs(driver, Locator);
		WebElement cityTab = driver.findElement(Locator);

		List<WebElement> links = cityTab.findElements(By.tagName("a"));

		Map<String, String> linkMap = new LinkedHashMap<>();

		for (WebElement link : links) {
			String linkText = link.getText().trim();
			String url = link.getAttribute("href");

			if (!linkText.isEmpty() && url != null && !url.isEmpty()) {
				linkMap.put(linkText, url);
			}
		}

		return linkMap;
	}

	public Map<String, String> propertiesInIndia() {

		TestUtil.waitForPageToLoad(driver);
		TestUtil.scrollToElement(driver, propertiesinIndia);
		WebElement footerDiv = driver.findElement(propertiesinIndia);

		List<WebElement> links = footerDiv.findElements(By.tagName("a"));

		Map<String, String> linkMap = new HashMap<>();

		for (WebElement link : links) {
			String linkText = link.getText().trim();
			String url = link.getAttribute("href");

			if (!linkText.isEmpty() && url != null && !url.isEmpty()) {
				linkMap.put(linkText, url);
			}
		}

		return linkMap;
	}

	public Map<String, String> projectsinIndia() {

		TestUtil.waitForPageToLoad(driver);
		TestUtil.scrollToElement(driver, projectsinIndia);
		WebElement footerDiv = driver.findElement(projectsinIndia);

		List<WebElement> links = footerDiv.findElements(By.tagName("a"));

		Map<String, String> linkMap = new HashMap<>();

		for (WebElement link : links) {
			String linkText = link.getText().trim();
			String url = link.getAttribute("href");

			if (!linkText.isEmpty() && url != null && !url.isEmpty()) {
				linkMap.put(linkText, url);
			}
		}

		return linkMap;
	}
	
	public void repeatSearch () throws Exception{
		driver.findElement(searchButton).click();		
		
	}

	public Map<String, String> getTopInvestmentCorridors() throws InterruptedException {

		TestUtil.waitForPageToLoad(driver);
		TestUtil.scrollToPosition(driver, 0.4);
		TestUtil.scrollToElement(driver, investmentCorridor);

		WebElement container = driver.findElement(investmentCorridor);

		List<WebElement> cards = container.findElements(By.cssSelector(".mb-home__top-corridors__card"));

		Map<String, String> corridorMap = new LinkedHashMap<>();

		for (WebElement card : cards) {

			WebElement anchor = card.findElement(By.tagName("a"));
			String url = anchor.getAttribute("href");

			String corridorName = card.findElement(By.cssSelector(".mb-home__top-corridors__card--name")).getText()
					.trim();

			if (!corridorName.isEmpty() && url != null && !url.isEmpty()) {
				corridorMap.put(corridorName, url);
			}
		}

		return corridorMap;
	}

	// Original method with type
	public void selectHeader(String headName, String subText, String type) throws InterruptedException {
		Map<String, String> linksMap = TestUtil.getLinksAsMap(driver, headingName(headName));

		/*
		 * for (Map.Entry<String, String> entry : linksMap.entrySet()) {
		 * System.out.println("Text: " + entry.getKey() + " | URL: " +
		 * entry.getValue()); }
		 */

		String urlFilter = null;
		if (type != null) {
			if (type.equalsIgnoreCase("Buy")) {
				urlFilter = "for-sale";
			} else if (type.equalsIgnoreCase("Rent")) {
				urlFilter = "for-rent";
			}
		}

		for (Map.Entry<String, String> entry : linksMap.entrySet()) {
			String linkText = entry.getKey();
			String linkHref = entry.getValue();
			String originalTab = driver.getWindowHandle();

			if (linkText.contains(subText) && (urlFilter == null || linkHref.contains(urlFilter))) {
				//System.out.println("Opening link: " + linkText + " -> " + linkHref);

				driver.get(linkHref);
				TestUtil.waitForPageToLoad(driver);

				for (String tab : driver.getWindowHandles()) {
					if (!tab.equals(originalTab)) {
						driver.switchTo().window(tab);
						break;
					}
				}
				break;
			}
		}
	}

	// Overloaded method without type (optional)
	public void selectHeader(String headName, String subText) throws InterruptedException {
		selectHeader(headName, subText, null);
	}

}